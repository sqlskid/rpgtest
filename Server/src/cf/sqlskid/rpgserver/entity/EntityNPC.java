package cf.sqlskid.rpgserver.entity;

import cf.sqlskid.rpgserver.client.Client;

public abstract class EntityNPC extends Entity{


    public String name;

    public EntityNPC()
    {
        this.name = "Dummy";
    }

    public void setPos(double x, double y){
        this.x = x;
        this.y = y;
    }

}
