package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketWriteException;

public class PositionPacket extends Packet
{
    public PositionPacket(Client client)
    {
        super(HeaderStorage.instance.POSITION, client);
    }

    @Override
    public void readPacket(String packet) throws PacketWriteException
    {
        Value x = this.readValue("x", this.readArguments(packet));
        Value y = this.readValue("y", this.readArguments(packet));

        double oldX = client.player.x;
        double oldY = client.player.y;

        double deltaX = Math.abs(x.getDouble() - oldX);
        double deltaY = Math.abs(y.getDouble() - oldY);

        double maxSpeed = 0.03125;
        double maxDiagonalSpeed = 0.022097086533904076;

        if((deltaX > 0 && deltaY > 0 && (deltaX > maxDiagonalSpeed || deltaY > maxDiagonalSpeed)) || (deltaX > maxSpeed || deltaY > maxSpeed)){
            Value sx = Value.construct("x", oldX);
            Value sy = Value.construct("y", oldY);
            this.defaultSendPacket(sx, sy);
            System.out.println(client.getName() + " has moved too quickly! (x=" + deltaX + " y=" + deltaY + ")");
            return;
        }

        client.player.x = x.getDouble();
        client.player.y = y.getDouble();

        for(Client client: Server.instance.clientList)
        {
            if(client != this.client)
            {
                Value aID = Value.construct("aID", this.client.player.absoluteId);
                Value clientX = Value.construct("x", this.client.player.x);
                Value clientY = Value.construct("y", this.client.player.y);
                client.packetManager.getPacketById(HeaderStorage.instance.SYNC_ENTITY.getId()).sendPacket(this.constructPacket(aID, clientX, clientY));
            }
        }
    }

    @Override
    public void sendPacket(String packet)
    {
        this.defaultSendPacket(this.readArguments(packet));
    }
}
