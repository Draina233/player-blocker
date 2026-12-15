# Changelog

## 0.3.2 — new icon

### Changed

- **New icon.** The red prohibition sign is replaced by artwork of a player dissolving out of the
  world under a glowing block-out symbol. Same file, same 512×512 PNG — no code or behaviour
  change, so nothing to migrate.

`0.2.4` carries the same artwork on the 26.2 line.

## 0.2.4 — new icon for Minecraft 26.2

### Changed

- Same new icon as `0.3.2`, rebuilt for 26.2. No code change.
- The Fabric Loader requirement is lowered from `0.19.3` to `0.17.0`, matching `0.3.1` / `0.3.2`:
  the mode only uses `getConfigDir`, `getGameDir` and `isModLoaded`, and 0.17.0 is the first
  loader whose bundled Mixin understands the `JAVA_25` compatibility level this mod declares.

## 0.3.1

### Fixed

- **The Fabric Loader requirement was far stricter than it needed to be.** `0.3.0` declared
  `fabricloader >=0.20.1` — simply the version it happened to be compiled against — so it refused
  to load on older launchers while using nothing newer than `getConfigDir`, `getGameDir` and
  `isModLoaded`. It now declares `>=0.17.0`.
- `0.17.0` is the genuine floor, not a guess: it is the first loader that ships a Mixin
  understanding the `JAVA_25` compatibility level this mod's mixin config declares. Loader 0.16.x
  bundles sponge-mixin 0.15.0, which stops at `JAVA_22`, and the game itself cannot start on 26.3
  there anyway.
- The build still compiles against loader 0.20.1. Only the declared minimum moved, and
  `gradle.properties` now keeps `loader_min` as a separate value so the two cannot drift back
  into one.

Replace `0.3.0` with this build; nothing else changed.

## 0.3.0 — Minecraft 26.3

Same feature set for the 26.3 game line. No behaviour change and nothing to migrate: the existing
`config/playerblocker/blocklist.json` is read as-is.

### Compatibility

- Targets Minecraft 26.3 with Fabric Loader 0.20.1+ and Fabric API 0.169.0+26.3.
- All fourteen hooks were re-checked against the 26.3 client before the build: the chat funnel,
  the suggestion trimmer, the hitbox renderer, the render dispatcher, the listed/online player
  collections, sound, particles, the sidebar predicate, plus the Xaero (26.6.3), Jade (26.3.5)
  and Simple Voice Chat (2.6.27) integration points. Every signature is unchanged, so the source
  is byte-identical to 0.2.3.
- `0.2.3` remains published for 26.2. The two jars are not interchangeable: each carries a
  `minecraft ~26.x` guard.

## 0.2.3

### Added

- **Hitbox channel.** With F3+B on, a blocked player's white hitbox outline used to keep walking
  around after the body was gone, which gave their exact position away. `EntityHitboxDebugRenderer`
  now skips that one entity. Enabled by default, and it also answers to the `model` switch, so
  existing entries pick it up without any action.

## 0.2.2 — first public release

First version published to Modrinth.

### Channels

Thirteen independent, per-player switches: model, name tag, outline, tab list, chat, system
messages, command suggestions, sound, voice, minimap, Jade tooltip, particles, sidebar.

Eleven default to on. `particles` and `sidebar` default to off because they match on position or
plain text rather than on a UUID.

### Included

- Blocklist keyed on UUID, with a name snapshot for display, persisted atomically with a rolling
  backup.
- Global scope by default; per-server scope available via `here`.
- Full command set under `/pb`, all of it mirrored in a GUI reachable from Mod Menu.
- `/pb add` completion and the GUI picker list every player the server has reported, not only the
  ones currently nearby.
- Whole-token, case-insensitive text matching for the channels that carry no UUID — `Alex` does not
  match `Alex2` or `Alexander`.
- Soft integration with Xaero's Minimap, Jade and Simple Voice Chat; their hooks are skipped when
  the mod is absent, so none of them become a dependency.
- Dry-run mode and a local hidden-chat log, so a heuristic channel can be audited before it is
  trusted.
