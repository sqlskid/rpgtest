package cf.sqlskid.game.entity;

import cf.sqlskid.game.Game;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.PacketWriteException;
import me.hideri.ext.client.packet.impl.InteractPacket;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public abstract class EntityNPC extends Entity {

    public String name;

    private Direction direction;

    public EntityNPC() {
        this.x = 0;
        this.y = 0;
        this.availableActions = new ArrayList<>();
        this.name = "Dummy";
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public void setPos(double x, double y) {
        this.x = x;
        this.y = y;
    }

}
