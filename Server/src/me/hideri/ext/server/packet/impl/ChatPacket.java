package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketWriteException;

public class ChatPacket extends Packet
{
    public ChatPacket(Client client)
    {
        super(HeaderStorage.instance.CHAT, client);
    }

    @Override
    public void readPacket(String packet)
    {
        Header header = this.readHeader(packet);

        if(this.headerMatches(header))
        {
            Value username = Value.construct("username", client.getName());
            Value message = this.readValue("message", this.readArguments(packet));

            if(message == null || message.getString().replaceAll(" ", "").length() < 1)
                return;

            if(message.getString().startsWith("/"))
            {
                Server.instance.commandManager.execute(client, message.getString());
                return;
            }

            for (Client client : Server.instance.clientList)
            {
                if (client != this.client)
                {
                    try
                    {
                        client.packetManager.getPacketById(HeaderStorage.instance.CHAT.getId()).sendPacket(this.constructPacket(username, message));
                    }
                    catch (PacketWriteException e)
                    {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    @Override
    public void sendPacket(String packet)
    {
        this.defaultSendPacket(this.readArguments(packet));
    }
}
