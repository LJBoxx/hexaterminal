import java.io.IOException;
import org.jline.terminal.*;
import org.jline.utils.*;
import org.jline.utils.InfoCmp.Capability;

import java.util.ArrayList;
import java.util.List;


public class Engine {
    
    public static void start(Terminal terminal)  throws IOException {
        //terminal.puts(Capability.enter_ca_mode);
        terminal.puts(Capability.cursor_invisible);
    }
    
    public static void draw(Display display, List l, Size s) {
        display.update(l, s.cursorPos(l.size(), 0));
    }

    public static void stop(Terminal terminal) throws IOException {
        terminal.close();
    }

    public static int[] getTerminalSize(Terminal terminal) {
        Size size = terminal.getSize();
        return new int[] {size.getRows(), size.getColumns()};
    }
}
