package cf.sqlskid.game.tile;

import cf.sqlskid.game.gfx.Assets;

import java.util.ArrayList;
import java.util.List;

public class TileManager {

    private List<Tile> tileList = new ArrayList<>();

    public TileManager()
    {
        tileList.add(new Tile(1, Assets.grass, false));
        tileList.add(new Tile(2, Assets.dirt, false));
        tileList.add(new Tile(3, Assets.stone, true));
        tileList.add(new Tile(4, Assets.goldBlock, false));
        tileList.add(new Tile(5, Assets.ironBlock, false));
        tileList.add(new Tile(6, Assets.plank, false));
        tileList.add(new Tile(7, Assets.water, true));
        tileList.add(new Tile(8, Assets.gravel, false));
    }

    public Tile getTileById(int id)
    {
        for(Tile tile: tileList)
        {
            if(tile.getId() == id)
            {
                return tile;
            }
        }
        return null;
    }

    public List<Tile> getTileList() {
        return tileList;
    }
}
