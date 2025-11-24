package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.network.Client;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.PacketReadException;
import me.hideri.ext.client.packet.PacketWriteException;

public class InteractPacket extends Packet {

    public static final int ITEM_INTERACTION = 100;
    public static final int ENTITY_INTERACTION = 200;
    public static final int GUI_INTERACTION = 300;

    public InteractPacket(Client client) {
        super(HeaderStorage.instance.INTERACT, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException {

    }

    @Override
    public void sendPacket(String packet) throws PacketWriteException {
        this.defaultSendPacket(this.readArguments(packet));
    }
}
