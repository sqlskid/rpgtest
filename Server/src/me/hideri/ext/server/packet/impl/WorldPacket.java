package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketWriteException;

import java.util.StringJoiner;

public class WorldPacket extends Packet
{
    public WorldPacket(Client client)
    {
        super(HeaderStorage.instance.WORLD, client);
    }

    @Override
    public void readPacket(String packet)
    {
    }

    @Override
    public void sendPacket(String packet) throws PacketWriteException
    {
        StringJoiner rawWorldInfo = new StringJoiner("|");

        for (int x = 0; x < 64; x++)
        {
            for (int y = 0; y < 64; y++)
            {
                rawWorldInfo.add(x + "," + y + "," + Server.instance.greenWorld.getTile(x,y));
            }
        }

        Value worldInfo = Value.construct("world_info", rawWorldInfo.toString());
        Value size = Value.construct("size", 64);

        this.defaultSendPacket(worldInfo, size);

        Value x = Value.construct("x", client.player.x);
        Value y = Value.construct("y", client.player.y);
        Value aID = Value.construct("aID", client.player.absoluteId);
        SpawnPacket spawnPacket = (SpawnPacket) client.packetManager.getPacketById(HeaderStorage.instance.SPAWN.getId());
        spawnPacket.sendPacket(spawnPacket.constructPacket(x, y, aID));
    }
}
