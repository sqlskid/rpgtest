package cf.sqlskid.rpgserver.client;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.inventory.Items;
import cf.sqlskid.rpgserver.item.CoinsItem;
import cf.sqlskid.rpgserver.item.IronPickaxeItem;
import cf.sqlskid.rpgserver.item.Item;
import cf.sqlskid.rpgserver.item.cosmetic.TopHatItem;
import cf.sqlskid.rpgserver.util.HashUtil;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClientDataManager {

    //public File saveFile = new File("table.data");
    public File saveJsonFile = new File("table.json");
    public List<ClientData> clientDataList = new ArrayList<>();

    public ClientDataManager(){
        /*if(!saveFile.exists()){
            try {
                saveFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }*/

        if(!saveJsonFile.exists()){
            try {
                saveJsonFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean register(String username, String password){
        if(getClientDataByUsername(username) != null)
            return false;

        ClientData clientData = new ClientData();
        IronPickaxeItem item = new IronPickaxeItem();
        TopHatItem topHat = new TopHatItem();
        clientData.username = username;
        clientData.password = HashUtil.MD5(password);
        clientData.uuid = UUID.randomUUID();
        clientData.x = 32;
        clientData.y = 32;
        clientData.inventory.add(item);
        clientData.inventory.add(topHat);
        clientDataList.add(clientData);
        return true;
    }

    public boolean checkLogin(String username, String password){
        for(ClientData clientData: clientDataList){
            if(clientData.username.equals(username)){
                if(clientData.password.equals(HashUtil.MD5(password))){
                    return true;
                }
            }
        }
        return false;
    }


    public void saveDataByClient(Client client){
        for(ClientData clientData: clientDataList){
            if(clientData.username.equals(client.getName())){
                clientData.x = (float) client.player.x;
                clientData.y = (float) client.player.y;
                clientData.inventory = client.inventory.getItems();
            }

        }
    }

    public void saveAllClients(){
        for(Client client: Server.instance.clientList){
            ClientData clientData = getClientDataByUsername(client.getName());
            clientData.x = (float) client.player.x;
            clientData.y = (float) client.player.y;
        }
    }

    public ClientData getClientDataByUsername(String username){
        for(ClientData clientData: clientDataList){
            if(clientData.username.equalsIgnoreCase(username)){
                return clientData;
            }
        }
        return null;
    }

   /* public void loadData() throws FileNotFoundException {
        Scanner myReader = new Scanner(saveFile);
        while (myReader.hasNextLine()) {
            String text = myReader.nextLine();
            String[] data = text.split(":");
            ClientData clientData = new ClientData();
            clientData.username = data[0];
            clientData.password = data[1];
            clientData.x = Float.parseFloat(data[2]);
            clientData.y = Float.parseFloat(data[3]);
            clientDataList.add(clientData);
            System.out.println("Loaded data for " + data[0]);
        }
        myReader.close();
    }*/

    public void loadJsonData() throws Exception {
        BufferedReader buf = new BufferedReader(new FileReader(saveJsonFile));
        StringBuilder sb = new StringBuilder();
        String line;
        while((line=buf.readLine()) != null)
        {
            sb.append(line);
        }
        JSONObject json = new JSONObject(sb.toString());
        ArrayList<String> list = new ArrayList<>(json.keySet());
        for(String string: list){
            JSONArray array = json.getJSONArray(string);
            JSONObject object = array.getJSONObject(0);
            JSONObject items = object.getJSONObject("items");
            ClientData clientData = new ClientData();
            clientData.username = object.getString("username");
            clientData.password = object.getString("password");
            clientData.uuid = UUID.fromString(string);
            clientData.x = object.getFloat("x");
            clientData.y = object.getFloat("y");

            ArrayList<String> itemSet = new ArrayList<>(items.keySet());
            for(String itemID: itemSet){
                int actualItemID = Integer.parseInt(itemID);
                int actualItemAmount = items.getInt(itemID);
                Item actualItem = Items.getItemById(actualItemID);
                actualItem.setAmount(actualItemAmount);
                clientData.inventory.add(actualItem);
            }

            clientDataList.add(clientData);
        }
    }

    public void saveJsonData() throws Exception {
        FileWriter pw = new FileWriter(saveJsonFile);
        JSONObject jsonObject = new JSONObject();

        System.out.println("Saving user data...");
        long currentMS = System.currentTimeMillis();
        for(ClientData clientData: clientDataList){
            JSONObject obj = new JSONObject();
            JSONArray jsonArray = new JSONArray();
            obj.put("username", clientData.username);
            obj.put("password", clientData.password);
            obj.put("x", clientData.x);
            obj.put("y", clientData.y);

            JSONObject items = new JSONObject();
            for(Item item: clientData.inventory){
                items.put(String.valueOf(item.getId()), item.getAmount());
            }

            obj.put("items", items);

            jsonArray.put(obj);
            jsonObject.put(clientData.uuid.toString(), jsonArray);
        }

        System.out.println("Saved! Done in " + (System.currentTimeMillis() - currentMS) + "ms!");

        pw.write(jsonObject.toString(2));
        pw.close();
    }

    public boolean isLegal(String string) {
        Pattern checkPattern;
        Matcher match;

        if(string.contains(" "))
            return false;

        checkPattern = Pattern.compile("[^a-zA-Z0-9]");

        match = checkPattern.matcher(string);

        return !match.find();
    }

    /*public void saveData() throws IOException {
        FileWriter pw = new FileWriter(saveFile);
        for(ClientData clientData: clientDataList){
            String textToWrite = clientData.username + ":" + clientData.password + ":" + clientData.x + ":" + clientData.y;
            pw.write(textToWrite);
        }
        pw.close();
    }*/

}
