package cf.sqlskid.game.object;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.utils.Wrapper;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public abstract class Object {

    private int id;
    public int absoluteID;
    private String name;
    protected String defaultAction = "";
    protected List<String> availableActions = new ArrayList<>();
    public boolean solid;

    public int ticksExisted = 0;

    private int x, y;

    public Object(int id, String name){
        this.name = name;
        this.id = 1000 + id;
        // System.out.println("new object has appeared");
    }

    public void setPosition(int x, int y){
        this.x = x;
        this.y = y;
    }

    public List<String> getAvailableActions() {
        return availableActions;
    }

    public String getDefaultAction() {
        return defaultAction;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, Game.instance.tileSize * Game.instance.scale, Game.instance.tileSize * Game.instance.scale);
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getId(){
        return id;
    }

    public void tick()
    {
        ticksExisted++;
    }
    public abstract void render(Graphics2D graphics);

    public void interact(String selectedAction) {
        Wrapper.getPlayer().interactDirect(getX(), getY(),selectedAction);
    }
}
