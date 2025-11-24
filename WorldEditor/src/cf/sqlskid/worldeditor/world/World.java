package cf.sqlskid.worldeditor.world;

public class World {
    protected int[][] tiles;
    protected int sizeX;
    protected int sizeY;

    public World(int sizeX, int sizeY){
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.tiles = new int[sizeX][sizeY];
    }

    public int getTile(int x, int y) {
        if (x < 0 || y < 0 || x >= sizeX || y >= sizeY) return 0;
        return tiles[x][y];
    }

    public void setTile(int x, int y, int id) {
        if (x < 0 || y < 0 || x >= sizeX || y >= sizeY) return;
        tiles[x][y] = id;
    }

    public int getSizeX() {
        return sizeX;
    }

    public int getSizeY() {
        return sizeY;
    }

    public int[][] getTiles() {
        return tiles;
    }

    public void setTiles(int[][] tiles) {
        this.tiles = tiles;
    }
}
