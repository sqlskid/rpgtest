package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.object.Object;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketReadException;

public class ObjectPacket extends Packet
{
    public ObjectPacket(Client client)
    {
        super(HeaderStorage.instance.OBJECT, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException
    {
        Value mode = this.readValue("mode", this.readArguments(packet));

        switch (mode.getInteger())
        {
            case 2:
            {
                Value x = this.readValue("x", this.readArguments(packet));
                Value y = this.readValue("y", this.readArguments(packet));
                Value action = this.readValue("action", this.readArguments(packet));

                for(Object object: Server.instance.greenWorld.getObjectList())
                {
                    if(x.getInteger() == object.getX() && y.getInteger() == object.getY())
                    {
                        object.interact(client, action.getString());
                    }
                }

                break;
            }
            default:
            {
                throw new PacketReadException(this.getClass());
            }
        }
    }

    @Override
    public void sendPacket(String packet)
    {
        this.defaultSendPacket(this.readArguments(packet));
    }
}
