package dev.dimonix.chatlygadgets;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

/** Full-screen Chatly device interface. Escape closes it through Screen's normal key handling. */
public final class GadgetScreen extends Screen {
    private final String device;
    private String page = "home";
    private final List<Button> controls = new ArrayList<>();

    public GadgetScreen(String device) {
        super(Component.literal("Chatly • " + device));
        this.device = device;
    }

    @Override
    protected void init() {
        controls.clear();
        int panelWidth = Math.min(520, width - 32);
        int left = (width - panelWidth) / 2;
        int top = Math.max(42, height / 2 - 100);
        int buttonWidth = Math.min(360, panelWidth - 48);
        int x = (width - buttonWidth) / 2;
        int y = top + 72;

        if (page.equals("home")) {
            if (device.equals("Смартфон") || device.equals("Планшет")) {
                add("🌐  Браузер", x, y, buttonWidth, () -> open("browser"));
                add("💬  Сообщения", x, y + 30, buttonWidth, () -> open("messages"));
                if (device.equals("Планшет")) add("📚  Учёба и книги", x, y + 150, buttonWidth, () -> open("study"));
                add("📝  Заметки", x, y + 60, buttonWidth, () -> open("notes"));
                add("🎮  Игры", x, y + 90, buttonWidth, () -> open("games"));
                add("⚙  Настройки", x, y + 120, buttonWidth, () -> open("settings"));
            } else if (device.equals("Компьютер") || device.equals("Ноутбук")) {
                add("🌐  Браузер", x, y, buttonWidth, () -> open("browser"));
                add("📁  Файлы", x, y + 30, buttonWidth, () -> open("files"));
                add("🎮  Игры", x, y + 60, buttonWidth, () -> open("games"));
                add("🧮  Калькулятор", x, y + 90, buttonWidth, () -> open("calculator"));
            } else if (device.equals("Телевизор")) {
                add("⏻  Питание", x, y, buttonWidth, () -> open("power"));
                add("◀  Предыдущий канал", x, y + 30, buttonWidth, () -> open("previous"));
                add("▶  Следующий канал", x, y + 60, buttonWidth, () -> open("next"));
                add("▦  Приложения", x, y + 90, buttonWidth, () -> open("tvapps"));
            } else if (device.equals("Колонка")) {
                add("Задать вопрос (без микрофона)", x, y, buttonWidth, () -> open("assistant"));
                add("Возможности", x, y + 30, buttonWidth, () -> open("help"));
            } else if (device.equals("Камера")) {
                add("Включить / выключить", x, y, buttonWidth, () -> open("camera"));
                add("Состояние", x, y + 30, buttonWidth, () -> open("status"));
            } else {
                add("Включить / выключить свет", x, y, buttonWidth, () -> open("lamp"));
            }
        } else {
            add("← Назад", x, y + 150, buttonWidth, () -> open("home"));
        }
        add("Закрыть  ·  Esc", x, y + 184, buttonWidth, this::onClose);
    }

    private void add(String label, int x, int y, int w, Runnable action) {
        Button button = Button.builder(Component.literal(label), b -> action.run())
                .bounds(x, y, w, 24).build();
        controls.add(button);
        addRenderableWidget(button);
    }

    private void open(String next) {
        page = next;
        clearWidgets();
        init();
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        g.fillGradient(0, 0, width, height, 0xF20B1220, 0xF2080D18);
        int panelWidth = Math.min(520, width - 32);
        int left = (width - panelWidth) / 2;
        int top = Math.max(24, height / 2 - 140);
        g.fill(left, top, left + panelWidth, height - 24, 0xFF151F30);
        g.fill(left, top, left + panelWidth, top + 3, 0xFF50D8E8);
        g.drawCenteredString(font, "CHATLY  /  DEVICE MODE", width / 2, top + 18, 0xFF64E4F2);
        g.drawCenteredString(font, device, width / 2, top + 38, 0xFFFFFFFF);
        g.drawCenteredString(font, pageTitle(), width / 2, top + 55, 0xFFB8C7D9);
        if (!page.equals("home")) {
            g.drawCenteredString(font, pageDescription(), width / 2, height - 48, 0xFFB8C7D9);
        }
        super.render(g, mouseX, mouseY, delta);
    }

    private String pageTitle() {
        return switch (page) {
            case "browser" -> "Браузер";
            case "messages" -> "Сообщения";
            case "study" -> "Учёба и книги";
            case "notes" -> "Заметки";
            case "files" -> "Файлы";
            case "games" -> "Игры";
            case "settings" -> "Настройки";
            case "calculator" -> "Калькулятор";
            case "power" -> "Питание телевизора";
            case "previous", "next" -> "Переключение канала";
            case "tvapps" -> "Приложения ТВ";
            case "assistant" -> "Умная колонка";
            case "help" -> "Возможности колонки";
            case "camera" -> "Управление камерой";
            case "status" -> "Состояние камеры";
            case "lamp" -> "Умная лампа";
            default -> "Главное меню";
        };
    }

    private String pageDescription() {
        return switch (page) {
            case "browser" -> "Демонстрационный экран браузера; интернет ещё не подключён.";
            case "messages" -> "Экран сообщений Chatly. Синхронизация пока не подключена.";
            case "study" -> "Раздел планшета для книг и учебных заметок (демо).";
            case "notes" -> "Заметки устройства (демо).";
            case "files" -> "Файловый экран устройства (демо).";
            case "games" -> "Игровой раздел устройства (демо).";
            case "settings" -> "Настройки смартфона (демо).";
            case "calculator" -> "Экран калькулятора (демо).";
            case "power" -> "Переключатель питания ТВ (демо).";
            case "previous", "next" -> "Переключение каналов (демо).";
            case "tvapps" -> "Приложения телевизора (демо).";
            case "assistant" -> "Голос не используется. Ввод текста будет добавлен отдельно.";
            case "help" -> "Меню управления колонкой.";
            case "camera", "status" -> "Экран управления камерой (демо).";
            case "lamp" -> "Экран управления лампой (демо).";
            default -> "";
        };
    }
}