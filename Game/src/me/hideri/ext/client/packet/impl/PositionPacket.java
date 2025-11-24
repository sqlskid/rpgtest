package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.network.Client;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;

public class PositionPacket extends Packet
{
    public PositionPacket(Client client)
    {
        super(HeaderStorage.instance.POSITION, client);
    }

    @Override
    public void readPacket(String packet)
    {
        Header header = this.readHeader(packet);

        if(this.headerMatches(header))
        {
            Value x = this.readValue("x", this.readArguments(packet));
            Value y = this.readValue("y", this.readArguments(packet));
            Game.instance.thePlayer.setPosition(x.getDouble(), y.getDouble());
        }
    }

    @Override
    public void sendPacket(String packet)
    {
        Value x = Value.construct("x", Game.instance.thePlayer.x);
        Value y = Value.construct("y", Game.instance.thePlayer.y);
        this.defaultSendPacket(x, y);
    }
}
