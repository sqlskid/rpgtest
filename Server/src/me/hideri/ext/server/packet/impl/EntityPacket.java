package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketReadException;
import me.hideri.ext.server.packet.PacketWriteException;

public class EntityPacket extends Packet
{
    public EntityPacket(Client client)
    {
        super(HeaderStorage.instance.ENTITY, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException
    {
    }

    @Override
    public void sendPacket(String packet) throws PacketWriteException
    {
        Value mode = this.readValue("mode", this.readArguments(packet));
        Value aID = this.readValue("aID", this.readArguments(packet));
        Value id = this.readValue("id", this.readArguments(packet));
        Value name = this.readValue("name", this.readArguments(packet));


        switch (mode.getInteger())
        {
            case 1:
            {
                Value x = this.readValue("x", this.readArguments(packet));
                Value y = this.readValue("y", this.readArguments(packet));
                Value response = Value.construct("mode", 1);
                this.defaultSendPacket(response, name, id, aID, x, y);
                break;
            }
            case 2:
            {
                Value response = Value.construct("mode", 2);
                this.defaultSendPacket(response, name, id, aID);
                break;
            }
            default:
            {
                throw new PacketWriteException(this.getClass());
            }
        }
    }
}
