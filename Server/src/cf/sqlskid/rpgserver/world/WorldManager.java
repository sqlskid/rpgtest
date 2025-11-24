package cf.sqlskid.rpgserver.world;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.object.Object;

import java.io.*;
import java.util.Scanner;
import java.util.StringJoiner;

public class WorldManager {

    public World loadWorld(File file) throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader(file));
        World world = null;
        if(scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] args = line.split("\\|");
            world = new World(args[0], Integer.parseInt(args[1]), Integer.parseInt(args[2]));
            int[][] tiles = new int[world.getSizeX()][world.getSizeY()];
            String[] a = args[3].split(",");
            for(String b : a){
                String[] split = b.split(":");
                int x = Integer.parseInt(split[0]);
                int y = Integer.parseInt(split[1]);
                int id = Integer.parseInt(split[2]);
                tiles[x][y] = id;
            }
            world.setTiles(tiles);
        }
        scanner.close();
        return world;
    }

    public void saveWorld(World world,File file) throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(file));

        int[][] tiles = world.tiles;
        String name = world.worldName;
        int sizeX = world.getSizeX();
        int sizeY = world.getSizeY();
        StringJoiner rawWorldTileInfo = new StringJoiner(",");
        for (int x=0; x<sizeX; x++){
            for (int y=0; y<sizeY; y++){
                rawWorldTileInfo.add(x + ":" + y + ":" + tiles[x][y]);
            }
        }

        String textToWrite = name + "|" + sizeX + "|" + sizeY + "|" + rawWorldTileInfo;
        pw.write(textToWrite);
        pw.close();
    }
}
