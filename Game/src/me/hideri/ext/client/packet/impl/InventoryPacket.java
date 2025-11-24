package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.network.Client;
import cf.sqlskid.game.utils.Wrapper;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.PacketReadException;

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
                case 0:
                {
                    Value items = this.readValue("items", this.readArguments(packet));

                    for(String item : items.getString().split("\\|"))
                    {
                        int itemId = Integer.parseInt(item.split(",")[0]);
                        int itemAmount = Integer.parseInt(item.split(",")[1]);

                        if(!Wrapper.getInventory().containsItem(itemId))
                        {
                            Wrapper.getInventory().setItem(itemId, itemAmount);
                        }
                    }

                    break;
                }
                case 1:
                {
                    Wrapper.getInventory().addItem(id.getInteger(), amount.getInteger());
                    break;
                }
                case 2:
                {
                    if(Wrapper.getInventory().containsItem(id.getInteger()))
                    {
                        Wrapper.getInventory().removeItem(id.getInteger(), amount.getInteger());
                    }

                    break;
                }
                case 3:
                {
                    Wrapper.getInventory().setItem(id.getInteger(), amount.getInteger());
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
    public void sendPacket(String packet)
    {
        Value mode = this.readValue("mode", this.readArguments(packet));
        Value id = this.readValue("id", this.readArguments(packet));
        Value amount = this.readValue("amount", this.readArguments(packet));

        this.defaultSendPacket(mode,id,amount);
    }
}
