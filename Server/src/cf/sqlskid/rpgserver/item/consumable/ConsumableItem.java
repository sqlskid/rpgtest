package cf.sqlskid.rpgserver.item.consumable;

import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.item.Item;

public class ConsumableItem extends Item {

    public int regeneration = 1;

    public ConsumableItem(int id) {
        super(id);
    }


    @Override
    public void interact(Client client, String action) {
        super.interact(client, action);

        switch (action)
        {
            case "Consume":
                client.player.heal(regeneration);
                client.inventory.removeItem(id, 1);
                break;
        }
    }
}
