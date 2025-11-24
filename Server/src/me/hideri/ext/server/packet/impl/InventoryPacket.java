package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.item.Item;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketReadException;
import me.hideri.ext.server.packet.PacketWriteException;

import java.util.StringJoiner;

public class InventoryPacket extends Packet
{
    public InventoryPacket(Client client)
    {
        super(HeaderStorage.instance.INVENTORY, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException
    {
        Header header = this.readHeader(packet);

        if(this.headerMatches(header))
        {
            Value mode = this.readValue("mode", this.readArguments(packet));
            Value id = this.readValue("id", this.readArguments(packet));
            Value amount = this.readValue("amount", this.readArguments(packet));

            switch (mode.getInteger())
            {
                case 4:
                {
                    if(client.inventory.containsItem(id.getInteger()))
                        client.inventory.removeItem(id.getInteger(),Math.abs(amount.getInteger()));
                    break;
                }
                default:
                {
                    throw new PacketReadException(this.getClass());
                }
            }
        }
    }

    @Override
    public void sendPacket(String packet) throws PacketWriteException
    {
        Value mode = this.readValue("mode", this.readArguments(packet));
        Value id = this.readValue("id", this.readArguments(packet));
        Value amount = this.readValue("amount", this.readArguments(packet));

        switch (mode.getInteger())
        {
            case 0:
            {
                StringJoiner inventoryDataValue = new StringJoiner("|");

                for(Item item : client.inventory.getItems())
                {
                    inventoryDataValue.add(item.getId() + "," + item.getAmount());
                }

                this.defaultSendPacket(mode, id, amount, Value.construct("items", inventoryDataValue.toString()));
                break;
            }
            case 1:
            case 2:
            case 3:
            {
                this.defaultSendPacket(mode, id, amount);
                break;
            }
            default:
            {
                throw new PacketWriteException(this.getClass());
            }
        }
    }
}
