import java.util.ArrayList;
import java.util.List;

import org.jline.terminal.*;
import org.jline.utils.*;

public class App {
    public static void main(String[] args) throws Exception {
        Terminal terminal = TerminalBuilder.builder().system(true).build();
        Display display = new Display(terminal, true);
        Size size = terminal.getSize();
        List<AttributedString> lignes = new ArrayList<>();
            lignes.add(new AttributedString(""));
            lignes.add(new AttributedString("Hello World!"));
        
        Engine.start(terminal);  

        Engine.draw(display, lignes, size);
        
        Thread.sleep(99000);

        Engine.stop(terminal);
    }
}
