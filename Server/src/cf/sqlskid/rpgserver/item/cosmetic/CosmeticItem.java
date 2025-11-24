package cf.sqlskid.rpgserver.item.cosmetic;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.item.Item;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketWriteException;
import me.hideri.ext.server.packet.impl.CosmeticPacket;

public class CosmeticItem extends Item {
    public boolean equipped = false;

    public CosmeticItem(int id) {
        super(id);
    }

    @Override
    public void interact(Client client, String action) {
        super.interact(client, action);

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
        }
    }
}
