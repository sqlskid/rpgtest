package cf.sqlskid.game.item.cosmetic;

import cf.sqlskid.game.entity.Direction;
import cf.sqlskid.game.entity.EntityLiving;
import cf.sqlskid.game.item.Item;

import java.awt.*;
import java.awt.image.BufferedImage;

public abstract class CosmeticItem extends Item {

    protected boolean equipped = false;

    public CosmeticItem(int id, BufferedImage sprite) {
        super(id, sprite);
        defaultAction = "Equip";
        availableActions.add("Equip");
    }

    @Override
    public void interact(String selectedAction) {
        if(selectedAction.equals("Equip")){
            equip();
            availableActions.remove("Equip");
            defaultAction = "Unequip";
            availableActions.add("Unequip");
        }
        if(selectedAction.equals("Unequip")){
            unequip();
            availableActions.remove("Unequip");
            defaultAction = "Equip";
            availableActions.add("Equip");
        }
        super.interact(selectedAction);
    }

    public void equipToggle(){
        equipped = !equipped;
    }

    public boolean isEquipped() {
        return equipped;
    }

    public void equip(){
        equipped = true;
    }

    public void unequip(){
        equipped = false;
    }

    public abstract void render(Graphics2D graphics2D, Direction direction, EntityLiving entityLiving);
}
