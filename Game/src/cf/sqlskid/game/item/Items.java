package cf.sqlskid.game.item;

import cf.sqlskid.game.item.consumable.RawFishItem;
import cf.sqlskid.game.item.cosmetic.ConstructionHat;
import cf.sqlskid.game.item.cosmetic.SheriffHatItem;
import cf.sqlskid.game.item.cosmetic.TopHatItem;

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
                return new IronOreItem();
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

}
