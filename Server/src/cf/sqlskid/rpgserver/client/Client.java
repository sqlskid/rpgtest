package cf.sqlskid.rpgserver.client;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.entity.impl.EntityPlayer;
import cf.sqlskid.rpgserver.inventory.Inventory;
import me.hideri.ext.server.packet.PacketManager;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.UUID;

public class Client {

    public PublicKey theirKey;
    private String name;
    private UUID uuid;
    private final Socket socket;
    public boolean loggedIn;

    public PacketManager packetManager;

    public long ping;

    public DataInputStream input;
    public DataOutputStream output;
    public EntityPlayer player;
    public Inventory inventory = new Inventory(this);
    public HashMap<String, Long> temporaryTimeVars = new HashMap<>();

    public void disconnect(){
        try {
            getSocket().close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        Server.instance.clientList.remove(this);
    }

    public Client(Socket socket)
    {
        this.socket = socket;
    }

    public void setUuid(UUID uuid){
        this.uuid = uuid;
    }

    public UUID getUuid() {
        return uuid;
    }

    public Socket getSocket() {
        return socket;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
