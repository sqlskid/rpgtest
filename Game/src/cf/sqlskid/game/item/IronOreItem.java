package cf.sqlskid.game.item;

import cf.sqlskid.game.gfx.Assets;

import java.awt.image.BufferedImage;

public class IronOreItem extends Item {
    public IronOreItem() {
        super(2, Assets.ironOreItem);
        this.name = "Iron ore";
        stackable = true;
    }
}
