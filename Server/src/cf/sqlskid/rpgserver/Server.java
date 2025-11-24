package cf.sqlskid.rpgserver;

import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.client.ClientDataManager;
import cf.sqlskid.rpgserver.command.CommandManager;
import cf.sqlskid.rpgserver.encryption.AES;
import cf.sqlskid.rpgserver.encryption.RSA;
import cf.sqlskid.rpgserver.entity.impl.EntityRat;
import cf.sqlskid.rpgserver.entity.impl.EntityTrader;
import cf.sqlskid.rpgserver.object.FishingSpotObject;
import cf.sqlskid.rpgserver.object.FlowersObject;
import cf.sqlskid.rpgserver.object.OreObject;
import cf.sqlskid.rpgserver.shop.ShopManager;
import cf.sqlskid.rpgserver.util.AutoSave;
import cf.sqlskid.rpgserver.world.World;
import cf.sqlskid.rpgserver.world.WorldManager;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Server extends Thread{

    public static Server instance;

    public List<Client> clientList = new ArrayList<>();
    public World greenWorld = new World("Green",64, 64);

    public int port;
    public boolean running = true;

    public RSA rsa = new RSA();
    public AES aes = new AES();

    public ClientDataManager clientDataManager = new ClientDataManager();
    public ConnectionHandler connectionHandler = new ConnectionHandler();
    public CommandManager commandManager = new CommandManager();
    public AutoSave autoSave = new AutoSave();
    public WorldManager worldManager = new WorldManager();
    public ShopManager shopManager = new ShopManager();
    public Server(int port) throws IOException {
        this.port = port; 
    }

    private void startServer(int port) throws IOException {
        instance = this;
        System.out.println("Starting server... PORT: " + port);
        connectionHandler.start();
        try {
            clientDataManager.loadJsonData();
        } catch (Exception e) {
            e.printStackTrace();
        }

      //  generateWorld();

        greenWorld = worldManager.loadWorld(new File("green.world"));
        greenWorld.setMusicName("title");

        //worldManager.saveWorld(world, new File("green.world"));

        //TODO: SAVING OBJECTS INTO WORLD FILE

        OreObject oreObject = new OreObject();
        oreObject.setPosition(26, 45);
        OreObject oreObject1 = new OreObject();
        oreObject1.setPosition(27, 46);
        OreObject oreObject2 = new OreObject();
        oreObject2.setPosition(28, 46);
        FishingSpotObject fishingSpot = new FishingSpotObject();
        fishingSpot.setPosition(37, 33);
        FishingSpotObject fishingSpot1 = new FishingSpotObject();
        fishingSpot1.setPosition(36, 34);
        FishingSpotObject fishingSpot2 = new FishingSpotObject();
        fishingSpot2.setPosition(38, 32);


        FlowersObject flowersObject = new FlowersObject();
        flowersObject.setPosition(36, 29);
        FlowersObject flowersObject1 = new FlowersObject();
        flowersObject1.setPosition(37, 29);
        FlowersObject flowersObject2 = new FlowersObject();
        flowersObject2.setPosition(38, 29);
        FlowersObject flowersObject3 = new FlowersObject();
        flowersObject3.setPosition(39, 29);

        greenWorld.getObjectList().add(fishingSpot);
        greenWorld.getObjectList().add(fishingSpot1);
        greenWorld.getObjectList().add(fishingSpot2);
        greenWorld.getObjectList().add(oreObject);
        greenWorld.getObjectList().add(oreObject1);
        greenWorld.getObjectList().add(oreObject2);
        greenWorld.getObjectList().add(flowersObject);
        greenWorld.getObjectList().add(flowersObject1);
        greenWorld.getObjectList().add(flowersObject2);
        greenWorld.getObjectList().add(flowersObject3);


        EntityTrader entityTrader = new EntityTrader();
        entityTrader.setPos(32,28);
        greenWorld.getEntityList().add(entityTrader);

        EntityRat entityRat = new EntityRat();
        entityRat.setPos(38, 28);
        greenWorld.getEntityList().add(entityRat);


        autoSave.start();
    }

    public void run(){
        try {
            startServer(port);
        } catch (IOException e) {
            e.printStackTrace();
        }
        long lastTime = System.nanoTime();
        double unprocessed = 0;
        double nsPerTick = 1000000000.0 / 60;
        while (running)
        {
            long now = System.nanoTime();
            unprocessed += (now - lastTime) / nsPerTick;
            lastTime = now;
            while (unprocessed >= 1) {
                tick();
                unprocessed -= 1;
            }
            try {
                sleep(1);
            } catch (Exception ignored) {

            }
        }
        try {
            clientDataManager.saveJsonData();
        } catch (Exception e) {
            e.printStackTrace();
        }
        for(Client c: clientList){
            try {
                c.getSocket().close();
            } catch (IOException ignored) {}
        }
        autoSave.stop();
        System.exit(69);
    }

    public Client getClientByName(String name){
        for(Client client: clientList){
            if(client != null) {
                if(client.getName() != null) {
                    if (client.getName().equalsIgnoreCase(name)) {
                        return client;
                    }
                }
            }
        }
        return null;
    }

    public void stopServer(){
        running = false;
        System.out.println("Stopping server!");
    }

    private void generateWorld() {
        for (int x = 0; x < 64; x++) {
            for (int y = 0; y < 64; y++) {
                greenWorld.setTile(x,y,1);
            }
        }

        greenWorld.setTile(30,30,3);
        greenWorld.setTile(30,29,3);
        greenWorld.setTile(30,28,3);
        greenWorld.setTile(30,27,3);
        greenWorld.setTile(31,27,3);
        greenWorld.setTile(32,27,3);
        greenWorld.setTile(33,27,3);
        greenWorld.setTile(34,27,3);
        greenWorld.setTile(34,28,3);
        greenWorld.setTile(34,29,3);
        greenWorld.setTile(34,30,3);
        greenWorld.setTile(33,30,3);
        greenWorld.setTile(31,30,3);

    }

    private void tick() {
       if(greenWorld != null)
           greenWorld.tick();
    }


}
