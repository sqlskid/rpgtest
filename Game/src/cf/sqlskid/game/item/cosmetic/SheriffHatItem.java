package cf.sqlskid.game.item.cosmetic;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.entity.Direction;
import cf.sqlskid.game.entity.EntityLiving;
import cf.sqlskid.game.gfx.Assets;

import java.awt.*;

public class SheriffHatItem extends CosmeticItem{
    public SheriffHatItem() {
        super(4, Assets.sheriffHat);
        this.stackable = false;
        this.name = "Sheriff Hat";
    }

    @Override
    public void render(Graphics2D graphics2D, Direction direction, EntityLiving entityLiving) {
        switch (direction) {
            case RIGHT:
                graphics2D.drawImage(Assets.sheriffHatC, (int) (entityLiving.x * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()), (int) (entityLiving.y * (Game.instance.tileSize * Game.instance.scale) - Game.instance.camera.getYOffset()), 64, 64, null);
                break;
            case LEFT:
                graphics2D.drawImage(Assets.sheriffHatC, (int) (entityLiving.x * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()), (int) (entityLiving.y * (Game.instance.tileSize * Game.instance.scale) - Game.instance.camera.getYOffset()), 64, 64, null);
                break;
            case UP:
                graphics2D.drawImage(Assets.sheriffHatBackwardsC, (int) (entityLiving.x * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()), (int) (entityLiving.y * (Game.instance.tileSize * Game.instance.scale) - Game.instance.camera.getYOffset()), 64, 64, null);
                break;
            case DOWN:
                graphics2D.drawImage(Assets.sheriffHatC, (int) (entityLiving.x * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()), (int) (entityLiving.y * (Game.instance.tileSize * Game.instance.scale) - Game.instance.camera.getYOffset()), 64, 64, null);
                break;
        }
    }
}
