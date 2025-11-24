package cf.sqlskid.game.inventory;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.item.Item;
import cf.sqlskid.game.item.Items;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.PacketWriteException;
import me.hideri.ext.client.packet.impl.InventoryPacket;

import java.util.ArrayList;
import java.util.List;

public class Inventory {

    private List<Item> items = new ArrayList<>();

    public void addItem(int id, int amount)
    {
        if(!containsItem(id) || !Items.getItemById(id).isStackable()){
            items.add(Items.getItemById(id));
        }


        for (Item i: items){
            if(i.getId() == id) {
                if (i.isStackable()) {
                    i.setAmount(i.getAmount()+amount);
                    return;
                }
            }

        }
    }

    public void removeItem(int id, int amount){
        if(!containsItem(id)){
            return;
        }

        if(amount > 0){
            for(Item item: items){
                if(item.getId() == id){
                    item.setAmount(item.getAmount()-amount);
                }
            }

        }

        if(getItemById(id).getAmount() <= 0)
        {
            items.remove(getItemById(id));
        }

       // items.removeIf(item -> item.getId() == id && item.getAmount() < 1);
    }

    public Item getItemById(int id)
    {
        for(Item i: items)
        {
            if(i.getId() == id)
            {
                return i;
            }
        }

        return null;
    }


    public void setItem(int id, int amount)
    {
        if(!containsItem(id)|| !Items.getItemById(id).isStackable()){
            items.add(Items.getItemById(id));
        }

        for (Item i: items){
            if(i.getId() == id) {
                if (i.isStackable()) {
                    i.setAmount(amount);
                    return;
                }
            }

        }
    }

    public void dropItem(int id, int amount){
        if(containsItem(id)){
            Packet.Value mode = Packet.Value.construct("mode", 4);
            Packet.Value idValue = Packet.Value.construct("id", id);
            Packet.Value amountValue = Packet.Value.construct("amount", amount);

            InventoryPacket packet = (InventoryPacket) Game.instance.client.packetManager.getPacketById(HeaderStorage.instance.INVENTORY.getId());

            packet.sendPacket(packet.constructPacket(mode, idValue, amountValue));
        }
    }

    public boolean containsItem(int id){
        for(Item i: items){
            if(i.getId() == id){
                return true;
            }
        }
        return false;
    }

    public List<Item> getItems() {
        return items;
    }
}
