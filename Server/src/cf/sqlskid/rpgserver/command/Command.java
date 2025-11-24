package cf.sqlskid.rpgserver.command;

import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.impl.ChatPacket;

public abstract class Command {

    protected String name;
    protected boolean adminOnly = false;

    public Command(String name, boolean adminOnly){
        this.name = name;
        this.adminOnly = adminOnly;
    }

    public void respond(Client client,String text){
        Packet.Value username = Packet.Value.construct("username", "Server");
        Packet.Value message = Packet.Value.construct("message", text);

        ChatPacket packet = (ChatPacket) client.packetManager.getPacketById(HeaderStorage.instance.CHAT.getId());

        packet.sendPacket(packet.constructPacket(username, message));
    }

    public abstract void execute(Client client, String[] args);

    public String getName() {
        return name;
    }

    public boolean isAdminOnly() {
        return adminOnly;
    }
}
