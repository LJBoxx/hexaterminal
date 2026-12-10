import java.util.Scanner;

public class Engine {
    /* 
    public static void draw(String[][] frame) {
        for (int x = 0; x < frame.length; x++) {
            for (int y = 0; y < frame[x].length; y++) {
                
        }
    }
    
//*/

    public static void start(String[][] f) {
        System.out.println("\u001B[?1049h");
        f = new String[][];
    }
    public static void stop() {
        System.out.println("\u001B[?1049l");
    }
    public static int[] getTerminalSize() {
        int[] ret = new int[2];
        System.out.print("\033[999;999H\033[6n");
        return ret;
    }
}
