package cf.sqlskid.rpgserver.object;

import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.inventory.Items;

import java.util.concurrent.ThreadLocalRandom;

public class FishingSpotObject extends Object{

    public FishingSpotObject() {
        super(3);
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void interact(Client client, String action) {
        if(!client.temporaryTimeVars.containsKey("fishLastTime") || (System.currentTimeMillis() - client.temporaryTimeVars.get("fishLastTime")) > 4000) {

            if (action.equals("Fish")) {
                if (client.inventory.containsItem(Items.FishingRod)) {
                    if (ThreadLocalRandom.current().nextInt(1, 50) < 20) {
                        client.inventory.addItem(Items.RawFish, 1);
                        respond(client, "You manage to catch some fish.");
                    } else {
                        respond(client, "You failed to catch fish.");

                    }
                    client.temporaryTimeVars.put("fishLastTime", System.currentTimeMillis());
                } else {
                    respond(client, "You need to have a Fishing rod!");
                }
            }
        }
    }
}
