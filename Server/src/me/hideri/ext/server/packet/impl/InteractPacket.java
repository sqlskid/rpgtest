package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.entity.Entity;
import cf.sqlskid.rpgserver.item.Item;
import cf.sqlskid.rpgserver.shop.Shop;
import cf.sqlskid.rpgserver.shop.ShopItem;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketReadException;
import me.hideri.ext.server.packet.PacketWriteException;

public class InteractPacket extends Packet {

    public static final int ITEM_INTERACTION = 100;
    public static final int ENTITY_INTERACTION = 200;
    public static final int GUI_INTERACTION = 300;

    public InteractPacket(Client client) {
        super(HeaderStorage.instance.INTERACT, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException, PacketWriteException {
        Value interactionID = this.readValue("id",this.readArguments(packet));
        switch (interactionID.getInteger()){
            case ITEM_INTERACTION:
                Value itemID = this.readValue("itemID",this.readArguments(packet));
                Value itemAction = this.readValue("itemAction",this.readArguments(packet));
                Item item = client.inventory.getItemById(itemID.getInteger());
                if(item != null){
                    item.interact(client, itemAction.getString());
                }
                break;
            case ENTITY_INTERACTION:
                Value entityID = this.readValue("entityID",this.readArguments(packet));
                Value entityAction = this.readValue("entityAction",this.readArguments(packet));
                Entity entity = Server.instance.greenWorld.getEntityIdByAbsoluteId(entityID.getInteger());
                if(entity != null){
                    entity.interact(client, entityAction.getString());
                }
                break;
            case GUI_INTERACTION:
                Value gui = this.readValue("gui", this.readArguments(packet));

                if(gui == null)
                    return;

                switch (gui.getString())
                {
                    case "SHOP":
                        Value id = this.readValue("itemID", this.readArguments(packet));
                        Value action = this.readValue("action", this.readArguments(packet));
                        Value shopID = this.readValue("shopID", this.readArguments(packet));
                        if(id == null || action == null || shopID == null)
                            return;

                        Shop shop = Server.instance.shopManager.shops[shopID.getInteger()];

                        if(shop == null)
                            return;

                        ShopItem shopItem = shop.shopItemList.get(id.getInteger());

                        if(shopItem == null)
                            return;

                        shopItem.interact(action.getString(), client);

                        break;
                }

                break;
        }

    }

    @Override
    public void sendPacket(String packet) throws PacketWriteException {

    }
}
