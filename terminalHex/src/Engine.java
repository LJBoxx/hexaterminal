import java.io.IOException;
import org.jline.terminal.*;

public class Engine {
    public static void draw(String[][] frame) {
        for (int x = 0; x < frame.length; x++) {
            for (int y = 0; y < frame[x].length; y++) {
                System.out.print(frame[x][y]);
            }
            System.out.println();
        }
    }

    public static int[] start(Terminal terminal) throws IOException {
        terminal = TerminalBuilder.builder().system(true).build();
        int[] dimensions = getTerminalSize(terminal);
        return new int[] {dimensions[0], dimensions[1]};
    }

    public static void stop(Terminal terminal) throws IOException {
        terminal.close();
    }

    public static int[] getTerminalSize(Terminal terminal) {
        Size size = terminal.getSize();
        return new int[] {size.getRows(), size.getColumns()};
    }
}
