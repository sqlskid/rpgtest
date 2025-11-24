package cf.sqlskid.game.world;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.entity.Entity;
import cf.sqlskid.game.entity.EntityLiving;
import cf.sqlskid.game.entity.EntityMonster;
import cf.sqlskid.game.entity.impl.EntityPlayer;
import cf.sqlskid.game.entity.impl.EntityPlayerSP;
import cf.sqlskid.game.gfx.Camera;
import cf.sqlskid.game.object.DroppedItemObject;
import cf.sqlskid.game.object.Object;
import cf.sqlskid.game.tile.Tile;
import cf.sqlskid.game.tile.Tiles;


import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class World {

    public int[][] tiles;

    public int sizeX, sizeY;

    private Camera camera = Game.instance.camera;

    public List<Entity> entityList = new ArrayList<>();
    public List<Object> objectList = new ArrayList<>();

    public String musicName = "";

    public World(int sizeX, int sizeY){
        this.sizeX = sizeX;
        this.sizeY = sizeY;

        tiles = new int[sizeX][sizeY];

        entityList.add((Game.instance.thePlayer = new EntityPlayerSP()));
        for(int x = 0; x < sizeX; x++)
        {
            for(int y = 0; y < sizeY; y++)
            {
                setTile(x,y, Tiles.grassTile);
            }
        }

    }

    public void tick()
    {

        if(!entityList.isEmpty()) {
            for (Entity entity : entityList) {
                entity.tick();
            }
        }

        for(Object object: objectList){
            object.tick();
        }

        objectList.removeIf(object -> object instanceof DroppedItemObject && (((DroppedItemObject) object).droppedItems.isEmpty() || object.getAvailableActions().isEmpty()) && object.ticksExisted > 180);
        entityList.removeIf(entity -> entity instanceof EntityMonster && ((EntityMonster) entity).isDead);
    }

    public void render(Graphics2D graphics2D)
    {
        int xStart = (int) Math.max(0, camera.getXOffset() / (Game.instance.tileSize * Game.instance.scale));
        int xEnd = (int) Math.min(sizeX, (camera.getXOffset() + (Game.instance.width * Game.instance.scale)) / (Game.instance.tileSize * Game.instance.scale) + 1);
        int yStart = (int) Math.max(0, camera.getYOffset() / (Game.instance.tileSize * Game.instance.scale));
        int yEnd = (int) Math.min(sizeX, (camera.getYOffset() + (Game.instance.height * Game.instance.scale)) / (Game.instance.tileSize * Game.instance.scale) + 1);

        for(int x = xStart; x < xEnd; x++) {
            for (int y = yStart; y < yEnd; y++) {
                if(getTile(x,y) != null)
                {
                    graphics2D.drawImage(getTile(x,y).getSprite(),( x * (Game.instance.tileSize * Game.instance.scale) - (int)camera.getXOffset()), (y * (Game.instance.tileSize * Game.instance.scale) - (int) camera.getYOffset()), (Game.instance.tileSize * Game.instance.scale), (Game.instance.tileSize * Game.instance.scale),null);
                }
            }
        }
        for(Object object: objectList)
        {
            object.render(graphics2D);
        }
        if(!entityList.isEmpty()) {
            for (Iterator<Entity> iterator = entityList.iterator(); iterator.hasNext(); ) {
                Entity value = iterator.next();
                if (!(value instanceof EntityPlayerSP))
                    value.render(graphics2D);
            }
            for (Iterator<Entity> iterator = entityList.iterator(); iterator.hasNext(); ) {
                Entity value = iterator.next();
                if ((value instanceof EntityPlayerSP))
                    value.render(graphics2D);
            }
            /*for (Entity entity : entityList) {
                if (!(entity instanceof EntityPlayerSP))
                    entity.render(graphics2D);
            }
            //PLEASE MAKE THIS MORE EFFICIENT
            for (Entity entity : entityList) {
                if ((entity instanceof EntityPlayerSP))
                    entity.render(graphics2D);
            }*/
        }

    }

    public void setMusicName(String musicName){
        this.musicName = musicName;
    }

    public Tile getTile(int x, int y) {
        if (x < 0 || y < 0 || x >= sizeX || y >= sizeY) return null;
        return Game.instance.tileManager.getTileById(tiles[x][y]);
    }

    public void setTile(int x, int y, int id) {
        if (x < 0 || y < 0 || x >= sizeX || y >= sizeY) return;
        tiles[x][y] = id;
    }

    public EntityPlayer getPlayerByName(String name){
        for(Entity entity: entityList){
            if(entity instanceof EntityPlayer){
                EntityPlayer e = (EntityPlayer) entity;
                if(e.name.equals(name)){
                    return e;
                }
            }
        }
        return null;
    }

    public Object getObject(int x, int y) {
        for(Object object: objectList){
            if(object.getX() == x && object.getY() == y){
                return object;
            }
        }
        return null;
    }

    public Object getObjectByAbsoluteID(int aID) {
        for(Object object: objectList){
            if(object.absoluteID == aID){
                return object;
            }
        }
        return null;
    }

    public EntityLiving getEntityByAbsoluteID(int aID) {
        for (Entity entity: entityList){
            if (entity instanceof EntityLiving && entity.absoluteID == aID) {
                return (EntityLiving) entity;
            }
        }
        return null;

    }
}
