package cf.sqlskid.game.network;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.encryption.AES;
import cf.sqlskid.game.encryption.RSA;
import cf.sqlskid.game.gfx.screen.impl.GameScreen;
import cf.sqlskid.game.gfx.screen.impl.LoginScreen;
import me.hideri.ext.client.packet.*;
import me.hideri.ext.client.packet.impl.LoginPacket;
import me.hideri.ext.client.packet.impl.SignupPacket;

import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import java.awt.dnd.DragSource;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.security.PublicKey;

public class Client extends Thread
{
    public PublicKey theirKey;
    private Socket socket;

    public DataOutputStream output;
    public DataInputStream input;
    public PacketManager packetManager;
    public boolean isConnected = false;
    public boolean registering = false;

    public RSA rsa;
    public AES aes;

    public String status = "Logging in...";

    public String username;
    public String password;

    public boolean loggedIn;


    @Override
    public void run() {
        try
        {
            this.socket = new Socket("127.0.0.1", 7900);

            handle();
        }
        catch (Exception e)
        {
            e.printStackTrace();
            status = "Failed to connect!";
            isConnected = false;

            if(socket.isConnected()) {
                try {
                    socket.close();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }

            if(Game.instance.currentScreen instanceof GameScreen)
            {
                Game.instance.currentScreen = new LoginScreen();
            }

            stop();
        }
    }

    public void disconnect(){
        try {
            isConnected = false;
            stop();
            socket.close();
        } catch (IOException ignored) {
        }
    }

    private void handle() throws Exception
    {
        rsa = new RSA();
        aes = new AES();
        output = new DataOutputStream(socket.getOutputStream());
        input = new DataInputStream(socket.getInputStream());
        packetManager = new PacketManager(this);

        aes.generateKey();

        try {
            packetManager.getPacketById(HeaderStorage.instance.KEYEXCHANGE.getId()).sendPacket("");
        } catch (PacketWriteException e) {
            throw new RuntimeException(e);
        }

        String line;

        isConnected = true;

        while (isConnected)
        {
            while (!(line = input.readUTF()).equals(""))
            {
                Packet.Header header = Packet.readHeader(line);
                Packet packet = packetManager.getPacketById(header.getId());

                if(packet == null)
                {
                    socket.close();
                    System.out.println("Client dropped. Reason: Invalid packet id");
                }
                else
                {
                    try
                    {
                        Packet.Value sendTime = Packet.readValue("timestamp", Packet.readArguments(line));
                        long receiveTime = System.currentTimeMillis() - sendTime.getLong();
                        packet.readPacket(line);
                       // System.out.println("Took " + receiveTime + "ms to receive packet (" + packet.getClass().getSimpleName() + ") from Server");
                    }
                    catch (PacketReadException e)
                    {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}
