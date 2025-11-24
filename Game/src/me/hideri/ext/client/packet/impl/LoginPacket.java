package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.network.Client;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.PacketReadException;

public class LoginPacket extends Packet
{
    public LoginPacket(Client client)
    {
        super(HeaderStorage.instance.LOGIN, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException
    {
        Header header = this.readHeader(packet);

        if(this.headerMatches(header))
        {
            Value success = this.readValue("success", this.readArguments(packet));

            if(success.getBoolean())
            {
                client.status = "Logged in!";
                client.loggedIn = true;
            }
            else
            {
                throw new PacketReadException("Failed to Login", this.getClass());
            }
        }
    }

    @Override
    public void sendPacket(String packet)
    {
        Value name = Value.construct("username", Game.instance.client.username);
        Value pass = Value.construct("password", Game.instance.client.password);
        this.defaultSendPacket(name, pass);
    }
}
