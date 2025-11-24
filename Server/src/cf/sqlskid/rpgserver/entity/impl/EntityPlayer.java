package cf.sqlskid.rpgserver.entity.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.entity.EntityLiving;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketWriteException;
import me.hideri.ext.server.packet.impl.EntityPacket;
import me.hideri.ext.server.packet.impl.PositionPacket;

import javax.swing.text.Position;
import java.util.Objects;

public class EntityPlayer extends EntityLiving {

    public boolean isVanished;
    private String name;

    public EntityPlayer(String name) {
        this.entityID = 2;
        this.name = name;
        this.health = 20;
        this.maxHealth = 20;
    }

    public String getName(){
        return name;
    }

    @Override
    public void interact(Client client, String action) {

    }

    @Override
    public void setPos(double x, double y) {
        super.setPos(x, y);
        Packet.Value pX = Packet.Value.construct("x", x);
        Packet.Value pY = Packet.Value.construct("y", y);
        PositionPacket positionPacket = (PositionPacket) Server.instance.getClientByName(name).packetManager.getPacketById(HeaderStorage.instance.POSITION.getId());
        if(positionPacket != null){
            try {
                Server.instance.getClientByName(name).packetManager.getPacketById(HeaderStorage.instance.POSITION.getId()).sendPacket(positionPacket.constructPacket(pX,pY));
            } catch (PacketWriteException e) {
                e.printStackTrace();
            }
        }

    }

    @Override
    public void tick() {
        super.tick();
    }

    public void vanish() {
        isVanished = !isVanished;

        if(isVanished)
        {
            for(Client client : Server.instance.clientList)
            {
                if(!Objects.equals(client.getName(), getName())) {
                    Packet.Value mode = Packet.Value.construct("mode", 2);
                    Packet.Value id = Packet.Value.construct("id", entityID);
                    Packet.Value name = Packet.Value.construct("name", getName());
                    Packet.Value absoluteID = Packet.Value.construct("aID", absoluteId);

                    EntityPacket packet = (EntityPacket) client.packetManager.getPacketById(HeaderStorage.instance.ENTITY.getId());

                    try {
                        packet.sendPacket(packet.constructPacket(mode, name, absoluteID, id));
                    } catch (PacketWriteException ex) {
                        ex.printStackTrace();
                    }
                }
            }
        }
        else
        {
            for(Client client : Server.instance.clientList) {
                if (!Objects.equals(client.getName(), getName())) {
                    Packet.Value mode = Packet.Value.construct("mode", 1);
                    Packet.Value name = Packet.Value.construct("name", getName());
                    Packet.Value id = Packet.Value.construct("id", entityID);
                    Packet.Value aID = Packet.Value.construct("aID", absoluteId);
                    Packet.Value x = Packet.Value.construct("x", this.x);
                    Packet.Value y = Packet.Value.construct("y", this.y);

                    EntityPacket entityPacket = (EntityPacket) client.packetManager.getPacketById(HeaderStorage.instance.ENTITY.getId());

                    try {
                        entityPacket.sendPacket(entityPacket.constructPacket(mode, name,id, aID, x, y));
                    } catch (PacketWriteException ex) {
                        ex.printStackTrace();
                    }
                }
            }
        }

    }
}
