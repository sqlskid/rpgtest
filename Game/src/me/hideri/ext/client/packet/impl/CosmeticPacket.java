package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.entity.impl.EntityPlayer;
import cf.sqlskid.game.item.Items;
import cf.sqlskid.game.item.cosmetic.CosmeticItem;
import cf.sqlskid.game.network.Client;
import cf.sqlskid.game.utils.Wrapper;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.PacketReadException;
import me.hideri.ext.client.packet.PacketWriteException;

public class CosmeticPacket extends Packet {

    public CosmeticPacket( Client client) {
        super(HeaderStorage.instance.COSMETIC, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException {
        Header header = this.readHeader(packet);

        if(this.headerMatches(header))
        {
            Value playerName = this.readValue("playerName", this.readArguments(packet));
            Value action = this.readValue("action", this.readArguments(packet));
            Value itemID = this.readValue("item", this.readArguments(packet));
            EntityPlayer entityPlayer = Wrapper.getWorld().getPlayerByName(playerName.getString());

            switch (action.getString()){
                case "Equip":
                    if(entityPlayer != null){
                        entityPlayer.equippedCosmeticItems.add((CosmeticItem) Items.getItemById(itemID.getInteger()));
                    }
                    break;
                case "Unequip":
                    if(entityPlayer != null){
                        entityPlayer.equippedCosmeticItems.removeIf(item -> item.getId() == itemID.getInteger());
                    }
                    break;
            }


        }
    }

    @Override
    public void sendPacket(String packet) throws PacketWriteException {
        this.defaultSendPacket(this.readArguments(packet));
    }
}
