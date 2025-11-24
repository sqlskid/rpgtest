package cf.sqlskid.game.item.cosmetic;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.entity.Direction;
import cf.sqlskid.game.entity.EntityLiving;
import cf.sqlskid.game.gfx.Assets;

import java.awt.*;
import java.awt.image.BufferedImage;

public class TopHatItem extends CosmeticItem{

    public TopHatItem() {
        super(5, Assets.topHat);
        this.name = "Top Hat";
        this.stackable = false;
    }

    @Override
    public void render(Graphics2D graphics2D, Direction direction, EntityLiving entityLiving) {
        graphics2D.drawImage(Assets.topHatC, (int) (entityLiving.x * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()), (int) (entityLiving.y * (Game.instance.tileSize * Game.instance.scale) - Game.instance.camera.getYOffset()), 64,64,null);
    }
}
