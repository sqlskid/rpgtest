package cf.sqlskid.rpgserver.entity.impl;

import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.entity.EntityMonster;

import java.awt.*;

public class EntityRat extends EntityMonster {

    public EntityPlayer hostilePlayer;
    public EntityRat(){
        this.maxHealth = 5;
        this.health = 5;
        this.entityID = 4;
        this.attackDelay = 3600;
        this.maxDamage = 1;
        this.hitbox = new Rectangle(12 , 17, 8, 12);
        this.speed = 0.3f;
    }

    @Override
    public void tick()
    {
        if(hostilePlayer != null)
        {
            if(getDistanceTo(hostilePlayer) > 1){
                moveTo(hostilePlayer);
            }
            else
            {
                attack(hostilePlayer);
            }
        }
    }

    @Override
    public void interact(Client client, String action) {
        super.interact(client, action);

        if(action.equals("Attack")){
            if(!client.temporaryTimeVars.containsKey("lastTimeAttack") || (System.currentTimeMillis() - client.temporaryTimeVars.get("lastTimeAttack") >= 2500)){
                hostilePlayer = client.player;
                hurt(1);

                client.temporaryTimeVars.put("lastTimeAttack", System.currentTimeMillis());
            }
        }
    }
}
