package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.entity.Entity;
import cf.sqlskid.game.entity.EntityLiving;
import cf.sqlskid.game.entity.impl.EntityPlayer;
import cf.sqlskid.game.network.Client;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;

public class EntitySyncPacket extends Packet
{
    public EntitySyncPacket(Client client)
    {
        super(HeaderStorage.instance.SYNC_ENTITY, client);
    }

    @Override
    public void readPacket(String packet)
    {
        Header header = this.readHeader(packet);

        if(this.headerMatches(header))
        {
            Value aID = this.readValue("aID", this.readArguments(packet));
            Value x = this.readValue("x", this.readArguments(packet));
            Value y = this.readValue("y", this.readArguments(packet));

            for(Entity entity : Game.instance.theWorld.entityList)
            {
                if(entity instanceof EntityLiving)
                {
                    EntityLiving entityLiving = (EntityLiving) entity;

                    if(entityLiving.absoluteID == aID.getInteger()){
                        entityLiving.x = x.getDouble();
                        entityLiving.y = y.getDouble();
                    }
                }
            }
        }
    }

    @Override
    public void sendPacket(String packet)
    {
    }
}
