package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.item.Item;
import cf.sqlskid.game.item.Items;
import cf.sqlskid.game.network.Client;
import cf.sqlskid.game.object.*;
import cf.sqlskid.game.object.Object;
import cf.sqlskid.game.utils.Wrapper;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.PacketReadException;

public class ObjectPacket extends Packet
{
    public ObjectPacket(Client client)
    {
        super(HeaderStorage.instance.OBJECT, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException
    {
        Header header = this.readHeader(packet);

        if(this.headerMatches(header))
        {
            Value mode = this.readValue("mode", this.readArguments(packet));

            switch ((int) mode.getValue())
            {
                case 1:
                {
                    Value id = this.readValue("id", this.readArguments(packet));
                    Value aID = this.readValue("aID", this.readArguments(packet));
                    Value x = this.readValue("x", this.readArguments(packet));
                    Value y = this.readValue("y", this.readArguments(packet));

                    switch ((int) id.getValue())
                    {
                        case 1001:
                        {
                            final OreObject ore = new OreObject();
                            ore.setPosition(x.getInteger(), y.getInteger());
                            ore.absoluteID = aID.getInteger();
                            Game.instance.theWorld.objectList.add(ore);
                        }
                        break;
                        case 1002:
                        {
                            final TraderObject traderObject = new TraderObject();
                            traderObject.setPosition(x.getInteger(), y.getInteger());
                            traderObject.absoluteID = aID.getInteger();
                            Game.instance.theWorld.objectList.add(traderObject);
                        }
                        break;
                        case 1003:
                        {
                            final FishingSpotObject fishingSpotObject = new FishingSpotObject();
                            fishingSpotObject.setPosition(x.getInteger(), y.getInteger());
                            fishingSpotObject.absoluteID = aID.getInteger();
                            Game.instance.theWorld.objectList.add(fishingSpotObject);
                        }
                        break;
                        case 1004:
                        {
                            final FlowersObject flowersObject = new FlowersObject();
                            flowersObject.setPosition(x.getInteger(), y.getInteger());
                            flowersObject.absoluteID = aID.getInteger();
                            Game.instance.theWorld.objectList.add(flowersObject);
                        }
                        break;
                        case 1020:
                        {
                            Value item = this.readValue("item", this.readArguments(packet));

                            if(item == null)
                                return;

                            String[] argz = item.getString().split(":");

                            Item i = Items.getItemById(Integer.parseInt(argz[1]));
                            i.setAmount(Integer.parseInt(argz[2]));


                            Object object = Wrapper.getWorld().getObjectByAbsoluteID(aID.getInteger());
                            if(object != null)
                            {
                                if(object instanceof DroppedItemObject)
                                {
                                    DroppedItemObject dr = (DroppedItemObject) object;

                                    if(argz[0].equals("ADD")){
                                        dr.addItem(i);
                                    } else if (argz[0].equals("REMOVE")) {
                                        dr.removeItem(i);
                                    }
                                    return;
                                }
                            }

                            final DroppedItemObject d = new DroppedItemObject() ;
                            d.setPosition(x.getInteger(), y.getInteger());
                            d.absoluteID = aID.getInteger();


                            if(argz[0].equals("ADD")){
                                d.addItem(i);
                            } else if (argz[0].equals("REMOVE")) {
                                d.removeItem(i);
                            }

                            Game.instance.theWorld.objectList.add(d);
                        }
                        break;
                    }

                    break;
                }
                case 2:
                {
                    Value message = this.readValue("message", this.readArguments(packet));
                    Wrapper.getChat().createConsole(message.getString(), 6000L);
                    break;
                }
                case 3:
                {
                    Value x = this.readValue("x", this.readArguments(packet));
                    Value y = this.readValue("y", this.readArguments(packet));

                    if(Wrapper.getWorld().getObject(x.getInteger(),y.getInteger()) != null){
                      Wrapper.getWorld().objectList.remove(Wrapper.getWorld().getObject(x.getInteger(),y.getInteger()));
                    }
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
        this.defaultSendPacket(this.readArguments(packet));
    }
}
