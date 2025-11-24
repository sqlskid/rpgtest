package cf.sqlskid.rpgserver.object;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.entity.impl.EntityPlayer;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.impl.ObjectPacket;

public abstract class Object {
    private int id;

    public int absoluteId = Server.instance.greenWorld.getObjectList().size() + 1;

    private int x, y;
    protected boolean solid;
    protected String[] availableActions;

    public int ticksExisted = 0;

    public Object(int id){
        this.id = 1000 + id;

    }

    public void setPosition(int x, int y){
        this.x = x;
        this.y = y;
    }

    public String[] getAvailableActions() {
        return availableActions;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getId(){
        return id;
    }

    public boolean isSolid() {
        return solid;
    }

    public void tick()
    {
        ticksExisted++;
    }

    public abstract void interact(Client client, String action);
    public void respond(Client client, String text){
        Packet.Value mode = Packet.Value.construct("mode", 2);

        ObjectPacket packet = (ObjectPacket) client.packetManager.getPacketById(HeaderStorage.instance.OBJECT.getId());
        Packet.Value message = Packet.Value.construct("message", text);
        packet.sendPacket(packet.constructPacket(mode, message));
    }

}
