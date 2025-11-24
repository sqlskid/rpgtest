package cf.sqlskid.game.object;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.gfx.Assets;

import java.awt.*;

public class OreObject extends Object{

    public OreObject() {
        super( 1, "Ore");
        solid = true;
        defaultAction = "Mine";
        availableActions.add("Mine");

    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void render(Graphics2D graphics) {
        graphics.drawImage(Assets.ironOre, (int) (getX() * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()),(int) (getY() * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getYOffset()), (Game.instance.tileSize * Game.instance.scale), (Game.instance.tileSize * Game.instance.scale) ,null);
    }
}
