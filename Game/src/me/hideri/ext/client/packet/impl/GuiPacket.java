package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.gfx.screen.impl.GameScreen;
import cf.sqlskid.game.gui.GuiType;
import cf.sqlskid.game.gui.ShopGui;
import cf.sqlskid.game.network.Client;
import cf.sqlskid.game.shop.ShopItem;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.PacketReadException;
import me.hideri.ext.client.packet.PacketWriteException;

public class GuiPacket extends Packet {

    public GuiPacket(Client client) {
        super(HeaderStorage.instance.GUI, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException {

        Header header = this.readHeader(packet);

        if(this.headerMatches(header))
        {
            Value guiType =  this.readValue("gui", this.readArguments(packet));
            if(guiType != null) {
                switch (GuiType.valueOf(guiType.getString())) {
                    case SHOP:
                        ShopGui shopGui = new ShopGui();

                        Value items = this.readValue("items", this.readArguments(packet));
                        Value shopID = this.readValue("shopID", this.readArguments(packet));
                        if(items == null || shopID == null)
                            return;

                        String itemsString = items.getString();

                        String[] item = itemsString.split(",");

                        for(String s: item)
                        {
                            String[] itemArg = s.split(":");
                            if (itemArg.length > 2) {
                                ShopItem shopItem = new ShopItem();
                                shopItem.itemID = Integer.parseInt(itemArg[0]);
                                shopItem.buyPrice = Integer.parseInt(itemArg[1]);
                                shopItem.sellPrice = Integer.parseInt(itemArg[2]);
                                shopGui.itemsForSale.add(shopItem);
                            }
                        }

                        if(Game.instance.currentScreen instanceof GameScreen)
                            ((GameScreen) Game.instance.currentScreen).openedGui = shopGui;

                        break;
                }
            }
        }

    }

    @Override
    public void sendPacket(String packet) throws PacketWriteException {

    }
}
