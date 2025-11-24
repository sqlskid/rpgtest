package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.network.Client;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.HeaderStorage;

public class KeepAlivePacket extends Packet
{
    public KeepAlivePacket(Client client)
    {
        super(HeaderStorage.instance.KEEPALIVE, client);
    }

    @Override
    public void readPacket(String packet)
    {
        Header header = this.readHeader(packet);

        if(this.headerMatches(header))
        {
            Value ping = this.readValue("ping", this.readArguments(packet));
            Game.instance.thePlayer.ping = ping.getInteger();
        }
    }

    @Override
    public void sendPacket(String packet)
    {
        Value ping = Value.construct("ping", System.currentTimeMillis());
        this.defaultSendPacket(ping);
    }
}
