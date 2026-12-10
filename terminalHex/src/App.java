public class App {
    public static void main(String[] args) throws Exception {
        String[][] frame;
        Engine.start(frame);
        Thread.sleep(5000);

        Engine.stop();
    }
}
