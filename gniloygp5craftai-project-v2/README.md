# gniloygp5craftai

Мод для Minecraft 1.20.1 (Forge 47.3.0). Контент делается по самым залайканным комментариям в TikTok.

## Что уже есть: противогаз ГП-5
- **Сумка** — ЛКМ, мини-игра (нажать обе пуговицы), потом меню: маска, фильтр, шайба.
- **Фильтр ГП-5** — Shift+ЛКМ открывает меню (крышка сверху, пломба снизу). Удержание ЛКМ — понюхать (прочность в %), работает только если крышка и пломба сняты.
- **Шайба** — ЛКМ, мини-игра (нажать крышечку), потом слот с 8 незапотевающими плёнками.
- **Противогаз** — Shift+ЛКМ: слоты под плёнки на линзах и слот под фильтр. Надевается на голову ПКМ.
- Фильтр с крышкой/пломбой или выработанный (0%) в надетом противогазе = кислород кончается, потом удушье.
- Нет плёнок на линзах + бег = экран запотевает.
- Глаза видны через линзы (прозрачные дырки в `textures/models/armor/gp5_layer_1.png`).

## Куда вставлять код
| Что добавляем | Файл |
|---|---|
| Предмет | `src/main/java/com/gniloygp5craftai/registry/ModItems.java` |
| Блок | `src/main/java/com/gniloygp5craftai/registry/ModBlocks.java` |
| Вкладка в креативе | `src/main/java/com/gniloygp5craftai/registry/ModCreativeTabs.java` |
| Новый реестр (мобы, звуки...) | `Gniloygp5craftai.java` (где `>>> ВСТАВЛЯТЬ СЮДА`) |
| Новый пакет | `network/ModNetwork.java` |
| Логика противогаза | `inventory/GasMaskData.java` |
| Текстуры | `src/main/resources/assets/gniloygp5craftai/textures/` |
| Названия | `src/main/resources/assets/gniloygp5craftai/lang/` |

## Сборка
Каждый коммит собирает jar через GitHub Actions: вкладка Actions -> последний запуск -> Artifacts.
