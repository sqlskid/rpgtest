package cf.sqlskid.game.item.consumable;

import cf.sqlskid.game.gfx.Assets;

import java.awt.image.BufferedImage;

public class RawFishItem extends ConsumableItem{

    public RawFishItem() {
        super(7, Assets.rawFish);
        this.stackable = true;
        this.name = "Raw fish";
        this.regenerate = 1;
    }
}
