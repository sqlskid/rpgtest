package me.hideri.ext.server.packet.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.client.ClientData;
import cf.sqlskid.rpgserver.entity.Entity;
import cf.sqlskid.rpgserver.entity.impl.EntityPlayer;
import cf.sqlskid.rpgserver.item.Item;
import cf.sqlskid.rpgserver.item.cosmetic.CosmeticItem;
import cf.sqlskid.rpgserver.object.Object;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.PacketReadException;
import me.hideri.ext.server.packet.PacketWriteException;

public class LoginPacket extends Packet
{
    public LoginPacket(Client client)
    {
        super(HeaderStorage.instance.LOGIN, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException, PacketWriteException
    {
        Value username = this.readValue("username", this.readArguments(packet));
        Value password = this.readValue("password", this.readArguments(packet));

        if(Server.instance.getClientByName(username.getString()) != null)
        {
            client.disconnect();
            return;
        }

        if(!Server.instance.clientDataManager.checkLogin(username.getString(), password.getString()))
        {
            client.disconnect();
            return;
        }

        ClientData clientData = Server.instance.clientDataManager.getClientDataByUsername(username.getString());

        if(clientData == null)
        {
            client.disconnect();
            return;
        }

        client.setName(username.getString());
        client.loggedIn = true;

        client.setUuid(clientData.uuid);
        client.player = new EntityPlayer(client.getName());

        client.player.x = clientData.x;
        client.player.y = clientData.y;

        client.packetManager.getPacketById(HeaderStorage.instance.WORLD.getId()).sendPacket("");

        Value mode = Value.construct("mode", 1);

        for(Object object : Server.instance.greenWorld.getObjectList())
        {
            Value id = Value.construct("id", object.getId());
            Value x = Value.construct("x", object.getX());
            Value y = Value.construct("y", object.getY());
            Value aID = Value.construct("aID", object.absoluteId);

            ObjectPacket objectPacket = (ObjectPacket) client.packetManager.getPacketById(HeaderStorage.instance.OBJECT.getId());

            objectPacket.sendPacket(objectPacket.constructPacket(mode, id, x, y, aID));
        }

        Value success = Value.construct("success", true);

        this.defaultSendPacket(success);

        Server.instance.greenWorld.getEntityList().add(client.player);

        for(Client client: Server.instance.clientList)
        {
            if(client != this.client)
            {
                Value clientEntity = Value.construct("name", this.client.getName());
                Value otherEntity = Value.construct("name", client.getName());
                Value clientEntityX = Value.construct("x", this.client.player.x);
                Value otherEntityX = Value.construct("x", client.player.x);
                Value clientEntityY = Value.construct("y", this.client.player.y);
                Value otherEntityY = Value.construct("y", client.player.y);
                Value clientEntityAID = Value.construct("aID", this.client.player.absoluteId);
                Value otherEntityAID = Value.construct("aID", client.player.absoluteId);
                Value clientEntityID = Value.construct("id", this.client.player.entityID);
                Value otherEntityID = Value.construct("id", client.player.entityID);

                EntityPacket otherEntityPacket = (EntityPacket) client.packetManager.getPacketById(HeaderStorage.instance.ENTITY.getId());
                EntityPacket clientEntityPacket = (EntityPacket) this.client.packetManager.getPacketById(HeaderStorage.instance.ENTITY.getId());

                otherEntityPacket.sendPacket(otherEntityPacket.constructPacket(mode, clientEntity, clientEntityX, clientEntityY, clientEntityID, clientEntityAID ));
                clientEntityPacket.sendPacket(clientEntityPacket.constructPacket(mode, otherEntity, otherEntityX, otherEntityY, otherEntityID, otherEntityAID));
            }
        }

        for(Entity entity: Server.instance.greenWorld.getEntityList()){
            if(!(entity instanceof EntityPlayer)){
                Value entityName = Value.construct("name", "Useless variable name lol!");
                Value entityX = Value.construct("x", entity.x);
                Value entityY = Value.construct("y", entity.y);
                Value entityAID = Value.construct("aID", entity.absoluteId);
                Value entityID = Value.construct("id", entity.entityID);

                EntityPacket entityPacket = (EntityPacket) client.packetManager.getPacketById(HeaderStorage.instance.ENTITY.getId());
                entityPacket.sendPacket(entityPacket.constructPacket(mode, entityName, entityX, entityY, entityID, entityAID));
            }
        }

        for(Client client: Server.instance.clientList) {
            if (client != this.client) {
                for(Item item: client.inventory.getItems()){
                    if(item instanceof CosmeticItem){
                        if(((CosmeticItem) item).equipped){
                            Value action = Value.construct("action", "equip");
                            Value itemID = Value.construct("item", item.getId());
                            Value playerName = Value.construct("playerName", client.getName());

                            CosmeticPacket cosmeticPacket = (CosmeticPacket) this.client.packetManager.getPacketById(HeaderStorage.instance.COSMETIC.getId());
                            cosmeticPacket.sendPacket(cosmeticPacket.constructPacket(playerName,action,itemID));
                        }
                    }
                }
            }
        }

        for(Item item: clientData.inventory){
            client.inventory.setItem(item.getId(), item.getAmount());
        }

        System.out.println(client.getName() + " has logged in successfully! (x: " + (int) client.player.x + " , y: " + (int) client.player.y + " , hp: " + client.player.health + ")");
    }

    @Override
    public void sendPacket(String packet)
    {
    }
}
