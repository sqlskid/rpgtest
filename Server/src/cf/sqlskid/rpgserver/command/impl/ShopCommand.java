package cf.sqlskid.rpgserver.command.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.command.Command;
import cf.sqlskid.rpgserver.shop.Shop;
import cf.sqlskid.rpgserver.shop.ShopItem;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.impl.GuiPacket;

public class ShopCommand extends Command {

    public ShopCommand() {
        super("Shop", true);
    }

    @Override
    public void execute(Client client, String[] args) {
        if(args.length > 1){
            int shopID = Integer.parseInt(args[1]);
            Shop shop = Server.instance.shopManager.shops[shopID];
            if(shop == null)
            {
                respond(client, "Shop with id " + shopID + " does not exist!");
                return;
            }
            GuiPacket guiPacket = (GuiPacket) client.packetManager.getPacketById(HeaderStorage.instance.GUI.getId());
            Packet.Value gui = Packet.Value.construct("gui", "SHOP");
            Packet.Value shID = Packet.Value.construct("shopID", shop.id);
            StringBuilder items = new StringBuilder();

            for(ShopItem item: shop.shopItemList)
            {
                items.append(item.itemID).append(":").append(item.buyPrice).append(":").append(item.sellPrice).append(",");
            }

            Packet.Value itemsP = Packet.Value.construct("items", items.toString());

            guiPacket.defaultSendPacket(gui, itemsP, shID);
            return;

        }
    }
}
