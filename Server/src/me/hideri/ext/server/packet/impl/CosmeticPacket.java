package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.entity.impl.EntityPlayer;
import cf.sqlskid.rpgserver.item.cosmetic.CosmeticItem;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketReadException;
import me.hideri.ext.server.packet.PacketWriteException;

public class CosmeticPacket extends Packet {

    public CosmeticPacket(Client client) {
        super(HeaderStorage.instance.COSMETIC, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException, PacketWriteException {
            Value action = this.readValue("action", this.readArguments(packet));
            Value itemID = this.readValue("item", this.readArguments(packet));
            Value playerName = Value.construct("playerName", client.getName());

            boolean equipped = false;

            if (action.getString().equals("equip"))
                equipped = true;

            if (client.inventory.containsItem(itemID.getInteger())) {
                CosmeticItem cosmeticItem = (CosmeticItem) client.inventory.getItemById(itemID.getInteger());
                if (cosmeticItem != null) {
                    cosmeticItem.equipped = equipped;
                }
            }
            for (Client client : Server.instance.clientList) {
                if (client != this.client) {
                    client.packetManager.getPacketById(HeaderStorage.instance.COSMETIC.getId()).sendPacket(this.constructPacket(playerName, action, itemID));
                }
            }
    }

    @Override
    public void sendPacket(String packet) throws PacketWriteException {
        this.defaultSendPacket(this.readArguments(packet));
    }
}
