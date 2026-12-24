# Chatly Gadgets — Minecraft Java 1.21.11

## Что скачивать

| Файл | Назначение | Установка |
|---|---|---|
| **Fabric MOD (JAR)** | Добавляет настоящие блоки Chatly и интерфейсы гаджетов | В папку `mods` у каждого игрока и на сервер |
| **DATAPACK (ZIP)** | Выдаёт настоящие блоки командами | В папку `datapacks` мира сервера |
| **RESOURCEPACK (ZIP)** | Дополнительные модели предметов/гаджетов для датапак-демо | В меню «Наборы ресурсов» |

## Установка на Fabric-сервер

1. Установи один и тот же совместимый Fabric-мод Chatly Gadgets на сервер и на каждый клиент.
2. Положи ZIP **DATAPACK** в папку мира сервера: `datapacks`.
3. Перезагрузи мир или выполни `/reload`.
4. Выдай себе блоки командой:

```mcfunction
/function chatly:give
```

5. Выбери компьютер, смартфон, телевизор, колонку, камеру или лампу в хотбаре и поставь ПКМ на подходящую поверхность. Убрать блок можно обычным способом.

## Что выдаёт датапак

- `chatly_gadgets:desktop_pc` — компьютер
- `chatly_gadgets:smartphone` — смартфон
- `chatly_gadgets:smart_tv` — телевизор
- `chatly_gadgets:smart_speaker` — колонка
- `chatly_gadgets:security_camera` — камера
- `chatly_gadgets:smart_lamp` — лампа

**Важно:** датапак не создаёт новые блоки. Он выдаёт блоки, зарегистрированные Fabric-модом. Без мода команда `/function chatly:give` не сможет выдать эти предметы. Ресурспак сам по себе также не заменяет мод.

## Сборка

Открой вкладку **Actions** репозитория и скачай ZIP-артефакт из последнего успешного запуска workflow **Package separate Minecraft packs**. JAR мода собирается workflow **Build Chatly Gadgets**.

Minecraft Java 1.21.11 · Java 21 · Fabric Loader и Fabric API.
