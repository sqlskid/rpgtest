package cf.sqlskid.rpgserver.tile;

import java.util.Arrays;

public class Tiles {

    public static final boolean[] tiles = new boolean[999];

    static {
        Arrays.fill(tiles, false);
        tiles[3] = true;
        tiles[7] = true;
    }

}
