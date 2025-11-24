package cf.sqlskid.game.entity.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.entity.EntityMonster;
import cf.sqlskid.game.gfx.Assets;

import java.awt.*;
import java.awt.image.BufferedImage;

public class EntityRat extends EntityMonster {

    public EntityRat()
    {
        this.entityID = 4;
        this.health = 5;
        this.maxHealth = 5;

        this.availableActions.add("Attack");
        this.defaultAction = "Attack";
    }

    @Override
    public void render(Graphics2D graphics) {
        graphics.drawImage(Assets.rat, (int) (x * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()),(int) (y * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getYOffset()), (Game.instance.tileSize * Game.instance.scale), (Game.instance.tileSize * Game.instance.scale),null);
    }
}
