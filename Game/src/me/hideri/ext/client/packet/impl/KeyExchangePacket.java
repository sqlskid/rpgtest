package me.hideri.ext.client.packet.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.network.Client;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.PacketReadException;
import me.hideri.ext.client.packet.PacketWriteException;


import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;

public class KeyExchangePacket extends Packet {

    public KeyExchangePacket(Client client) {
        super(HeaderStorage.instance.KEYEXCHANGE, client);
    }

    @Override
    public void readPacket(String packet) throws PacketReadException {
        Value publicKey = this.readValue("publicKey", this.readArguments(packet));
        byte[] encodedPb = Base64.getDecoder().decode(publicKey.getBytes());
        try {
            KeyFactory RSA = KeyFactory.getInstance("RSA");
            X509EncodedKeySpec keySpecPb = new X509EncodedKeySpec(encodedPb);
            client.theirKey = RSA.generatePublic(keySpecPb);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            e.printStackTrace();
        }

        if(Game.instance.client.registering){
            SignupPacket SignupPacket = (SignupPacket) Game.instance.client.packetManager.getPacketById(HeaderStorage.instance.SIGNUP.getId());

            SignupPacket.sendPacket(SignupPacket.constructPacket());
        }
        else
        {
            LoginPacket loginPacket = (LoginPacket) Game.instance.client.packetManager.getPacketById(HeaderStorage.instance.LOGIN.getId());

            loginPacket.sendPacket(loginPacket.constructPacket());
        }
    }

    @Override
    public void sendPacket(String packet) throws PacketWriteException {
        client.rsa.generateKey();
        Value publicKey = Value.construct("publicKey", Base64.getEncoder().encode(client.rsa.keyPair.getPublic().getEncoded()));
        this.defaultSendPacket(publicKey);
    }
}
