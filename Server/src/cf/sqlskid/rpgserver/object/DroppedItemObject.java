package cf.sqlskid.rpgserver.object;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.inventory.Items;
import cf.sqlskid.rpgserver.item.Item;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.impl.ObjectPacket;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DroppedItemObject extends Object {

    public List<Item> droppedItems = new ArrayList<>();

    public DroppedItemObject() {
        super(20);
    }

    public void addItem(Item item)
    {
        Packet.Value mode = Packet.Value.construct("mode", 1);
        Packet.Value id = Packet.Value.construct("id", getId());
        Packet.Value aID = Packet.Value.construct("aID", absoluteId);
        Packet.Value x = Packet.Value.construct("x", getX());
        Packet.Value y = Packet.Value.construct("y", getY());
        Packet.Value item1 = Packet.Value.construct("item", "ADD:" + item.getId() + ":" + item.getAmount());

        for(Client client: Server.instance.clientList){
            ObjectPacket objectPacket = (ObjectPacket) client.packetManager.getPacketById(HeaderStorage.instance.OBJECT.getId());
            objectPacket.sendPacket(objectPacket.constructPacket(mode, id, x, y, item1, aID));
        }

        for(Item i: droppedItems)
        {
            if(i.getId() == item.getId())
            {
                if(i.isStackable() && item.isStackable()){
                    i.setAmount(i.getAmount()+item.getAmount());
                    return;
                }
            }
        }

        droppedItems.add(item);
    }

    public void removeItem(Item item)
    {
        Item shit = null;
        
        for (Item i: droppedItems){
            if(i.getId() == item.getId() && i.getAmount() == item.getAmount()){
                shit = i;
            }
        }
        droppedItems.remove(shit);
        Packet.Value mode = Packet.Value.construct("mode", 1);
        Packet.Value id = Packet.Value.construct("id", getId());
        Packet.Value aID = Packet.Value.construct("aID", absoluteId);
        Packet.Value x = Packet.Value.construct("x", getX());
        Packet.Value y = Packet.Value.construct("y", getY());
        Packet.Value item1 = Packet.Value.construct("item", "REMOVE:" + item.getId() + ":" + item.getAmount());

        for(Client client: Server.instance.clientList){
            ObjectPacket objectPacket = (ObjectPacket) client.packetManager.getPacketById(HeaderStorage.instance.OBJECT.getId());
            objectPacket.sendPacket(objectPacket.constructPacket(mode, id, x, y, item1, aID));
        }


    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void interact(Client client, String action) {
        String[] args = action.split(" ");

        if(args.length < 2)
            return;

        StringBuilder itemName = new StringBuilder();

        for(int i=1;i< args.length;i++){
            itemName.append(args[i]).append(" ");
        }

        itemName.deleteCharAt(itemName.length()-1);
        if(args[0].equals("Pick")) {
            for (Iterator<Item> iterator = droppedItems.iterator(); iterator.hasNext(); ) {
                Item i = iterator.next();
                if (Items.itemName[i.getId()].equalsIgnoreCase(itemName.toString())) {
                    client.inventory.addItem(i.getId(), i.getAmount());
                    iterator.remove();
                    removeItem(i);
                }
            }
        }

    }
}
