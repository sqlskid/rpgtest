package cf.sqlskid.rpgserver.entity.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.entity.EntityNPC;
import cf.sqlskid.rpgserver.inventory.Items;
import cf.sqlskid.rpgserver.item.Item;
import cf.sqlskid.rpgserver.shop.Shop;
import cf.sqlskid.rpgserver.shop.ShopItem;
import cf.sqlskid.rpgserver.shop.TempShop;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.impl.GuiPacket;

import java.lang.invoke.SerializedLambda;

public class EntityTrader extends EntityNPC {

    public Shop shop;

    public EntityTrader(){
        this.entityID = 3;
        this.name = "Duke";
        this.shop = Server.instance.shopManager.shops[0];
    }

    @Override
    public void interact(Client client, String action) {
        switch (action){
            case "Trade":
            {
                if(client.player.getDistanceTo(this) <= 2) {
                    GuiPacket guiPacket = (GuiPacket) client.packetManager.getPacketById(HeaderStorage.instance.GUI.getId());
                    Packet.Value gui = Packet.Value.construct("gui", "SHOP");
                    Packet.Value shopID = Packet.Value.construct("shopID", shop.id);
                    StringBuilder items = new StringBuilder();

                    for(ShopItem item: shop.shopItemList)
                    {
                        items.append(item.itemID).append(":").append(item.buyPrice).append(":").append(item.sellPrice).append(",");
                    }

                    Packet.Value itemsP = Packet.Value.construct("items", items.toString());

                    guiPacket.defaultSendPacket(gui, itemsP, shopID);

                   /* if (client.inventory.containsItem(Items.IronOre)) {
                        int a = client.inventory.getItemById(Items.IronOre).getAmount();
                        if (a >= 1) {
                            client.inventory.removeItem(Items.IronOre, a);
                            client.inventory.addItem(Items.Coins, a * 50);
                            respond(client,"You sold the Iron ore for " + (a * 50) + " coins!");
                        }
                    } else {
                        respond(client,"You don't have any Iron ore!");
                    }*/
                }
            }
            break;
        }
    }


    @Override
    public void tick() {
    }
}
