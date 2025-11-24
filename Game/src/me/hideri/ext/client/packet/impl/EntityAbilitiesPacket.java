package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.entity.EntityLiving;
import cf.sqlskid.game.network.Client;
import cf.sqlskid.game.utils.Wrapper;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.PacketReadException;
import me.hideri.ext.client.packet.PacketWriteException;

public class EntityAbilitiesPacket extends Packet
{
    public EntityAbilitiesPacket(Client client) {
        super(HeaderStorage.instance.ENTITY_ABILITIES, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException {
        Value aID = readValue("aID", this.readArguments(packet));
        Value health = readValue("health", this.readArguments(packet));

        if(Wrapper.getWorld() != null)
        {
            EntityLiving entityLiving = Wrapper.getWorld().getEntityByAbsoluteID(aID.getInteger());

            if(entityLiving != null){
                entityLiving.health = health.getInteger();
            }
        }

    }

    @Override
    public void sendPacket(String packet) throws PacketWriteException {

    }
}
