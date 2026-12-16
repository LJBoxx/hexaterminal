import java.io.IOException;
import org.jline.terminal.*;
import org.jline.utils.*;
import org.jline.utils.InfoCmp.Capability;
import org.jline.keymap.*;

import java.util.List;
/**
 * Keymap
 */
enum Action {
    UP,
    DOWN,
    LEFT,
    RIGHT,
    ENTER,
    QUIT,
    ESCAPE
}

public class Engine {
    private static KeyMap<Action> key = new KeyMap<>();
    
    public Engine(Terminal terminal) {
        key.bind(Action.UP,   KeyMap.key(terminal, Capability.key_up));
        key.bind(Action.DOWN,    KeyMap.key(terminal, Capability.key_down));
        key.bind(Action.LEFT, KeyMap.key(terminal, Capability.key_left));
        key.bind(Action.RIGHT, KeyMap.key(terminal, Capability.key_right));
        key.bind(Action.ENTER, "\r");
        key.bind(Action.QUIT, "q");
        key.bind(Action.ESCAPE, "\0");
    }
    
    public static void start(Terminal terminal)  throws IOException {
        terminal.puts(Capability.enter_ca_mode);
        terminal.puts(Capability.cursor_invisible);
        terminal.puts(Capability.clear_screen);
        terminal.enterRawMode(); 
        terminal.puts(Capability.keypad_xmit);
        terminal.flush();
    }
    
    public static void draw(Display display, List<AttributedString> l, Size s) {
        display.resize(s.getRows(), s.getColumns());
        display.update(l, s.cursorPos(l.size(), 8));
    }

    public static void stop(Terminal terminal) throws IOException { 
        terminal.puts(Capability.cursor_visible);
        terminal.puts(Capability.exit_ca_mode);
        terminal.flush();
        terminal.close();
    }

    public static int[] getTerminalSize(Terminal terminal) {
        Size size = terminal.getSize();
        return new int[] {size.getRows(), size.getColumns()};
    }

    public static int getInput() {
        int key;
        try {
            //read key input
        } catch (IOException e) { 
            key = -1;
        }
        return key;
    }
}
