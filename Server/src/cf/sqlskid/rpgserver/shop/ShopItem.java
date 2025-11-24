package cf.sqlskid.rpgserver.shop;

import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.inventory.Items;
import cf.sqlskid.rpgserver.item.Item;

public class ShopItem {
    public int itemID;
    public int buyPrice;
    public int sellPrice;
    public boolean canBeBought = true;
    public boolean canBeSold = true;

    public void interact(String action, Client client) {
        switch (action) {
            case "Buy":

                if (client.inventory.containsItem(Items.Coins)) {
                    int a = client.inventory.getItemById(Items.Coins).getAmount();
                    if (a >= buyPrice) {
                        client.inventory.removeItem(Items.Coins, buyPrice);
                        client.inventory.addItem(itemID, 1);
                        //respond(client, "You sold the item for " + (a * sellPrice) + " coins!");
                    }
                }
                break;
            case "Sell":
                if (client.inventory.containsItem(itemID)) {
                    int a = client.inventory.getItemById(itemID).getAmount();
                    if ((Items.getItemById(itemID).isStackable() && a >= 1) || (!Items.getItemById(itemID).isStackable() && a == 0 )) {
                        client.inventory.removeItem(itemID, 1);
                        client.inventory.addItem(Items.Coins, sellPrice);
                        //respond(client, "You sold the item for " + (a * sellPrice) + " coins!");
                    }
                }
                break;
        }
    }

}
