# EZDiscordCmd

EZDiscordCmd is a Paper 1.21.x plugin that adds a configurable `/discord` command and an admin `/ezdiscord reload` command.

## Features

- `/discord`
  - Sends configured `message.discord` lines
  - Replaces `%link%` with `message.link`
  - Plays optional pling sound for players
  - Works from console (colors are stripped)
- `/ezdiscord reload`
  - Reloads `config.yml`
  - Sends configured `message.reload` lines
  - Requires `ezdiscord.admin` for players
  - Console can always run it

## Build

```bash
mvn clean package
```

## Usage

- `/discord`
- `/ezdiscord reload`

## Permissions

- `ezdiscord.admin` (default: op)

## Configuration

Default `config.yml`:

```yml
message:
  reload: 
    -  "&#00A4FC&l•&r &f&nReloaded the config!"
  discord:
   -  "&#00A4FCᴊᴏɪɴ ᴛʜᴇ 2bz.org ᴄᴏᴍᴍᴜɴɪᴛʏ"
   -  "&#00A4FC&l•&r &f&n%link%"
  link: "discord.gg/2bz"

sounds:
  pling:
    enabled: true
    sound: BLOCK_NOTE_BLOCK_PLING
    volume: 0.5
    pitch: 1.0
```

## GitHub Actions

Workflow at `.github/workflows/build.yml`:

- Builds on push to `main`
- Uploads built JAR artifact
- On tag push matching `v*`, creates a GitHub release and uploads JAR
