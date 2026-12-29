import java.io.IOException;
import java.util.List;

import org.jline.keymap.BindingReader;
import org.jline.keymap.KeyMap;
import org.jline.terminal.Attributes;
import org.jline.terminal.Size;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import org.jline.utils.AttributedString;
import org.jline.utils.Display;
import org.jline.utils.InfoCmp.Capability;

public class Engine implements AutoCloseable {
    private final Terminal terminal;
    private final Display display;
    private final BindingReader bindingReader;
    private final KeyMap<Action> keyMap;
    private final Attributes savedAttributes;

    public Engine() throws IOException {
        terminal = TerminalBuilder.builder().system(true).build();
        display = new Display(terminal, true);
        bindingReader = new BindingReader(terminal.reader());
        keyMap = createKeyMap(terminal);

        terminal.puts(Capability.enter_ca_mode);
        terminal.puts(Capability.cursor_invisible);
        terminal.puts(Capability.clear_screen);
        savedAttributes = terminal.enterRawMode();
        terminal.puts(Capability.keypad_xmit);
        terminal.flush();
    }

    private static KeyMap<Action> createKeyMap(Terminal terminal) {
        KeyMap<Action> keys = new KeyMap<>();
        keys.bind(Action.UP, KeyMap.key(terminal, Capability.key_up));
        keys.bind(Action.DOWN, KeyMap.key(terminal, Capability.key_down));
        keys.bind(Action.LEFT, KeyMap.key(terminal, Capability.key_left));
        keys.bind(Action.RIGHT, KeyMap.key(terminal, Capability.key_right));
        keys.bind(Action.ENTER, "\r");
        keys.bind(Action.QUIT, "q");
        keys.bind(Action.ESCAPE, KeyMap.esc());
        return keys;
    }

    public void draw(List<AttributedString> lines) {
        Size size = terminal.getSize();
        display.resize(size.getRows(), size.getColumns());
        display.update(lines, size.cursorPos(lines.size(), 8));
    }

    public int[] getSize() {
        return new int[] { terminal.getSize().getRows(), terminal.getSize().getColumns() };
    }

    public Action readAction() {
        return bindingReader.readBinding(keyMap);
    }

    @Override
    public void close() throws IOException {
        terminal.puts(Capability.keypad_local);
        terminal.setAttributes(savedAttributes);
        terminal.puts(Capability.cursor_visible);
        terminal.puts(Capability.exit_ca_mode);
        terminal.flush();
        terminal.close();
    }
}
