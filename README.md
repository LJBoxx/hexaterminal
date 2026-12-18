# hex

A terminal game written in Java, using [JLine](https://github.com/jline/jline3) for full-screen drawing and key input.

## Layout

- `terminalHex/src`: source files
  - `App.java`: entry point
  - `Engine.java`: terminal setup and teardown, drawing, key bindings
  - `Game.java`: game loop
  - `Action.java`: the inputs the game reacts to
- `terminalHex/lib`: the JLine jar
- `terminalHex/bin`: compiled classes (not tracked in git)

## Build and run

From the `terminalHex` folder:

```bash
javac -cp lib/jline-3.30.11.jar -d bin src/*.java
```

```bash
java -cp bin:lib/jline-3.30.11.jar App
```

Run it in a real terminal: an IDE's output panel can't switch to raw mode. On Windows, use `;` instead of `:` in the classpath.
