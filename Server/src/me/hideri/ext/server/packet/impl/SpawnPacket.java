package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;

public class SpawnPacket extends Packet
{
    public SpawnPacket(Client client)
    {
        super(HeaderStorage.instance.SPAWN, client);
    }

    @Override
    public void readPacket(String packet)
    {
    }

    @Override
    public void sendPacket(String packet)
    {
        this.defaultSendPacket(this.readArguments(packet));
    }
}
