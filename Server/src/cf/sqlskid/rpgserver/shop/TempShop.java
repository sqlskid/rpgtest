package cf.sqlskid.rpgserver.shop;

import cf.sqlskid.rpgserver.inventory.Items;

public class TempShop extends Shop {

    public TempShop()
    {
        this.id = 0;
        ShopItem ironOre = new ShopItem();
        ironOre.itemID = Items.IronOre;
        ironOre.buyPrice = 50;
        ironOre.sellPrice = 20;

        ShopItem fishingRod = new ShopItem() ;
        fishingRod.itemID = Items.FishingRod;
        fishingRod.buyPrice = 200;
        fishingRod.sellPrice = 50;

        shopItemList.add(ironOre);
        shopItemList.add(fishingRod);
    }

}
