import java.util.List;

import org.jline.utils.AttributedString;

public class Game {
    public static void run(Engine engine, List<AttributedString> frame) {
        while (true) {
            int col=0, row=0;
            engine.draw(frame);

            Action action = engine.readAction();
            switch (action) {
                case UP:
                    row--;
                    break;
                case DOWN:
                    row++;
                    break;
                case LEFT:
                    col--;
                    break;
                case RIGHT:
                    col++;
                    break;
                case QUIT:
                    return;
                case ESCAPE:
                    return;
                default:
                    return;
            }
            if (action == null || action == Action.QUIT || action == Action.ESCAPE) {
                return;
            }

        }
    }
}
