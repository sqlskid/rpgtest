package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.entity.impl.EntityPlayer;
import cf.sqlskid.game.entity.impl.EntityRat;
import cf.sqlskid.game.entity.impl.EntityTrader;
import cf.sqlskid.game.network.Client;
import cf.sqlskid.game.utils.Wrapper;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.PacketReadException;

public class EntityPacket extends Packet
{
    public EntityPacket(Client client)
    {
        super(HeaderStorage.instance.ENTITY, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException
    {
        Header header = this.readHeader(packet);

        if(this.headerMatches(header))
        {
            Value mode = this.readValue("mode", this.readArguments(packet));

            Value absoluteID = this.readValue("aID", this.readArguments(packet));
            Value id = this.readValue("id", this.readArguments(packet));
            Value x = this.readValue("x", this.readArguments(packet));
            Value y = this.readValue("y", this.readArguments(packet));
            switch (mode.getInteger())
            {
                case 1:
                {
                    switch (id.getInteger()){
                        case 2:
                            Value name = this.readValue("name", this.readArguments(packet));
                            EntityPlayer entityPlayer = new EntityPlayer(name.getString());
                            entityPlayer.absoluteID = absoluteID.getInteger();
                            entityPlayer.setPos(x.getDouble(), y.getDouble());
                            Wrapper.getWorld().entityList.add(entityPlayer);
                            break;
                        case 3:
                            EntityTrader entityTrader = new EntityTrader();
                            entityTrader.absoluteID = absoluteID.getInteger();
                            entityTrader.setPos(x.getDouble(), y.getDouble());
                            Wrapper.getWorld().entityList.add(entityTrader);
                            break;
                        case 4:
                            EntityRat entityRat = new EntityRat();
                            entityRat.absoluteID = absoluteID.getInteger();
                            entityRat.setPos(x.getDouble(), y.getDouble());
                            Wrapper.getWorld().entityList.add(entityRat);
                            break;
                    }

                    break;
                }
                case 2:
                {
                    Value name = this.readValue("name", this.readArguments(packet));
                    Wrapper.getWorld().entityList.remove(Wrapper.getWorld().getPlayerByName(name.getString()));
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
    }
}
