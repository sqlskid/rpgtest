package cf.sqlskid.rpgserver.object;

import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.inventory.Items;
import cf.sqlskid.rpgserver.item.Item;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.impl.ObjectPacket;

import java.util.concurrent.ThreadLocalRandom;

public class OreObject extends Object {

    public OreObject() {
        super(1);
        solid = true;
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void interact(Client client, String action)
    {
        if(!client.temporaryTimeVars.containsKey("mineLastTime") || (System.currentTimeMillis() - client.temporaryTimeVars.get("mineLastTime")) > 4000){
        if(client.player.getDistanceTo(this) <= 2)
        {
            if (client.inventory.containsItem(Items.IronPickaxe))
            {
                if (ThreadLocalRandom.current().nextInt(1, 50) <= 15)
                {
                    respond(client, "You successfully hit the ore!");
                    client.inventory.addItem(Items.IronOre, 1);
                }
                else
                {
                    respond(client, "You missed the ore!");
                }
                client.temporaryTimeVars.put("mineLastTime", System.currentTimeMillis());
            }
            else
            {
                respond(client, "You need an Iron pickaxe to mine this ore.");
            }
        }
        }

    }
}
