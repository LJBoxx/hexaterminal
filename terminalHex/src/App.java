import java.util.ArrayList;
import java.util.List;

import org.jline.utils.AttributedString;

public class App {
    public static void main(String[] args) throws Exception {
        List<AttributedString> lines = new ArrayList<>(List.of(
                new AttributedString("welcome to hexgame, left/right to select mode and press enter/space to start"),
                new AttributedString("1:1v1 2:computer easy 3: computer hard"),
                new AttributedString("Mode: 0")
            )
        );
        try (Engine engine = new Engine()) {
            engine.draw(lines);
            Game.run(engine, lines);
        }
    }
}
