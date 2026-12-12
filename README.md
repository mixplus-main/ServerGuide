# ServerGuide

A lightweight and configurable Minecraft server guide plugin.

ServerGuide allows server administrators to display server rules and information using customizable text, colors, hover events, and click events.

## Features

- Display server rules with `/rule`
- Display server information with `/info`
- Customizable YAML configuration
- Text color formatting
- Hover events
- Click events
- Configuration reload support
- Multi-version project architecture

## Commands

| Command      | Description                 |
|--------------|-----------------------------|
| `/rule`      | Displays server rules       |
| `/info`      | Displays server information |
| `/sg reload` | Reloads the configuration   |

## Text Formatting

ServerGuide supports color tags.

Example:

```yaml
rule:
  - "<red>Red Text"
  - "<green>Green Text"
  - "<gold>Gold Text"
```

## Methods

Methods allow you to attach Hover and Click events to specific text.

### Syntax

```text
<$method_name>Text<$/method_name>
```

Example:

```yaml
rule:
  - "<$discord>Join our Discord<$/discord>"

method:
  discord:
    hover:
      - "<yellow>Join our Discord server"
      - "<gray>Click to open the invitation link"
    click:
      type: url
      value: "https://discord.gg/example"
```

### Hover

Displays additional text when a player hovers over the method text.

- Supports multiple lines.
- Supports color tags.

### Click

Defines the action performed when a player clicks the method text.

Available types:

| Type      | Description                       |
|-----------|-----------------------------------|
| `url`     | Opens a URL in the browser.       |
| `command` | Executes a command as the player. |
| `copy`    | Copies text to the clipboard.     |

The `value` field must be a single string.

Example:

```yaml
method:
  spawn:
    click:
      type: command
      value: "/spawn"

  discord:
    click:
      type: url
      value: "https://discord.gg/example"

  copy:
    click:
      type: copy
      value: "Server IP: play.example.com"
```

Hover and Click events can be used together.

## Configuration

ServerGuide uses `config.yml` to store server rules, information, and method definitions.

The configuration can be reloaded without restarting the server:

```text
/sg reload
```

## Requirements

- Minecraft server running Paper
- Java 21 or later

## Supported Versions

- Paper 1.21.8

Additional Minecraft versions may be supported in future releases.

## License

See [LICENSE](LICENSE) for details.