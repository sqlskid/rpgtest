package cf.sqlskid.game.item.cosmetic;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.entity.Direction;
import cf.sqlskid.game.entity.EntityLiving;
import cf.sqlskid.game.gfx.Assets;

import java.awt.*;
import java.awt.image.BufferedImage;

public class ConstructionHat extends CosmeticItem{
    public ConstructionHat() {
        super(8, Assets.constructionHat);
        this.name = "Construction hat";
        availableActions.add("Heal");
        availableActions.add("Vanish");
        availableActions.remove("Drop");
    }

    @Override
    public void render(Graphics2D graphics2D, Direction direction, EntityLiving entityLiving) {
        graphics2D.drawImage(Assets.constructionHatW, (int) (entityLiving.x * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()), (int) (entityLiving.y * (Game.instance.tileSize * Game.instance.scale) - Game.instance.camera.getYOffset()), 64,64,null);
    }
}
