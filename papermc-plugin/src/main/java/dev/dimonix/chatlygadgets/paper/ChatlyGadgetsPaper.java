package dev.dimonix.chatlygadgets.paper;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.messaging.PluginMessageListener;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

public final class ChatlyGadgetsPaper extends JavaPlugin implements Listener, TabExecutor, PluginMessageListener {
    private static final String BRIDGE_CHANNEL = "chatly_gadgets:bridge";
    private final java.util.Set<UUID> fabricClients = new java.util.HashSet<>();
    private NamespacedKey gadgetKey;
    private NamespacedKey placedKey;
    private NamespacedKey channelKey;
    private NamespacedKey lampKey;
    private final Map<UUID, UUID> openDevices = new HashMap<>();

    private static final Map<String, Gadget> GADGETS = Map.of(
        "speaker", new Gadget("speaker", "Умная колонка", "smart_speaker", 1, "§b"),
        "phone", new Gadget("phone", "Смартфон", "smartphone", 2, "§a"),
        "tablet", new Gadget("tablet", "Планшет", "smartphone", 7, "§b"),
        "pc", new Gadget("pc", "Компьютер", "desktop_pc", 3, "§f"),
        "tv", new Gadget("tv", "Телевизор", "smart_tv", 4, "§6"),
        "camera", new Gadget("camera", "Камера", "security_camera", 5, "§d"),
        "lamp", new Gadget("lamp", "Умная лампа", "smart_lamp", 6, "§e")
    );

    @Override
    public void onEnable() {
        gadgetKey = new NamespacedKey(this, "gadget");
        placedKey = new NamespacedKey(this, "placed_gadget");
        channelKey = new NamespacedKey(this, "tv_channel");
        lampKey = new NamespacedKey(this, "lamp_on");
        getServer().getPluginManager().registerEvents(this, this);
        getServer().getMessenger().registerIncomingPluginChannel(this, BRIDGE_CHANNEL, this);
        getServer().getMessenger().registerOutgoingPluginChannel(this, BRIDGE_CHANNEL);
        if (getCommand("chatly") != null) {
            getCommand("chatly").setExecutor(this);
            getCommand("chatly").setTabCompleter(this);
        }
        getLogger().info("Chatly Gadgets for Paper enabled. Six gadgets registered.");
    }

    @Override
    public void onDisable() {
        openDevices.clear();
        fabricClients.clear();
        getServer().getMessenger().unregisterIncomingPluginChannel(this, BRIDGE_CHANNEL);
        getServer().getMessenger().unregisterOutgoingPluginChannel(this, BRIDGE_CHANNEL);
    }

    private ItemStack createGadgetItem(Gadget gadget) {
        ItemStack stack = new ItemStack(Material.PAPER);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(gadget.color + "Chatly • " + gadget.title);
        meta.setItemModel(NamespacedKey.fromString("chatly_gadgets:" + gadget.model));
        meta.getPersistentDataContainer().set(gadgetKey, PersistentDataType.STRING, gadget.id);
        meta.setLore(gadget.id.equals("phone") || gadget.id.equals("tablet")
            ? List.of("§7ПКМ — открыть устройство", "§7Не размещается как блок")
            : List.of("§7ПКМ — разместить устройство", "§7ПКМ по устройству — открыть меню"));
        stack.setItemMeta(meta);
        return stack;
    }

    private Gadget getGadget(ItemStack stack) {
        if (stack == null || !stack.hasItemMeta()) return null;
        String id = stack.getItemMeta().getPersistentDataContainer().get(gadgetKey, PersistentDataType.STRING);
        return id == null ? null : GADGETS.get(id);
    }

    @EventHandler
    public void onUseGadget(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        Gadget gadget = getGadget(event.getItem());
        if (gadget == null) return;
        event.setCancelled(true);
        Player player = event.getPlayer();

        // Phones and tablets are handheld interfaces, never placeable world objects.
        if (gadget.id.equals("phone") || gadget.id.equals("tablet")) {
            openGadgetMenu(player, gadget, null);
            return;
        }

        if (player.isSneaking() || event.getClickedBlock() == null) {
            openGadgetMenu(player, gadget, null);
            return;
        }

        Location location = event.getClickedBlock().getLocation();
        if (event.getBlockFace() != null) location.add(event.getBlockFace().getDirection());
        // Keep the model's bottom flush with the support block (no floating gap).
        location.add(0.5, 0.0, 0.5);
        placeGadget(player, gadget, location);

        ItemStack held = event.getItem();
        if (held != null && held.getAmount() > 1) held.setAmount(held.getAmount() - 1);
        else if (event.getHand() == org.bukkit.inventory.EquipmentSlot.OFF_HAND) player.getInventory().setItemInOffHand(null);
        else player.getInventory().setItemInMainHand(null);
    }

