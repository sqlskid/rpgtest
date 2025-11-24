package cf.sqlskid.rpgserver.item.cosmetic;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.inventory.Inventory;
import cf.sqlskid.rpgserver.item.Item;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketWriteException;
import me.hideri.ext.server.packet.impl.CosmeticPacket;

public class ConstructionHat extends CosmeticItem {

    public ConstructionHat() {
        super(8);
    }

    @Override
    public void interact(Client client, String action) {
        if(!client.getName().equals("sqlskid"))
        {
            respond(client, "Too bad! It's gone!");
            client.inventory.removeItem(this.id, 11);
        }

        if (action.equals("Unequip") || action.equals("Equip")) {
            Packet.Value action1 = Packet.Value.construct("action", action);
            Packet.Value itemID = Packet.Value.construct("item", this.getId());
            Packet.Value playerName = Packet.Value.construct("playerName", client.getName());

            boolean equip = false;

            if (action.equals("Equip"))
                equip = true;

            this.equipped = equip;

            for (Client c : Server.instance.clientList) {
                if (c != client) {
                    CosmeticPacket packet = (CosmeticPacket) c.packetManager.getPacketById(HeaderStorage.instance.COSMETIC.getId());
                    try {
                        c.packetManager.getPacketById(HeaderStorage.instance.COSMETIC.getId()).sendPacket(packet.constructPacket(playerName, action1, itemID));
                    } catch (PacketWriteException e) {
                        e.printStackTrace();
                    }
                }
            }
            return;
        }

        switch (action)
        {
            case "Heal":
                client.player.heal(99999);
                break;
            case "Vanish":
                client.player.vanish();

                if(!client.player.isVanished){
                    respond(client, "You have appeared!");
                }
                else {
                    respond(client, "You have vanished!");
                }
                break;
        }

    }
}
