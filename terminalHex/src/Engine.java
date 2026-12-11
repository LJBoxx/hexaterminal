import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Scanner;

public class Engine {
    /* 
    public static void draw(String[][] frame) {
        for (int x = 0; x < frame.length; x++) {
            for (int y = 0; y < frame[x].length; y++) {
                
        }
    }
    
//*/

    public static void start() {
        System.out.println("\u001B[?1049h");
    }
    public static void stop() {
        System.out.println("\u001B[?1049l");
    }
    public static int[] getTerminalSize() {
        System.out.print("\033[999;999H\033[6n");
        StringBuilder sb = new StringBuilder();
        int ch;
        try{

            while ((ch = System.in.read()) != 'R') {
                if (ch == -1) break;
                sb.append((char) ch);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("failed to read terminal size", e);
        }
        String response = sb.toString();
        int bracketIndex = response.indexOf('[');
        String[] coords = response.substring(bracketIndex + 1).split(";");
        int rows = Integer.parseInt(coords[0]), cols = Integer.parseInt(coords[1]);
        System.out.print(rows + " " + cols);
        return new int[] {rows, cols};
    }
}
