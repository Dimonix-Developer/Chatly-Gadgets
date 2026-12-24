package dev.dimonix.chatlygadgets;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

/** In-game control panel opened by using a Chatly gadget block. */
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
        int left = width / 2 - 100;
        int y = height / 2 - 48;

        if (page.equals("home")) {
            if (device.equals("Смартфон") || device.equals("Компьютер")) {
                add("🌐  Браузер", left, y, () -> open("browser"));
                add("💬  Сообщения", left, y + 26, () -> open("messages"));
                add("🎮  Игры", left, y + 52, () -> open("games"));
                add(device.equals("Компьютер") ? "🧮  Калькулятор" : "⚙  Настройки",
                        left, y + 78, () -> open(device.equals("Компьютер") ? "calculator" : "settings"));
            } else if (device.equals("Телевизор")) {
                add("⏻  Включить / выключить", left, y, () -> open("power"));
                add("◀  Предыдущий канал", left, y + 26, () -> open("previous"));
                add("▶  Следующий канал", left, y + 52, () -> open("next"));
                add("▦  Приложения", left, y + 78, () -> open("tvapps"));
            } else if (device.equals("Колонка")) {
                add("Задать вопрос", left, y, () -> open("assistant"));
                add("Возможности", left, y + 26, () -> open("help"));
            } else if (device.equals("Камера")) {
                add("Включить / выключить", left, y, () -> open("camera"));
                add("Состояние", left, y + 26, () -> open("status"));
            } else {
                add("Включить / выключить свет", left, y, () -> open("lamp"));
            }
        } else {
            add("← Назад", left, y + 78, () -> open("home"));
        }
        add("Закрыть", left, y + 108, this::onClose);
    }

    private void add(String label, int x, int y, Runnable action) {
        Button button = Button.builder(Component.literal(label), b -> action.run())
                .bounds(x, y, 200, 22).build();
        controls.add(button);
        addRenderableWidget(button);
    }

    private void open(String next) {
        page = next;
        clearWidgets();
        init();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(font, "Chatly " + device, width / 2, height / 2 - 78, 0x55DDF5);
        graphics.drawCenteredString(font, pageTitle(), width / 2, height / 2 - 63, 0xFFFFFF);
        if (!page.equals("home")) {
            graphics.drawCenteredString(font, pageDescription(), width / 2, height / 2 + 57, 0xB8C7D9);
        }
        super.render(graphics, mouseX, mouseY, delta);
    }

    private String pageTitle() {
        return switch (page) {
            case "browser" -> "Браузер";
            case "messages" -> "Сообщения";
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
            case "browser" -> "Локальный экран браузера Chatly (демо)";
            case "messages" -> "Раздел сообщений Chatly (демо)";
            case "games" -> "Игровой раздел Chatly (демо)";
            case "settings" -> "Настройки смартфона (демо)";
            case "calculator" -> "Калькулятор будет работать в следующем обновлении";
            case "power" -> "Переключатель питания — интерфейс подготовлен";
            case "previous", "next" -> "Выбор канала — интерфейс подготовлен";
            case "tvapps" -> "Приложения телевизора (демо)";
            case "assistant" -> "Ввод вопросов без микрофона появится следующим этапом";
            case "help" -> "Колонка поддерживает меню управления";
            case "camera", "status" -> "Управление наблюдением (пока демонстрационный экран)";
            case "lamp" -> "Управление светом (пока демонстрационный экран)";
            default -> "";
        };
    }
}
