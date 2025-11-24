package cf.sqlskid.game.tile;

import java.awt.image.BufferedImage;

public class Tile {

    private int id;

    private BufferedImage sprite;

    private boolean solid = false;

    public Tile(int id,BufferedImage sprite)
    {
        this.id = (byte) id;
        this.sprite = sprite;
    }


    public Tile(int id,BufferedImage sprite, boolean solid)
    {
        this.id = (byte) id;
        this.sprite = sprite;
        this.solid = solid;
    }

    public int getId() {
        return id;
    }

    public boolean isSolid() {
        return solid;
    }

    public void setSolid(boolean solid) {
        this.solid = solid;
    }

    public BufferedImage getSprite() {
        return sprite;
    }
}
