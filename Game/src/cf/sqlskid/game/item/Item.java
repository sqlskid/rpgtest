package cf.sqlskid.game.item;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.utils.Wrapper;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.PacketWriteException;
import me.hideri.ext.client.packet.impl.CosmeticPacket;
import me.hideri.ext.client.packet.impl.InteractPacket;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class Item {

    protected int id;
    protected boolean stackable = false;
    protected int amount = 0;
    protected int maxStack = 0;
    protected BufferedImage sprite;
    protected String name;
    protected String defaultAction;
    protected List<String> availableActions = new ArrayList<>();

    public Item(int id, BufferedImage sprite){
        this.id = 2000 + id;
        this.sprite = sprite;
        this.defaultAction = "Drop";
        this.availableActions.add("Drop");
    }

    public String getDefaultAction() {
        return defaultAction;
    }

    public List<String> getAvailableActions() {
        return availableActions;
    }

    public String getName() {
        return name;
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

    public BufferedImage getSprite() {
        return sprite;
    }

    public int getId() {
        return id;
    }

    public void interact(String selectedAction) {
        InteractPacket packet = (InteractPacket) Game.instance.client.packetManager.getPacketById(HeaderStorage.instance.INTERACT.getId());
        Packet.Value interactionId = Packet.Value.construct("id", InteractPacket.ITEM_INTERACTION);
        Packet.Value itemId = Packet.Value.construct("itemID", this.getId());
        Packet.Value itemAction = Packet.Value.construct("itemAction", selectedAction);
        try {
            packet.sendPacket(packet.constructPacket(interactionId,itemAction,itemId));
        } catch (PacketWriteException e) {
            e.printStackTrace();
        }
    }
}
