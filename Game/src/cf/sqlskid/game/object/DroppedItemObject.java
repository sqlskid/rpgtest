package cf.sqlskid.game.object;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.gfx.Assets;
import cf.sqlskid.game.item.Item;
import cf.sqlskid.game.utils.Wrapper;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DroppedItemObject extends Object{

    public List<Item> droppedItems = new ArrayList<>();

    public DroppedItemObject() {
        super(20, "");
    }

    public void addItem(Item item)
    {
        for(Item i: droppedItems)
        {
            if(i.getId() == item.getId())
            {
                if(i.isStackable() && item.isStackable()){
                    i.setAmount(i.getAmount()+item.getAmount());
                    return;
                }
            }
        }

        droppedItems.add(item);
        availableActions.add("Pick " + item.getName());
        defaultAction = "Pick " + item.getName();
    }

    public void removeItem(Item item)
    {
        Item shit = null;

        for (Item i: droppedItems){
            if(i.getId() == item.getId() && i.getAmount() == item.getAmount()){
                shit = i;
            }
        }

        droppedItems.remove(shit);
        availableActions.remove("Pick " + item.getName());
    }

    @Override
    public void tick() {
       // if(droppedItems.isEmpty())
       //     Wrapper.getWorld().objectList.remove(this);
        super.tick();
    }

    @Override
    public void render(Graphics2D graphics) {
        if(!droppedItems.isEmpty())
            graphics.drawImage(droppedItems.get(droppedItems.size() - 1).getSprite(), (int) (getX() * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()),(int) (getY() * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getYOffset()), (Game.instance.tileSize * Game.instance.scale), (Game.instance.tileSize * Game.instance.scale),null);
    }
}
