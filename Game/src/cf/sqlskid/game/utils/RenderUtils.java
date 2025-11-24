package cf.sqlskid.game.utils;

import cf.sqlskid.game.gfx.Fonts;

import java.awt.*;

public class RenderUtils {

    public static void renderToolTip(Graphics2D g, String text, int x, int y)
    {
        g.setFont(Fonts.pixelSmall);
        g.setColor(Color.YELLOW);
        g.fillRect(x- 5,y -5,g.getFontMetrics().stringWidth(text) + 20, 30);

        g.setColor(Color.BLACK);
        g.fillRect(x,y ,g.getFontMetrics().stringWidth(text) + 10, 20);

        g.setColor(Color.WHITE);

        g.drawString(text, x + 2,y +15);
    }
}
