package cf.sqlskid.game.gfx.screen.component;

import cf.sqlskid.game.gfx.screen.Screen;
import cf.sqlskid.game.gui.Gui;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public abstract class Component {

    protected Screen screen;
    protected Gui gui;
    protected int id;
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected boolean isHoveredOver;

    public Component(Screen screen,int id, int x, int y, int width, int height){
        this.screen = screen;
        this.id = id;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public Component(Gui gui, int id, int x, int y, int width, int height){
        this.gui = gui;
        this.id = id;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public boolean isHoveredOver() {
        return isHoveredOver;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public int getY() {
        return y;
    }

    public int getX() {
        return x;
    }

    public abstract void render(Graphics2D graphics);
    public abstract void clicked();

    public abstract void keyTyped(KeyEvent event);

    public void mouseMoved(MouseEvent event){
        isHoveredOver = event.getX() >= x && event.getX() <= x + width
                && event.getY() >= y && event.getY() <= y + height;
    }
}


