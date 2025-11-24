package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketReadException;
import me.hideri.ext.server.packet.PacketWriteException;

public class EntityAbilitiesPacket extends Packet {

    public EntityAbilitiesPacket(Client client) {
        super(HeaderStorage.instance.ENTITY_ABILITIES, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException, PacketWriteException {

    }

    @Override
    public void sendPacket(String packet) throws PacketWriteException {
        Value aID = this.readValue("aID", this.readArguments(packet));
        Value health = this.readValue("health", this.readArguments(packet));

        this.defaultSendPacket(aID, health);
    }
}
