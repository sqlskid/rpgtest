package cf.sqlskid.game.object;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.gfx.Assets;

import java.awt.*;

public class FlowersObject extends Object{

    public FlowersObject(){
        super(4, "Flowers");
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void render(Graphics2D graphics) {
        graphics.drawImage(Assets.flowers, (int) (getX() * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()),(int) (getY() * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getYOffset()), (Game.instance.tileSize * Game.instance.scale), (Game.instance.tileSize * Game.instance.scale) ,null);

    }
}
