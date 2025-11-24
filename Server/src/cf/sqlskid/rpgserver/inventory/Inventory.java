package cf.sqlskid.rpgserver.inventory;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.item.Item;
import cf.sqlskid.rpgserver.object.DroppedItemObject;
import cf.sqlskid.rpgserver.object.Object;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketWriteException;
import me.hideri.ext.server.packet.impl.InventoryPacket;

import java.util.ArrayList;
import java.util.List;

public class Inventory
{
    private List<Item> items = new ArrayList<>();

    private Client client;

    public Inventory(Client client)
    {
        this.client = client;
    }

    public void removeItem(int id, int amount)
    {
        if(!containsItem(id))
        {
            return;
        }

        for (Item i: items)
        {
            if(i.getId() == id)
            {
                if (i.isStackable())
                {
                    i.setAmount(i.getAmount()-amount);
                }
            }

        }

        if(getItemById(id).getAmount() <= 0)
        {
            items.remove(getItemById(id));
        }

        Packet.Value mode = Packet.Value.construct("mode", 2);
        Packet.Value idValue = Packet.Value.construct("id", id);
        Packet.Value amountValue = Packet.Value.construct("amount", amount);

        InventoryPacket packet = (InventoryPacket) client.packetManager.getPacketById(HeaderStorage.instance.INVENTORY.getId());

        try
        {
            packet.sendPacket(packet.constructPacket(mode, idValue, amountValue));
        }
        catch (PacketWriteException e)
        {
            e.printStackTrace();
        }


    }


    public void addItem(int id, int amount)
    {
        if(!containsItem(id)|| !Items.getItemById(id).isStackable())
        {
            items.add(Items.getItemById(id));
        }

        for (Item i: items)
        {
            if(i.getId() == id)
            {
                if (i.isStackable())
                {
                    i.setAmount(i.getAmount() + amount);
                }
            }
        }

        Packet.Value mode = Packet.Value.construct("mode", 1);
        Packet.Value idValue = Packet.Value.construct("id", id);
        Packet.Value amountValue = Packet.Value.construct("amount", amount);

        InventoryPacket packet = (InventoryPacket) client.packetManager.getPacketById(HeaderStorage.instance.INVENTORY.getId());

        try
        {
            packet.sendPacket(packet.constructPacket(mode, idValue, amountValue));
        }
        catch (PacketWriteException e)
        {
            e.printStackTrace();
        }
    }



    public void setItem(int id, int amount)
    {
        if(!containsItem(id)|| !Items.getItemById(id).isStackable())
        {
            items.add(Items.getItemById(id));
        }

        for (Item i: items)
        {
            if(i.getId() == id)
            {
                   i.setAmount(amount);
            }
        }

        Packet.Value mode = Packet.Value.construct("mode", 3);
        Packet.Value idValue = Packet.Value.construct("id", id);
        Packet.Value amountValue = Packet.Value.construct("amount", amount);

        InventoryPacket packet = (InventoryPacket) client.packetManager.getPacketById(HeaderStorage.instance.INVENTORY.getId());

        try
        {
            packet.sendPacket(packet.constructPacket(mode, idValue, amountValue));
        }
        catch (PacketWriteException e)
        {
            e.printStackTrace();
        }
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

    public boolean containsItem(int id)
    {
        for(Item i: items)
        {
            if(i.getId() == id)
            {
                return true;
            }
        }

        return false;
    }

    public List<Item> getItems()
    {
        return items;
    }

    public void  dropItem(int id, int i) {
        Item item = getItemById(id);

        if(Server.instance.greenWorld.getObject(client.player.x, client.player.y) != null)
        {
            Object object = Server.instance.greenWorld.getObject(client.player.x, client.player.y);
            if(object instanceof DroppedItemObject){
                DroppedItemObject dob = (DroppedItemObject) object;
                dob.addItem(item);
                removeItem(id, item.getAmount());
                return;
            }
        }

        DroppedItemObject dio = new DroppedItemObject();

        removeItem(id, item.getAmount());
        dio.setPosition((int)client.player.x, (int)client.player.y);
        Server.instance.greenWorld.addObject(dio);
        dio.addItem(item);
    }
}
