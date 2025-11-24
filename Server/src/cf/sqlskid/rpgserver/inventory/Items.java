package cf.sqlskid.rpgserver.inventory;

import cf.sqlskid.rpgserver.item.*;
import cf.sqlskid.rpgserver.item.consumable.RawFishItem;
import cf.sqlskid.rpgserver.item.cosmetic.ConstructionHat;
import cf.sqlskid.rpgserver.item.cosmetic.SheriffHatItem;
import cf.sqlskid.rpgserver.item.cosmetic.TopHatItem;

import java.util.Arrays;

public class Items {
    public static final int IronPickaxe = 2001;
    public static final int IronOre = 2002;
    public static final int Coins = 2003;
    public static final int SheriffHat = 2004;
    public static final int TopHat = 2005;
    public static final int FishingRod = 2006;
    public static final int RawFish = 2007;
    public static final int ConstructionHat = 2008;

    public static Item getItemById(int id) {
            switch (id)
            {
                case IronPickaxe:
                    return new IronPickaxeItem();
                case IronOre:
                    return  new IronOreItem();
                case Coins:
                    return new CoinsItem();
                case SheriffHat:
                    return new SheriffHatItem();
                case TopHat:
                    return new TopHatItem();
                case FishingRod:
                    return new FishingRodItem();
                case RawFish:
                    return new RawFishItem();
                case ConstructionHat:
                    return new ConstructionHat();
            }
        return null;
    }

    public static final String[] itemName = new String[5000];

    static {
        Arrays.fill(itemName, "Unexpected");

        itemName[2001] = "Iron pickaxe";
        itemName[2002] = "Iron ore";
        itemName[2003] = "Coins";
        itemName[2004] = "Sheriff hat";
        itemName[2005] = "Top hat";
        itemName[2006] = "Fishing rod";
        itemName[2007] = "Raw fish";
        itemName[2008] = "Construction hat";
    }

}
