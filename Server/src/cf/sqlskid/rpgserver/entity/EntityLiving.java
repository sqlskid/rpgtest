package cf.sqlskid.rpgserver.entity;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.object.Object;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.impl.EntitySyncPacket;

import java.awt.*;
import java.sql.Wrapper;

public class EntityLiving extends Entity{

    public int health, maxHealth;

    private int lastReportedHealth = health;
    public boolean isDead;

    public double renderX, renderY;
    public Rectangle hitbox;
    public double getDistanceTo(Entity entity){
        double distanceX = Math.abs(entity.x - x);
        double distanceY = Math.abs(entity.y - y);
        return distanceX + distanceY;
    }
    public double getDistanceTo(Object Object){
        double distanceX = Math.abs(Object.getX() - x);
        double distanceY = Math.abs(Object.getY() - y);
        return distanceX + distanceY;
    }

    public void hurt(int damage)
    {
        health -= damage;
    }


    @Override
    public void interact(Client client, String action) {

    }

    public void sendPackets()
    {
        for(Client client: Server.instance.clientList) {
            if (client != null && client.player != null) {
                Packet.Value aID = Packet.Value.construct("aID", absoluteId);
                Packet.Value clientX = Packet.Value.construct("x", x);
                Packet.Value clientY = Packet.Value.construct("y", y);
                EntitySyncPacket entitySyncPacket = (EntitySyncPacket) client.packetManager.getPacketById(HeaderStorage.instance.SYNC_ENTITY.getId());
                entitySyncPacket.sendPacket(entitySyncPacket.constructPacket(aID, clientX, clientY));
            }
        }
    }
    public void tick(){
        if(lastReportedHealth != health){
            Packet.Value aID = Packet.Value.construct("aID", absoluteId);
            Packet.Value hp = Packet.Value.construct("health", health);

            for(Client client: Server.instance.clientList){
                if(client.packetManager != null){
                    client.packetManager.getPacketById(HeaderStorage.instance.ENTITY_ABILITIES.getId()).defaultSendPacket(aID, hp);
                }
            }
            lastReportedHealth = health;
        }
        if(health < 1)
        {
            isDead = true;
        }
    }


    public void setPos(double x, double y){
        this.x = x;
        this.y = y;
        renderX = x * 32;
        renderY = y * 32;
    }

    public void heal(int amount){
        if(health + amount > maxHealth)
        {
            health += maxHealth - health;
            return;
        }
        health += amount;
    }

}
