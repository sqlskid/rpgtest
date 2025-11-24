package cf.sqlskid.game.entity;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.object.Object;
import cf.sqlskid.game.utils.Wrapper;

import java.awt.*;

public abstract class EntityLiving extends Entity
{


    public int health, maxHealth;
    public boolean isDead;

    private Direction direction;

    protected Rectangle bounds;

    public EntityLiving()
    {
        x = 0;
        y = 0;
        this.direction = Direction.UP;

        this.bounds = new Rectangle(0, 0, Game.instance.tileSize * Game.instance.scale, Game.instance.tileSize* Game.instance.scale);
    }

    public Rectangle getBounds() {
        return bounds;
    }

    protected boolean collisionWithTile(int x, int y){
        if(x < 1 || x >= Wrapper.getWorld().sizeX || y < 1 || y >= Wrapper.getWorld().sizeY){
            return true;
        }
        return Wrapper.getWorld().getTile(x, y).isSolid();
    }

    protected boolean collisionWithObject(int x, int y){
        Object object = Wrapper.getWorld().getObject(x, y);
        if(object == null){
            return false;
        }
        return object.solid;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction){
        this.direction = direction;
    }

    public void setPos(double x, double y){
        this.x = x;
        this.y = y;
    }

}
