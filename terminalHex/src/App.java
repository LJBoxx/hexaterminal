import java.util.ArrayList;
import java.util.List;

import org.jline.utils.AttributedString;

public class App {
    public static void main(String[] args) throws Exception {
        List<AttributedString> lines = new ArrayList<>(List.of(
                new AttributedString(""),
                new AttributedString("Hello World!")
            )
        );
        try (Engine engine = new Engine()) {
            engine.draw(lines);
            Game.run(engine, lines);
        }
    }
}
