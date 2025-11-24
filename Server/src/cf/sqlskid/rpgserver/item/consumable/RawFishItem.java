package cf.sqlskid.rpgserver.item.consumable;

public class RawFishItem extends ConsumableItem{
    public RawFishItem() {
        super(7);
        this.regeneration = 1;
        this.stackable = true;
    }
}
