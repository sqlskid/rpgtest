package cf.sqlskid.rpgserver.world;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.entity.Entity;
import cf.sqlskid.rpgserver.entity.EntityLiving;
import cf.sqlskid.rpgserver.entity.impl.EntityPlayer;
import cf.sqlskid.rpgserver.object.DroppedItemObject;
import cf.sqlskid.rpgserver.object.FlowersObject;
import cf.sqlskid.rpgserver.object.Object;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.impl.ObjectPacket;

import java.util.ArrayList;
import java.util.List;

public class World {

    protected int[][] tiles;
    protected int sizeX;
    protected int sizeY;

    protected List<Object> objectList = new ArrayList<>();
    protected List<Entity> entityList = new ArrayList<>();

    public String worldName = "";
    public String musicName = "";

    public World(String worldName,int sizeX, int sizeY){
        this.worldName = worldName;
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.tiles = new int[sizeX][sizeY];
    }

    public void setMusicName(String musicName){
        this.musicName = musicName;
    }

    public void setEntityList(List<Entity> entityList) {
        this.entityList = entityList;
    }

    public void setObjectList(List<Object> objectList) {
        this.objectList = objectList;
    }

    public List<Entity> getEntityList() {
        return entityList;
    }

    public List<Object> getObjectList() {
        return objectList;
    }

    public void addObject(Object object){
        objectList.add(object);

        Packet.Value mode = Packet.Value.construct("mode", 1);
        Packet.Value id = Packet.Value.construct("id", object.getId());
        Packet.Value x = Packet.Value.construct("x", object.getX());
        Packet.Value y = Packet.Value.construct("y", object.getY());
        Packet.Value aID = Packet.Value.construct("aID", object.absoluteId);

        for(Client client: Server.instance.clientList){
            ObjectPacket objectPacket = (ObjectPacket) client.packetManager.getPacketById(HeaderStorage.instance.OBJECT.getId());
            objectPacket.sendPacket(objectPacket.constructPacket(mode, id, x, y, aID));
        }


    }

    public void removeObject(Object object){
        objectList.remove(object);
    }

    public void tick(){
        for(Object object: objectList){
            object.tick();
        }


        for(Entity entity: entityList){
            entity.tick();
            if(entity instanceof EntityLiving){
                if(((EntityLiving) entity).health <= 0){
                    ((EntityLiving) entity).isDead = true;
                    if(((EntityLiving) entity).lastX != ((EntityLiving) entity).x || ((EntityLiving) entity).lastY != ((EntityLiving) entity).y){
                        ((EntityLiving) entity).setPos(((EntityLiving) entity).lastX, ((EntityLiving) entity).lastY);
                    }
                }
            }
        }

        entityList.removeIf(entity -> !(entity instanceof EntityPlayer) && (entity instanceof EntityLiving) && ((EntityLiving) entity).isDead);
        objectList.removeIf(object -> object instanceof DroppedItemObject && ((DroppedItemObject) object).droppedItems.isEmpty() && object.ticksExisted > 180);
    }

    public Entity getEntityIdByAbsoluteId(int id){
        for(Entity entity: entityList){
            if(entity.absoluteId == id){
                return entity;
            }
        }
        return null;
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

    public Object getObject(double x, double y) {
            for(Object object: Server.instance.greenWorld.getObjectList())
            {
                if(object.getX() == (int) x && object.getY() == (int) y)
                {
                    return object;
                }
            }
            return null;
    }

    public Object getObjectSolid(double x, double y) {
        for(Object object: Server.instance.greenWorld.getObjectList())
        {
            if(x == object.getX() && y == (int) object.getY() && object.isSolid())
            {
                return object;
            }
        }
        return null;
    }

}
