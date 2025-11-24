package cf.sqlskid.rpgserver.item;

import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.impl.ObjectPacket;

import java.awt.image.BufferedImage;

public class Item {


    protected int id;
    protected boolean stackable = false;
    protected int amount = 0;
    protected int maxStack = 8;

    public Item(int id){
        this.id = 2000 + id;
    }

    public int getAmount(){
        return amount;
    }

    public void setAmount(int amount){
        this.amount = amount;
    }

    public boolean isStackable() {
        return stackable;
    }

    public int getMaxStack() {
        return maxStack;
    }

    public Item getItem()
    {
        return this;
    }
    public int getId() {
        return id;
    }

    public void respond(Client client, String text){
        Packet.Value mode = Packet.Value.construct("mode", 2);

        ObjectPacket packet = (ObjectPacket) client.packetManager.getPacketById(HeaderStorage.instance.OBJECT.getId());
        Packet.Value message = Packet.Value.construct("message", text);
        packet.sendPacket(packet.constructPacket(mode, message));
    }

    public void interact(Client client, String action) {
        if(action.equals("Drop")){
            if(client.inventory.containsItem(getId())){
                client.inventory.dropItem(getId(),1);
            }
        }
    }
}
