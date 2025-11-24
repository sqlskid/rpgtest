package cf.sqlskid.game.item;

import cf.sqlskid.game.gfx.Assets;

import java.awt.image.BufferedImage;

public class FishingRodItem extends Item{

    public FishingRodItem() {
        super(6, Assets.fishingRod);
        this.stackable = false;
        this.name = "Fishing rod";
    }
}
