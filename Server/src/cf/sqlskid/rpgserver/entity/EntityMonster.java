package cf.sqlskid.rpgserver.entity;
import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.object.Object;
import cf.sqlskid.rpgserver.tile.Tiles;

import java.awt.*;
import java.util.concurrent.ThreadLocalRandom;

public class EntityMonster extends EntityLiving {

    public boolean hostile = false;
    public int maxDamage = 1;

    public float speed = 1f;

    public long attackDelay = 3600;
    public long lastAttack;

    public double moveX, moveY;

    public int getDamage(){
        return ThreadLocalRandom.current().nextInt(0, maxDamage + 1);
    }
    /*double dx = (hostilePlayer.x - this.x);
                    double dy = (hostilePlayer.y - this.y);

                    double dist = Math.hypot(dx, dy);

                    moveX = dx / dist;
                    moveY = dy / dist;

                    x += moveX * speed;
                    y += moveY * speed;*/

    public void attack(EntityLiving entity)
    {
        if(System.currentTimeMillis() - lastAttack >= attackDelay){
            int damage = getDamage();
            entity.hurt(damage);
            //System.out.println("hitting entity! hp: " + damage);
            lastAttack = System.currentTimeMillis();
        }
    }

    public void moveTo(Entity entity)
    {

        double dx = (entity.x - this.x);
        double dy = (entity.y - this.y);

        if(dx > 0){
            moveX = speed;
        }
        if(dx < 0){
            moveX = -speed;
        }
        if(dy > 0){
            moveY = speed;
        }
        if(dy < 0){
            moveY = -speed;
        }

        moveY();
        moveX();

        //x += moveX;
        //y += moveY;

        moveX = 0;
        moveY = 0;

        x = renderX / 32;
        y = renderY / 32;

        sendPackets();
    }

    protected boolean collisionWithTile(int x, int y){
        if(x < 1 || x >= Server.instance.greenWorld.getSizeX() || y < 1 || y >= Server.instance.greenWorld.getSizeY()){
            return true;
        }
        return Tiles.tiles[Server.instance.greenWorld.getTile(x, y)];
    }

    protected boolean collisionWithObject(int x, int y){
        for(Object object: Server.instance.greenWorld.getObjectList())
        {
            if(x== object.getX() && y == object.getY() && object.isSolid())
            {
               return true;
            }
        }
        return false;
    }
    public void moveY()
    {
        if(moveY < 0)
        {
            int ty = (int) Math.floor(renderY + moveY + hitbox.y) / 32;
            if(!collisionWithTile((int) Math.floor(renderX + hitbox.x) / 32, ty) &&
                    !collisionWithTile((int) Math.floor(renderX + hitbox.x + hitbox.width)/ 32, ty)
                    && !collisionWithObject((int) Math.floor(renderX + hitbox.x)/ 32, ty) &&
                    !collisionWithObject((int) Math.floor(renderX + hitbox.x + hitbox.width) / 32, ty))
            {
                renderY += moveY;
            }
            else
            {
                renderY = ty * 32 + 32 - hitbox.y;
            }
        }
        else if(moveY > 0) //this causes problems
        {
            int ty = (int) Math.floor(renderY + moveY + hitbox.y + hitbox.height) / 32;
            if (!collisionWithTile((int) Math.floor(renderX + hitbox.x) / 32, ty) &&
                    !collisionWithTile((int) Math.floor(renderX + hitbox.x + hitbox.width) / 32, ty)
                    &&!collisionWithObject((int) Math.floor(renderX + hitbox.x) / 32, ty) &&
                    !collisionWithObject((int) Math.floor(renderX + hitbox.x + hitbox.width) / 32, ty))
            {
                renderY += moveY;
            }
            else
            {
                renderY = ty * 32 - hitbox.y - hitbox.height - 1;
            }
        }
    }

    public void moveX()
    {
        if(moveX > 0) //this causes problems
        {
            int tx = (int) Math.floor(renderX + moveX + hitbox.x + hitbox.width) / 32;
            if(!collisionWithTile(tx, (int)Math.floor(renderY + hitbox.y) / 32) &&
                    !collisionWithTile(tx,(int)Math.floor(renderY + hitbox.y + hitbox.height) / 32)
                    && !collisionWithObject(tx, (int)Math.floor(renderY + hitbox.y) / 32) &&
                    !collisionWithObject(tx,(int)Math.floor(renderY + hitbox.y + hitbox.height) / 32))
            {
                renderX += moveX ;
            }
            else
            {
                renderX = tx * 32 - hitbox.x - hitbox.width - 1;
            }

        }
        else if(moveX < 0)
        {
            int tx = (int) Math.floor(renderX + moveX + hitbox.x) / 32;
            if(!collisionWithTile(tx, (int)Math.floor(renderY + hitbox.y) / 32) &&
                    !collisionWithTile(tx,(int)Math.floor(renderY + hitbox.y + hitbox.height) / 32)
                    && !collisionWithObject(tx, (int)Math.floor(renderY + hitbox.y) / 32) &&
                    !collisionWithObject(tx,(int)Math.floor(renderY + hitbox.y + hitbox.height) / 32))
            {
                renderX += moveX;
            }
            else
            {
                renderX = tx * 32 + 32 - hitbox.x;
            }
        }
    }


}
