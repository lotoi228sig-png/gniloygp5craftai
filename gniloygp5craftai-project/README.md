# gniloygp5craftai

Мод для Minecraft 1.20.1 (Forge 47.3.0). Контент делается по самым залайканным комментариям в TikTok.

## Куда вставлять код
| Что добавляем | Файл |
|---|---|
| Предмет | `src/main/java/com/gniloygp5craftai/registry/ModItems.java` |
| Блок | `src/main/java/com/gniloygp5craftai/registry/ModBlocks.java` |
| Вкладка в креативе | `src/main/java/com/gniloygp5craftai/registry/ModCreativeTabs.java` |
| Новый реестр (мобы, звуки...) | `Gniloygp5craftai.java` (там, где `>>> ВСТАВЛЯТЬ СЮДА`) |
| Текстуры | `src/main/resources/assets/gniloygp5craftai/textures/` |
| Названия | `src/main/resources/assets/gniloygp5craftai/lang/` |

Для каждого нового предмета нужны: запись в `ModItems`, модель в `models/item/`, текстура в `textures/item/`, название в `lang`.
Для каждого нового блока ещё: `blockstates/`, `models/block/`, текстура в `textures/block/`, loot table в `data/gniloygp5craftai/loot_tables/blocks/`.

## Сборка
Каждый коммит собирает jar через GitHub Actions: вкладка Actions → последний запуск → Artifacts.
