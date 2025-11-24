package cf.sqlskid.rpgserver.encryption;


import cf.sqlskid.rpgserver.client.Client;

import javax.crypto.Cipher;
import java.security.*;
import java.util.Base64;
import java.util.HashMap;

public class RSA {
    private HashMap<Client, KeyPair> keys = new HashMap<>();

    public KeyPairGenerator generator;

    public RSA()  {
        try {
            generator = KeyPairGenerator.getInstance("RSA");
            generator.initialize(1024);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void generateKey(Client client){
        if(!keys.containsKey(client)){
            keys.put(client, generator.generateKeyPair());
        }
    }

    public KeyPair getKeyPair(Client client){
        return keys.get(client);
    }

    public void removeKey(Client client){
        keys.remove(client);
    }

    private String encode(byte[] data){
        return Base64.getEncoder().encodeToString(data);
    }
    private byte[] decode(String data){
        return Base64.getDecoder().decode(data);
    }

    public String encrypt(String message, PublicKey publicKey) throws Exception{
        byte[] messageToBytes = message.getBytes();
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(Cipher.ENCRYPT_MODE,publicKey);
        byte[] encryptedBytes = cipher.doFinal(messageToBytes);
        return encode(encryptedBytes);
    }

    public String decrypt(String encryptedMessage, PrivateKey privateKey) throws Exception{
        byte[] encryptedBytes = decode(encryptedMessage);
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(Cipher.DECRYPT_MODE,privateKey);
        byte[] decryptedMessage = cipher.doFinal(encryptedBytes);
        return new String(decryptedMessage,"UTF8");
    }

}
