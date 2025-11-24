package cf.sqlskid.game.item.consumable;

import cf.sqlskid.game.item.Item;

import java.awt.image.BufferedImage;

public class ConsumableItem extends Item {

    public int regenerate = 1;

    public ConsumableItem(int id, BufferedImage sprite) {
        super(id, sprite);
        defaultAction = "Consume";
        availableActions.add("Consume");
    }
}
