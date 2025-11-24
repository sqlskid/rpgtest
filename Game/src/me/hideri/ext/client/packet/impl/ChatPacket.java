package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.network.Client;
import cf.sqlskid.game.utils.Wrapper;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;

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
            Value username = this.readValue("username", this.readArguments(packet));
            Value message = this.readValue("message", this.readArguments(packet));

            if(username.getString().equals("Server"))
            {
                Wrapper.getChat().createConsole(message.getString(), 6000L);
            }
            else
            {
                Wrapper.getChat().createUser(username.getString(), message.getString(), 6000L);
            }
        }
    }

    @Override
    public void sendPacket(String packet)
    {
        this.defaultSendPacket(this.readArguments(packet));
    }
}
