package cf.sqlskid.game.gfx.screen.component.impl;

import cf.sqlskid.game.entity.Entity;
import cf.sqlskid.game.gfx.Fonts;
import cf.sqlskid.game.gfx.screen.Screen;
import cf.sqlskid.game.gfx.screen.component.Component;
import cf.sqlskid.game.item.Item;
import cf.sqlskid.game.object.Object;
import cf.sqlskid.game.shop.ShopItem;
import cf.sqlskid.game.utils.Wrapper;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class ActionUI extends Component {

    public boolean show = false;

    private Object object = null;
    private Item item = null;
    private Entity entity = null;

    private ShopItem shopItem = null;

    private List<String> actions = null;
    private String selectedAction = null;

    public ActionUI(Screen screen, int id, int x, int y, int width, int height) {
        super(screen, id, x, y, width, height);
    }

    public void open(Object object, int x, int y)
    {
        this.x = x;
        this.y = y - 50;
        this.object = object;
        this.actions = object.getAvailableActions();

        show = true;
    }

    public void open(ShopItem shopItem, int x, int y)
    {
        this.x = x;
        this.y = y - 50;
        this.shopItem = shopItem;
        this.actions = Arrays.asList("Buy", "Sell");

        show = true;
    }


    public void open(Item item, int x, int y){
        this.x = x;
        this.y = y - 50;
        this.item = item;
        this.actions = item.getAvailableActions();

        show = true;
    }

    public void open(Entity entity, int x, int y){
        this.x = x;
        this.y = y - 50;
        this.entity = entity;
        this.actions = entity.getAvailableActions();

        show = true;
    }

    public void close(){
        this.object = null;
        this.item = null;
        this.entity = null;
        this.shopItem = null;
        show = false;
    }

    @Override
    public void render(Graphics2D graphics) {
        int counter = 1;
        if(show && (object != null || item != null || entity != null || shopItem != null) ) {
            if(actions != null){
                for(String action: actions){
                    int rectX = x;
                    int rectY = y + (counter * 39);
                    int rectWidth = 150;
                    int rectHeight = 35;

                    graphics.setFont(Fonts.pixelSmall);
                    if(mouseInRect(rectX,rectY,rectWidth ,rectHeight)){
                        graphics.setColor(new Color(100,100,100));
                    }else {
                        graphics.setColor(new Color(50, 50, 50));
                    }
                    graphics.fillRect(rectX, rectY, rectWidth, rectHeight);

                    graphics.setColor(Color.WHITE);
                    graphics.drawString(action, rectX +5, rectY + 25);
                    counter++;
                }
                counter = 1;
                for(String action: actions){
                    int rectX = x;
                    int rectY = y + (counter * 40);
                    int rectWidth = 150;
                    int rectHeight = 35;

                    if(mouseInRect(rectX,rectY,rectWidth ,rectHeight)){
                        selectedAction = action;
                        return;
                    }else {
                        selectedAction = null;
                    }
                    counter++;
                }
            }
        }
    }

    @Override
    public void clicked() {
        if(object != null) {
            if (selectedAction != null)
                object.interact(selectedAction);
        }
        if(item != null){
            if(selectedAction != null)
                item.interact(selectedAction);
        }
        if(entity != null){
            if(selectedAction != null)
                entity.interact(selectedAction);
        }
        if(shopItem != null){
            if(selectedAction != null)
                shopItem.interact(selectedAction);
        }

        close();
    }

    @Override
    public void keyTyped(KeyEvent event) {

    }

    private boolean mouseInRect(int x, int y, int width, int height){
        return Wrapper.getInputHandler().mouseX >= x && Wrapper.getInputHandler().mouseX <= x + width
                && Wrapper.getInputHandler().mouseY >= y && Wrapper.getInputHandler().mouseY <= y + height;
    }

}
