package cf.sqlskid.game.object;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.gfx.Assets;

import java.awt.*;

public class FishingSpotObject extends Object{

    public FishingSpotObject() {
        super(3, "Fishing spot");
        defaultAction = "Fish";
        availableActions.add("Fish");
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void render(Graphics2D graphics) {
        graphics.drawImage(Assets.fishingSpot, (int) (getX() * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()),(int) (getY() * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getYOffset()), (Game.instance.tileSize * Game.instance.scale), (Game.instance.tileSize * Game.instance.scale),null);
    }
}
