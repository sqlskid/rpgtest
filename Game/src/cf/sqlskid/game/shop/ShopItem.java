package cf.sqlskid.game.shop;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.gfx.screen.impl.GameScreen;
import cf.sqlskid.game.gui.ShopGui;
import cf.sqlskid.game.item.Item;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.impl.InteractPacket;

public class ShopItem {

    public int itemID;
    public int buyPrice;
    public int sellPrice;
    public boolean canBeBought = true;
    public boolean canBeSold = true;

    public void interact(String selectedAction) {
        switch (selectedAction) {
            case "Buy":
                if (Game.instance.currentScreen instanceof GameScreen) {
                    if (((GameScreen) Game.instance.currentScreen).openedGui instanceof ShopGui) {
                        InteractPacket buyPacket = (InteractPacket) Game.instance.client.packetManager.getPacketById(HeaderStorage.instance.INTERACT.getId());
                        if (buyPacket != null) {
                            Packet.Value id = Packet.Value.construct("id", InteractPacket.GUI_INTERACTION);
                            Packet.Value guiType = Packet.Value.construct("gui", "SHOP");
                            Packet.Value itemID = Packet.Value.construct("itemID", ((ShopGui) ((GameScreen) Game.instance.currentScreen).openedGui).itemsForSale.indexOf(this));
                            Packet.Value action = Packet.Value.construct("action", "Buy");
                            Packet.Value shopID = Packet.Value.construct("shopID", ((ShopGui) ((GameScreen) Game.instance.currentScreen).openedGui).id);
                            buyPacket.defaultSendPacket(id, guiType, itemID, action, shopID);
                        }

                    }
                }
                break;

            case "Sell":
                if (Game.instance.currentScreen instanceof GameScreen) {
                    if (((GameScreen) Game.instance.currentScreen).openedGui instanceof ShopGui) {
                        InteractPacket sellPacket = (InteractPacket) Game.instance.client.packetManager.getPacketById(HeaderStorage.instance.INTERACT.getId());
                        if (sellPacket != null) {

                            Packet.Value id = Packet.Value.construct("id", InteractPacket.GUI_INTERACTION);
                            Packet.Value guiType = Packet.Value.construct("gui", "SHOP");
                            Packet.Value itemID = Packet.Value.construct("itemID", ((ShopGui) ((GameScreen) Game.instance.currentScreen).openedGui).itemsForSale.indexOf(this));
                            Packet.Value action = Packet.Value.construct("action", "Sell");
                            Packet.Value shopID = Packet.Value.construct("shopID", ((ShopGui) ((GameScreen) Game.instance.currentScreen).openedGui).id);
                            sellPacket.defaultSendPacket(id, guiType, itemID, action, shopID);
                        }

                    }
                }
                break;
        }
    }
}
