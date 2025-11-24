package cf.sqlskid.game.gfx;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Fonts {

    public static Font pixel;
    public static Font pixelSmall;

    public Fonts() throws IOException, FontFormatException {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        pixel = Font.createFont(Font.TRUETYPE_FONT, this.getClass().getClassLoader().getResourceAsStream("assets/pixel.ttf")).deriveFont(16f);

        pixelSmall = Font.createFont(Font.TRUETYPE_FONT, this.getClass().getClassLoader().getResourceAsStream("assets/pixel.ttf")).deriveFont(12f);

        ge.registerFont(pixel);
        ge.registerFont(pixelSmall);
    }
}
