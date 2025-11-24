package cf.sqlskid.rpgserver.client;

import cf.sqlskid.rpgserver.Server;
import me.hideri.ext.server.packet.*;
import me.hideri.ext.server.packet.impl.*;


import java.io.DataInputStream;
import java.io.DataOutputStream;

public class ClientHandler extends Thread
{
    private final Client client;

    public ClientHandler(Client client)
    {
        this.client = client;
    }

    @Override
    public void run() {
        try {
            client.input = new DataInputStream(client.getSocket().getInputStream());
            client.output = new DataOutputStream(client.getSocket().getOutputStream());
            client.packetManager = new PacketManager(client);
        }
        catch (Exception e)
        {
            System.out.println("Client dropped. Reason: " + e.getMessage());
            e.printStackTrace();
            Server.instance.clientDataManager.saveDataByClient(client);
            Server.instance.clientList.remove(client);

            for(Client client : Server.instance.clientList)
            {
                Packet.Value mode = Packet.Value.construct("mode", 2);
                Packet.Value id = Packet.Value.construct("id", this.client.player.entityID);
                Packet.Value name = Packet.Value.construct("name", this.client.getName());
                Packet.Value absoluteID = Packet.Value.construct("aID", this.client.player.entityID);

                EntityPacket packet = (EntityPacket) client.packetManager.getPacketById(HeaderStorage.instance.ENTITY.getId());

                try
                {
                    packet.sendPacket(packet.constructPacket(mode, name, absoluteID, id));
                }
                catch (PacketWriteException ex)
                {
                    ex.printStackTrace();
                }
            }

            stop();
        }

        try {
            handleClient();
        } catch (Exception e) {
            System.out.println("Client dropped. Reason: " + e.getMessage());

            Server.instance.clientDataManager.saveDataByClient(client);
            Server.instance.clientList.remove(client);

            for(Client client : Server.instance.clientList)
            {
                Packet.Value mode = Packet.Value.construct("mode", 2);
                Packet.Value id = Packet.Value.construct("id", this.client.player.entityID);
                Packet.Value name = Packet.Value.construct("name", this.client.getName());
                Packet.Value absoluteID = Packet.Value.construct("aID", this.client.player.entityID);
                EntityPacket packet = (EntityPacket) client.packetManager.getPacketById(HeaderStorage.instance.ENTITY.getId());

                try
                {
                    packet.sendPacket(packet.constructPacket(mode, name, id, absoluteID));
                }
                catch (PacketWriteException ex)
                {
                    ex.printStackTrace();
                }
            }

            stop();
        }
    }

    private void handleClient() throws Exception
    {
        String line;

        Server.instance.aes.generateKey(client);

        while (true)
        {
            while (!(line = client.input.readUTF()).equals(""))
            {
                Packet.Header header = Packet.readHeader(line);

                Packet packet = client.packetManager.getPacketById(header.getId());
                if(client.theirKey == null)
                {
                    if(!(packet instanceof KeyExchangePacket))
                    {
                        client.getSocket().close();
                        Server.instance.clientList.remove(client);
                        System.out.println("Client dropped. Reason: Failed to exchange keys");
                        return;
                    }
                }

                if(!(packet instanceof EncryptedPacket) && client.theirKey != null)
                {
                    client.getSocket().close();
                    Server.instance.clientList.remove(client);
                    System.out.println("Client dropped. Reason: Unsafe packets");
                    return;
                }


                /*if(!client.loggedIn)
                {
                    if(!(packet instanceof LoginPacket) && !(packet instanceof SignupPacket))
                    {
                        client.getSocket().close();
                        Server.instance.clientList.remove(client);
                        System.out.println("Client dropped. Reason: Failed to login");
                    }
                }*/

                if(packet == null)
                {
                    client.getSocket().close();
                    Server.instance.clientList.remove(client);

                    for(Client client : Server.instance.clientList)
                    {
                        Packet.Value mode = Packet.Value.construct("mode", 1);
                        Packet.Value name = Packet.Value.construct("name", client.getName());

                        EntityPacket entityPacket = (EntityPacket) client.packetManager.getPacketById(HeaderStorage.instance.ENTITY.getId());

                        try
                        {
                            entityPacket.sendPacket(entityPacket.constructPacket(mode, name));
                        }
                        catch (PacketWriteException ex)
                        {
                            ex.printStackTrace();
                        }
                    }

                    System.out.println("Client dropped. Reason: Invalid packet id");
                    stop();
                }
                else
                {
                    try
                    {
                        Packet.Value sendTime = Packet.readValue("timestamp", Packet.readArguments(line));
                        long receiveTime = System.currentTimeMillis() - sendTime.getLong();
                        packet.readPacket(line);
                        //System.out.println("Took " + receiveTime + "ms to receive packet (" + packet.getClass().getSimpleName() + ") from " + client.getName());
                    }
                    catch (PacketReadException | PacketWriteException e)
                    {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}
