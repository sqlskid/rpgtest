package me.hideri.ext.server.packet;

import cf.sqlskid.rpgserver.client.Client;
import me.hideri.ext.server.packet.impl.*;

import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

public class PacketManager
{
    public final BlockingDeque<Packet> packetList = new LinkedBlockingDeque<>();

    public PacketManager(Client client)
    {
        this.packetList.add(new LoginPacket(client));
        this.packetList.add(new KeepAlivePacket(client));
        this.packetList.add(new PositionPacket(client));
        this.packetList.add(new SpawnPacket(client));
        this.packetList.add(new EntityPacket(client));
        this.packetList.add(new EntitySyncPacket(client));
        this.packetList.add(new WorldPacket(client));
        this.packetList.add(new ChatPacket(client));
        this.packetList.add(new ObjectPacket(client));
        this.packetList.add(new InventoryPacket(client));
        this.packetList.add(new SignupPacket(client));
        this.packetList.add(new CosmeticPacket(client));
        this.packetList.add(new InteractPacket(client));
        this.packetList.add(new GuiPacket(client));
        this.packetList.add(new EntityAbilitiesPacket(client));
        this.packetList.add(new KeyExchangePacket(client));
        this.packetList.add(new EncryptedPacket(client));

    }

    public Packet getPacketById(long id)
    {
        for(Packet packet : packetList)
        {
            if(packet.headerMatches(HeaderStorage.instance.getByID(id)))
            {
                return packet;
            }
        }

        return null;
    }
}
