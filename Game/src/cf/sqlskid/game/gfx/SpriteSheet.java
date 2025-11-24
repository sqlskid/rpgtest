package cf.sqlskid.game.gfx;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.Buffer;
import java.util.Objects;

public class SpriteSheet {

    private BufferedImage sheet;

    public SpriteSheet(String path)
    {
        try {
            this.sheet = ImageIO.read(Objects.requireNonNull(this.getClass().getClassLoader().getResourceAsStream(path)));
        } catch (IOException e) {
            e.printStackTrace();
        }
        if(sheet == null)
        {
            System.out.println("ERROR, SPRITESHEET NOT LOADED");
            return;
        }
    }

    public BufferedImage crop(int x, int y, int width, int height)
    {
        return sheet.getSubimage(x,y,width,height);
    }
}
