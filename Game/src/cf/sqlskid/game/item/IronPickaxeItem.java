package cf.sqlskid.game.item;

import cf.sqlskid.game.gfx.Assets;

public class IronPickaxeItem extends Item{

    public IronPickaxeItem() {
        super(1, Assets.ironPickaxe);
        this.name = "Iron pickaxe";
        stackable = false;
    }

}
