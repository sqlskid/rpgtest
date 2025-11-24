package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;

import java.text.DecimalFormat;

public class EntitySyncPacket extends Packet
{
    public EntitySyncPacket(Client client)
    {
        super(HeaderStorage.instance.SYNC_ENTITY, client);
    }

    @Override
    public void readPacket(String packet)
    {
    }

    @Override
    public void sendPacket(String packet)
    {
        Value aID = this.readValue("aID", this.readArguments(packet));
        Value x = this.readValue("x", this.readArguments(packet));
        Value y = this.readValue("y", this.readArguments(packet));

        DecimalFormat round = new DecimalFormat("#.##");

        Value roundX = Value.construct("x", round.format(x.getDouble()));
        Value roundY = Value.construct("y", round.format(y.getDouble()));

        this.defaultSendPacket(aID, roundX, roundY);
    }
}
