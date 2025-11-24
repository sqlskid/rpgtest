package cf.sqlskid.rpgserver.entity;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.impl.ObjectPacket;

public abstract class Entity {

    public int absoluteId = Server.instance.greenWorld.getEntityList().size() + 1;

    public int entityID = 0;

    public double lastX, x = 0;
    public double lastY, y = 0;

    public abstract void interact(Client client, String action);

    public void respond(Client client, String text){
        Packet.Value mode = Packet.Value.construct("mode", 2);

        ObjectPacket packet = (ObjectPacket) client.packetManager.getPacketById(HeaderStorage.instance.OBJECT.getId());
        Packet.Value message = Packet.Value.construct("message", text);
        packet.sendPacket(packet.constructPacket(mode, message));
    }

    public abstract void tick();
}
