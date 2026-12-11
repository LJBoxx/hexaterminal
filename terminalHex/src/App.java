public class App {
    public static void main(String[] args) throws Exception {
        String[][] frame;
        Engine.start();
        
        frame = new String[Engine.getTerminalSize('x')[0]][Engine.getTerminalSize('y')[1]];

        Thread.sleep(5000);

        Engine.stop();
    }
}
