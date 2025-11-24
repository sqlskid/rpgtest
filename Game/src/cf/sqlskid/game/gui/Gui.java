package cf.sqlskid.game.gui;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.gfx.Fonts;
import cf.sqlskid.game.gfx.screen.component.Component;
import cf.sqlskid.game.utils.Globals;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class Gui {

    protected int x = 15, y = 80;
    protected int width = 765, height = 470;

    public List<Component> componentList = new ArrayList<>();


    public void render(Graphics2D graphics)
    {
        if(!Globals.isGuiOpen)
            return;

        width = Game.instance.width - 35;
        height = Game.instance.height - 130;

        graphics.setColor(new Color(20, 20, 20, 100));
        graphics.fillRect(x, y, width, height);

        for(Component component: componentList){
            component.render(graphics);
        }

        renderCloseButton(graphics);
    }


    protected void renderCloseButton(Graphics2D graphics){
        graphics.setColor(Color.YELLOW);
        graphics.drawRect((x + width) - 100, y, 100, 25);

        graphics.setColor(Color.WHITE);
        graphics.drawString("Close",(x + width) - 50 - (graphics.getFontMetrics().stringWidth("Close") /2),y + 20);

    }

    public void tick()
    {

    }

    public boolean closeClickAction(int mouseX, int mouseY)
    {

        if(mouseX >= (x + width) - 100 && mouseX <= (x + width)){
            if(mouseY >= y && mouseY <= y + 25){
                return true;
            }
        }
        return false;
    }

    public void keyTyped(KeyEvent event){
        for(Component component: componentList){
            component.keyTyped(event);
        }
    }

    public void mouseClicked(MouseEvent event){
        for(Component component: componentList){
            component.clicked();
        }
    }

    public void mouseMoved(MouseEvent event) {
        for (Component component : componentList) {
            component.mouseMoved(event);
        }
    }
    public void actionPerformed(int actionID){}
}

