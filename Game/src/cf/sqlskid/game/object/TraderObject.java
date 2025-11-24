package cf.sqlskid.game.object;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.gfx.Assets;

import java.awt.*;

public class TraderObject extends Object{

    public TraderObject() {
        super(2, "Trader");
        availableActions.add("Trade");
        defaultAction = "Trade";
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void render(Graphics2D graphics) {
        graphics.drawImage(Assets.duke, (int) (getX() * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()),(int) (getY() * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getYOffset()), (Game.instance.tileSize * Game.instance.scale), (Game.instance.tileSize * Game.instance.scale),null);
    }
}
