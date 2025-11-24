package cf.sqlskid.game.gfx.screen;


import cf.sqlskid.game.gfx.screen.component.Component;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public abstract class Screen {

    public List<Component> componentList = new ArrayList<>();

    public void render(Graphics2D graphics){
        for(Component component: componentList){
            component.render(graphics);
        }
    }

    public void actionPerformed(int actionID){}

    public abstract void tick();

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

}
