package cf.sqlskid.rpgserver.client;

import cf.sqlskid.rpgserver.inventory.Inventory;
import cf.sqlskid.rpgserver.item.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ClientData {

    public UUID uuid;

    public List<Item> inventory = new ArrayList<>();

    public float x, y;

    public String username, password;

    public String worldName;

}
