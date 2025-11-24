package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.network.Client;
import cf.sqlskid.game.utils.Wrapper;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.HeaderStorage;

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
            Value code = this.readValue("code", this.readArguments(packet));

            switch (code.getInteger()){
                case 0:
                    Wrapper.getClient().status = "Successfully registered!";
                    LoginPacket loginPacket = (LoginPacket) Wrapper.getClient().packetManager.getPacketById(HeaderStorage.instance.LOGIN.getId());

                    loginPacket.sendPacket(loginPacket.constructPacket());
                    break;
                case 1:
                    Wrapper.getClient().status = "Username already exists!";
                    break;
            }
        }

        // Needs a verification response
    }

    @Override
    public void sendPacket(String packet)
    {
        Value name = Value.construct("username", Game.instance.client.username);
        Value pass = Value.construct("password", Game.instance.client.password);
        this.defaultSendPacket(name, pass);
        //this.defaultSendPacket(this.readArguments(packet));
    }
}
