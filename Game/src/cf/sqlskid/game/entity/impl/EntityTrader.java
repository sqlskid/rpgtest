package cf.sqlskid.game.entity.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.entity.EntityNPC;
import cf.sqlskid.game.gfx.Assets;

import java.awt.*;

public class EntityTrader extends EntityNPC {

    public EntityTrader(){
        this.name = "Duke";
        this.entityID = 3;
        availableActions.add("Trade");
        defaultAction = "Trade";
    }

    @Override
    public void render(Graphics2D graphics) {
        graphics.drawImage(Assets.duke, (int) (x * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()),(int) (y * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getYOffset()), (Game.instance.tileSize * Game.instance.scale), (Game.instance.tileSize * Game.instance.scale),null);
    }

    @Override
    public void tick() {

    }
}
