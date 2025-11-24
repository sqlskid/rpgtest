package cf.sqlskid.game.world;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.entity.Entity;

import java.util.List;

public class WorldManager {

    public void setWorld(int[][] tiles,  int size)
    {
        World world = new World(size,size);
        world.tiles = tiles;
        Game.instance.theWorld = world;
    }

    public String getWorldInString(World world){
        return "WIP";
    }

}
