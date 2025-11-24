package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.network.Client;
import cf.sqlskid.game.utils.Wrapper;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;

public class SpawnPacket extends Packet
{
    public SpawnPacket(Client client)
    {
        super(HeaderStorage.instance.SPAWN, client);
    }

    @Override
    public void readPacket(String packet)
    {
        Header header = this.readHeader(packet);

        if(this.headerMatches(header))
        {
            if(Game.instance.thePlayer != null && Game.instance.theWorld != null)
            {
                Value x = this.readValue("x", this.readArguments(packet));
                Value y = this.readValue("y", this.readArguments(packet));
                Value aID = this.readValue("aID", this.readArguments(packet));

                Wrapper.getPlayer().isDead = false;
                Wrapper.getPlayer().absoluteID = aID.getInteger();
                Wrapper.getPlayer().setPosition(x.getDouble(), y.getDouble());
            }
        }
    }

    @Override
    public void sendPacket(String packet)
    {
    }
}
