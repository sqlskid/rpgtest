package cf.sqlskid.game.entity;

import cf.sqlskid.game.Game;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.PacketWriteException;
import me.hideri.ext.client.packet.impl.InteractPacket;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public abstract class Entity {

    protected String defaultAction = "";

    protected List<String> availableActions = new ArrayList<>();

    public int absoluteID = 0;

    public int entityID;

    public double renderX, x;
    public double renderY, y;

    public void interact(String selectedAction) {
        InteractPacket packet = (InteractPacket) Game.instance.client.packetManager.getPacketById(HeaderStorage.instance.INTERACT.getId());
        Packet.Value interactionId = Packet.Value.construct("id", InteractPacket.ENTITY_INTERACTION);
        Packet.Value entityID = Packet.Value.construct("entityID", absoluteID);
        Packet.Value entityAction = Packet.Value.construct("entityAction", selectedAction);
        try {
            packet.sendPacket(packet.constructPacket(interactionId, entityID, entityAction));
        } catch (PacketWriteException e) {
            e.printStackTrace();
        }
    }

    public abstract void render(Graphics2D graphics);

    public abstract void tick();

    public String getDefaultAction() {
        return defaultAction;
    }

    public List<String> getAvailableActions() {
        return availableActions;
    }
}