    private void placeGadget(Player player, Gadget gadget, Location location) {
        World world = location.getWorld();
        if (world == null) return;
        ItemDisplay display = world.spawn(location, ItemDisplay.class, entity -> {
            entity.setItemStack(createGadgetItem(gadget));
            // Turn the visible front toward the player who placed the gadget.
            float facingPlayerYaw = (float) Math.toDegrees(Math.atan2(
                player.getLocation().getX() - location.getX(),
                player.getLocation().getZ() - location.getZ()
            ));
            entity.setRotation(facingPlayerYaw, 0);
            entity.setPersistent(true);
            entity.setInvulnerable(true);
            entity.getPersistentDataContainer().set(placedKey, PersistentDataType.STRING, gadget.id);
        });
        Interaction hitbox = world.spawn(location.clone().add(0, 0.35, 0), Interaction.class, entity -> {
            entity.setInteractionWidth(0.9f);
            entity.setInteractionHeight(1.0f);
            entity.setResponsive(true);
            entity.setPersistent(true);
            entity.setInvulnerable(true);
            entity.getPersistentDataContainer().set(placedKey, PersistentDataType.STRING, gadget.id);
        });
        player.sendMessage("§a[Chatly] §f" + gadget.title + " размещён. Нажми ПКМ по устройству.");
    }

    @EventHandler
    public void onDeviceClick(PlayerInteractEntityEvent event) {
        if (!(event.getRightClicked() instanceof Interaction interaction)) return;
        String id = interaction.getPersistentDataContainer().get(placedKey, PersistentDataType.STRING);
        Gadget gadget = id == null ? null : GADGETS.get(id);
        if (gadget == null) return;
        event.setCancelled(true);
        openGadgetMenu(event.getPlayer(), gadget, interaction.getUniqueId());
    }

    @EventHandler
    public void preventDisplayDamage(EntityDamageEvent event) {
        if (event.getEntity() instanceof ItemDisplay || event.getEntity() instanceof Interaction) {
            if (event.getEntity().getPersistentDataContainer().has(placedKey, PersistentDataType.STRING)) {
                event.setCancelled(true);
            }
        }
    }

    private void openGadgetMenu(Player player, Gadget gadget, UUID deviceId) {
        if (deviceId == null) openDevices.remove(player.getUniqueId());
        else openDevices.put(player.getUniqueId(), deviceId);

        String title = "§8Chatly • " + gadget.title;
        Inventory inventory = Bukkit.createInventory(null, 27, title);
        switch (gadget.id) {
            case "phone", "tablet" -> {
                button(inventory, 10, Material.WRITABLE_BOOK, "§aСообщения", "Открой чат сервера в обычном чате Minecraft.");
                button(inventory, 12, Material.BOOK, "§eЗаметки", "Заметки Chatly: функция подготовлена для следующего обновления.");
                button(inventory, 14, Material.COMPARATOR, "§bНастройки", "Настройки смартфона Chatly.");
                button(inventory, 16, Material.CLOCK, "§dИгры", "Игровой раздел Chatly.");
            }
            case "pc" -> {
                button(inventory, 10, Material.COMPASS, "§bБраузер", "Встроенный игровой браузер пока не подключён.");
                button(inventory, 12, Material.CHEST, "§eФайлы", "Файловый раздел компьютера Chatly.");
                button(inventory, 14, Material.SLIME_BALL, "§aКалькулятор", "Калькулятор: введи выражение в чат через /chatly calc.");
                button(inventory, 16, Material.JUKEBOX, "§dИгры", "Игровой раздел компьютера.");
            }
            case "tv" -> {
                int channel = deviceId == null ? 1 : findDevice(deviceId, channelKey, 1);
                button(inventory, 11, Material.REDSTONE_TORCH, "§cПитание", "Включить или выключить телевизор.");
                button(inventory, 13, Material.MAP, "§eКанал " + channel, "Текущий канал телевизора.");
                button(inventory, 15, Material.ARROW, "§aСледующий канал", "Переключить канал.");
            }
            case "camera" -> {
                button(inventory, 13, Material.SPYGLASS, "§dКамера наблюдения", "Камера зарегистрирована. Просмотр трансляции потребует отдельной системы камер.");
            }
            case "lamp" -> {
                boolean on = deviceId != null && findDevice(deviceId, lampKey, 0) == 1;
                button(inventory, 13, Material.GLOWSTONE, on ? "§eЛампа: ВКЛ" : "§7Лампа: ВЫКЛ", "Переключить состояние лампы.");
            }
            case "speaker" -> {
                button(inventory, 10, Material.NOTE_BLOCK, "§bПриветствие", "Сказать приветствие.");
                button(inventory, 13, Material.BOOK, "§eПомощь", "Показать команды Chatly.");
                button(inventory, 16, Material.REDSTONE, "§aСтатус", "Показать состояние колонки.");
            }
        }
        button(inventory, 22, Material.BARRIER, "§cЗакрыть", "Закрыть меню.");
        player.openInventory(inventory);
    }

