package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.network.Client;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;

public class WorldPacket extends Packet
{
    public WorldPacket(Client client)
    {
        super(HeaderStorage.instance.WORLD, client);
    }

    @Override
    public void readPacket(String packet)
    {
        Value worldInfo = this.readValue("world_info", this.readArguments(packet));
        Value size = this.readValue("size", this.readArguments(packet));

        int[][] chunks = new int[size.getInteger()][size.getInteger()];

        for(String tile : worldInfo.getString().split("\\|"))
        {
            String[] coordinates = tile.split(",");

            int x = Integer.parseInt(coordinates[0]);
            int y = Integer.parseInt(coordinates[1]);

            int value = Integer.parseInt(coordinates[2]);

            chunks[x][y] = value;
        }

        Game.instance.worldManager.setWorld(chunks, size.getInteger());
    }

    @Override
    public void sendPacket(String packet)
    {
    }
}
