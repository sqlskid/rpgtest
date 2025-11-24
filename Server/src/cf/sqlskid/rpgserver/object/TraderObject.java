package cf.sqlskid.rpgserver.object;

import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.impl.ObjectPacket;

public class TraderObject extends Object{

    public TraderObject() {
        super(2);
        this.solid = false;
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void interact(Client client, String action) {
        switch (action){
            case "Trade":
            {
                if(client.player.getDistanceTo(this) <= 2) {
                    if (client.inventory.containsItem(2002)) {
                        int a = client.inventory.getItemById(2002).getAmount();
                        if (a >= 1) {
                            client.inventory.removeItem(2002, a);
                            client.inventory.addItem(2003, a * 50);
                            respond(client,"You sold the Iron ore for " + (a * 50) + " coins!");
                        }
                    } else {
                        respond(client,"You don't have any Iron ore!");
                    }
                }
            }
            break;
        }

    }
}
