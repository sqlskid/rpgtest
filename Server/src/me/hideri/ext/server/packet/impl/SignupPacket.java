package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;

import java.io.IOException;

public class SignupPacket extends Packet
{
    public SignupPacket(Client client)
    {
        super(HeaderStorage.instance.SIGNUP, client);
    }

    @Override
    public void readPacket(String packet)
    {
        Header header = this.readHeader(packet);

        if(this.headerMatches(header))
        {
            Value username = readValue("username", this.readArguments(packet));
            Value password = readValue("password", this.readArguments(packet));

            if(Server.instance.clientDataManager.getClientDataByUsername(username.getString()) == null && Server.instance.clientDataManager.isLegal(username.getString())){
                Server.instance.clientDataManager.register(username.getString(),password.getString());
                Value code = Value.construct("code", 0);

                this.defaultSendPacket(code);
            }
            else
            {
                Value code = Value.construct("code", 1);

                this.defaultSendPacket(code);
                try {
                    client.getSocket().close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        // Needs a verification response
    }

    @Override
    public void sendPacket(String packet)
    {
        this.defaultSendPacket(this.readArguments(packet));
    }
}