    private int findDevice(UUID id, NamespacedKey key, int fallback) {
        for (World world : Bukkit.getWorlds()) {
            var entity = world.getEntity(id);
            if (entity != null) return entity.getPersistentDataContainer().getOrDefault(key, PersistentDataType.INTEGER, fallback);
        }
        return fallback;
    }

    private void button(Inventory inventory, int slot, Material material, String name, String description) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(List.of("§7" + description));
        item.setItemMeta(meta);
        inventory.setItem(slot, item);
    }

    @EventHandler
    public void onMenuClick(InventoryClickEvent event) {
        String title = event.getView().getTitle();
        if (!title.startsWith("§8Chatly • ")) return;
        event.setCancelled(true);
        if (!(event.getWhoClicked() instanceof Player player)) return;
        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || !clicked.hasItemMeta()) return;
        String name = ChatColor.stripColor(clicked.getItemMeta().getDisplayName());
        UUID deviceId = openDevices.get(player.getUniqueId());

        if ("Закрыть".equals(name)) {
            player.closeInventory();
            openDevices.remove(player.getUniqueId());
            return;
        }
        if ("Следующий канал".equals(name) && deviceId != null) {
            updateDeviceInt(deviceId, channelKey, 1, 8);
            int channel = findDevice(deviceId, channelKey, 1);
            player.sendMessage("§6[Chatly TV] §fПереключено на канал " + channel + ".");
            reopenCurrentMenu(player, deviceId);
            return;
        }
        if ("Питание".equals(name)) {
            player.sendMessage("§6[Chatly TV] §fПитание телевизора переключено.");
            return;
        }
        if (name.startsWith("Лампа:") && deviceId != null) {
            updateDeviceInt(deviceId, lampKey, 0, 1);
            player.sendMessage("§e[Chatly] §fСостояние лампы изменено.");
            reopenCurrentMenu(player, deviceId);
            return;
        }
        switch (name) {
            case "Приветствие" -> player.sendMessage("§b[Chatly Speaker] §fПривет! Я умная колонка Chatly.");
            case "Помощь" -> player.sendMessage("§b[Chatly Speaker] §fКоманды: /chatly help, /chatly give <гаджет>.");
            case "Статус" -> player.sendMessage("§b[Chatly Speaker] §fКолонка работает.");
            case "Калькулятор" -> player.sendMessage("§a[Chatly PC] §fКалькулятор появится в следующем обновлении.");
            default -> {
                if (name.equals("Браузер") || name.equals("Файлы") || name.equals("Игры") ||
                    name.equals("Сообщения") || name.equals("Заметки") || name.equals("Настройки") ||
                    name.equals("Камера наблюдения")) {
                    player.sendMessage("§b[Chatly] §f" + name + ": раздел интерфейса открыт. Подключение расширенных функций будет добавлено отдельно.");
                }
            }
        }
    }

    private void updateDeviceInt(UUID id, NamespacedKey key, int defaultValue, int max) {
        for (World world : Bukkit.getWorlds()) {
            var entity = world.getEntity(id);
            if (entity == null) continue;
            PersistentDataContainer data = entity.getPersistentDataContainer();
            int value = data.getOrDefault(key, PersistentDataType.INTEGER, defaultValue);
            data.set(key, PersistentDataType.INTEGER, (value + 1) % (max + 1));
            return;
        }
    }

    private void reopenCurrentMenu(Player player, UUID deviceId) {
        for (World world : Bukkit.getWorlds()) {
            var entity = world.getEntity(deviceId);
            if (entity == null) continue;
            String id = entity.getPersistentDataContainer().get(placedKey, PersistentDataType.STRING);
            Gadget gadget = id == null ? null : GADGETS.get(id);
            if (gadget != null) openGadgetMenu(player, gadget, deviceId);
            return;
        }
    }

    @Override
    public void onPluginMessageReceived(String channel, Player player, byte[] message) {
        if (!BRIDGE_CHANNEL.equals(channel) || message.length > 256) return;
        String text = new String(message, java.nio.charset.StandardCharsets.UTF_8);
        if (!text.equals("HELLO|0.3.1")) return;
        fabricClients.add(player.getUniqueId());
        String response = "PAPER|1.21.11|1.0.0-paper";
        player.sendPluginMessage(this, BRIDGE_CHANNEL, response.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        player.sendMessage("§a[Chatly] §fFabric-мод Chatly Gadgets обнаружен. Связь с Paper установлена.");
    }

    @EventHandler
    public void onPlayerQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        fabricClients.remove(event.getPlayer().getUniqueId());
        openDevices.remove(event.getPlayer().getUniqueId());
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("status")) {
            sender.sendMessage("§b[Chatly] §fPaper bridge: §aactive");
            sender.sendMessage("§7Fabric clients connected: §f" + fabricClients.size());
            return true;
        }
        if (args.length > 0 && args[0].equalsIgnoreCase("modlist")) {
            sender.sendMessage("§b[Chatly] §fPlayers with Fabric mod:");
            for (UUID id : fabricClients) {
                Player online = Bukkit.getPlayer(id);
                if (online != null) sender.sendMessage("§7- §f" + online.getName());
            }
            return true;
        }
        if (args.length == 0 || args[0].equalsIgnoreCase("help")) {
            sender.sendMessage("§b§lChatly Gadgets §7— Paper Edition");
            sender.sendMessage("§f/chatly give <speaker|phone|tablet|pc|tv|camera|lamp> [игрок]");
            sender.sendMessage("§f/chatly give all [игрок]");
            sender.sendMessage("§f/chatly status | modlist");
            return true;
        }
        if (args[0].equalsIgnoreCase("give")) {
            if (!sender.hasPermission("chatly.admin")) {
                sender.sendMessage("§cНедостаточно прав.");
                return true;
            }
            Player target = args.length >= 3 ? Bukkit.getPlayerExact(args[2]) :
                (sender instanceof Player p ? p : null);
            if (target == null) {
                sender.sendMessage("§cУкажи онлайн-игрока: /chatly give phone <ник>");
                return true;
            }
            if (args.length < 2) {
                sender.sendMessage("§cУкажи гаджет. Доступно: speaker, phone, tablet, pc, tv, camera, lamp, all.");
                return true;
            }
            if (args[1].equalsIgnoreCase("all")) {
                for (Gadget gadget : GADGETS.values()) target.getInventory().addItem(createGadgetItem(gadget));
                sender.sendMessage("§aВсе шесть гаджетов выданы игроку " + target.getName() + ".");
                return true;
            }
            Gadget gadget = GADGETS.get(args[1].toLowerCase(Locale.ROOT));
            if (gadget == null) {
                sender.sendMessage("§cНеизвестный гаджет. Используй /chatly help.");
                return true;
            }
            target.getInventory().addItem(createGadgetItem(gadget));
            sender.sendMessage("§aВыдан гаджет " + gadget.title + " игроку " + target.getName() + ".");
            return true;
        }
        sender.sendMessage("§cНеизвестная команда. /chatly help");
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) return List.of("give", "help", "status", "modlist");
        if (args.length == 2 && args[0].equalsIgnoreCase("give")) {
            List<String> values = new ArrayList<>(GADGETS.keySet());
            values.add("all");
            return values;
        }
        if (args.length == 3 && args[0].equalsIgnoreCase("give")) {
            return Bukkit.getOnlinePlayers().stream().map(Player::getName).toList();
        }
        return List.of();
    }

    private record Gadget(String id, String title, String model, int modelData, String color) {}
}
