import org.jline.terminal.*;

public class App {
    public static void main(String[] args) throws Exception {
        Terminal terminal = TerminalBuilder.builder().system(true).build();
        int[] dimensions = Engine.start(terminal);

        String[][] frame = new String[dimensions[0]][dimensions[1]];
        Engine.draw(frame);
        Thread.sleep(5000);

        Engine.stop(terminal);
    }
}
