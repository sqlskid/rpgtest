package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketReadException;
import me.hideri.ext.server.packet.PacketWriteException;

public class GuiPacket extends Packet {
    public GuiPacket(Client client) {
        super(HeaderStorage.instance.GUI, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException, PacketWriteException {

    }

    @Override
    public void sendPacket(String packet) throws PacketWriteException {
        this.defaultSendPacket(this.readArguments(packet));
    }
}
