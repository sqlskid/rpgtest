package me.hideri.ext.client.packet;


import java.lang.reflect.Field;

public class HeaderStorage
{
    public static final HeaderStorage instance = new HeaderStorage();

    public final Packet.Header KEYEXCHANGE = new Packet.Header("KEYEXCHANGE", -4);

    public final Packet.Header ENCRYPTED = new Packet.Header("ENCRYPTED", -3);
    public final Packet.Header LOGIN = new Packet.Header("LOGIN", -2);
    public final Packet.Header SIGNUP = new Packet.Header("SIGNUP", -1);
    public final Packet.Header KEEPALIVE = new Packet.Header("KEEPALIVE", 0);
    public final Packet.Header CHAT = new Packet.Header("CHAT", 1);
    public final Packet.Header ENTITY = new Packet.Header("ENTITY", 2);
    public final Packet.Header SYNC_ENTITY = new Packet.Header("SYNC_ENTITY", 3);
    public final Packet.Header INVENTORY = new Packet.Header("INVENTORY", 4);
    public final Packet.Header OBJECT = new Packet.Header("OBJECT", 5);
    public final Packet.Header POSITION = new Packet.Header("POSITION", 6);
    public final Packet.Header SPAWN = new Packet.Header("SPAWN", 7);
    public final Packet.Header WORLD = new Packet.Header("WORLD", 8);
    public final Packet.Header COSMETIC = new Packet.Header("COSMETIC", 9);
    public final Packet.Header INTERACT = new Packet.Header("INTERACT", 10);
    public final Packet.Header GUI = new Packet.Header("GUI", 11);
    public final Packet.Header ENTITY_ABILITIES = new Packet.Header("ENTITY_ABILITIES", 12);

    public Packet.Header getByID(long id)
    {
        for(Field field : this.getClass().getDeclaredFields())
        {
            field.setAccessible(true);

            if(field.getType().equals(Packet.Header.class))
            {
                try
                {
                    Packet.Header header = (Packet.Header) field.get(this);

                    if(header.getId() == id)
                    {
                        return header;
                    }
                }
                catch (IllegalAccessException e)
                {
                    e.printStackTrace();
                }
            }
        }

        return null;
    }
}
