package cf.sqlskid.game.item;

import cf.sqlskid.game.gfx.Assets;

import java.awt.image.BufferedImage;

public class CoinsItem extends Item {
    public CoinsItem() {
        super(3, Assets.coins);
        this.name = "Coins";
        this.stackable = true;
    }
}
