package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketReadException;

import java.io.IOException;

public class KeepAlivePacket extends Packet
{
    public KeepAlivePacket(Client client)
    {
        super(HeaderStorage.instance.KEEPALIVE, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException
    {
        Value ping = this.readValue("ping", this.readArguments(packet));
        client.ping = System.currentTimeMillis() - ping.getLong();

        if(client.ping < 0)
        {
            try
            {
                client.getSocket().close();

                if(client.getSocket().isClosed())
                {
                    throw new PacketReadException("Invalid Ping", this.getClass());
                }
                else
                {
                    throw new IOException("Unable to Close Socket");
                }
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void sendPacket(String packet)
    {
        Value ping = Value.construct("ping", client.ping);
        this.defaultSendPacket(ping);
    }
}
