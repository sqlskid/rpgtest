package cf.sqlskid.game;

import cf.sqlskid.game.chat.Chat;
import cf.sqlskid.game.entity.impl.EntityPlayerSP;
import cf.sqlskid.game.gfx.*;
import cf.sqlskid.game.gfx.screen.Screen;
import cf.sqlskid.game.gfx.screen.impl.LoginScreen;
import cf.sqlskid.game.listener.InputHandler;
import cf.sqlskid.game.network.Client;
import cf.sqlskid.game.sfx.SoundManager;
import cf.sqlskid.game.tile.TileManager;
import cf.sqlskid.game.world.World;
import cf.sqlskid.game.world.WorldManager;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.impl.KeepAlivePacket;

import java.awt.*;
import java.awt.image.BufferStrategy;
import java.io.IOException;

public class Game implements Runnable {

    public int width = 800;
    public int height = 600;
    public int tileSize = 64;
    public int scale = 1;

    public String title = "rpgtest";

    public static Game instance;
    public boolean localGame = false;

    private Thread thread;

    private boolean running;

    public synchronized void start()
    {
        running = true;
        thread = new Thread(this);
        thread.start();
    }

    public synchronized void stop() throws InterruptedException {
        running = false;
        thread.join();
    }

    public String playerName;
    public EntityPlayerSP thePlayer;
    public World theWorld;
    public boolean chatOpened;
    public String chatString = "";

    public Display display;
    public TileManager tileManager;
    public Client client;
    public Chat chat;
    public InputHandler inputHandler;
    public Camera camera;
    public Fonts fonts;
    public WorldManager worldManager;
    public Screen currentScreen;
    public SoundManager soundManager;

    private long lastTime = System.currentTimeMillis();

    private void begin() {
        instance = this;

        display = new Display(title,width,height);
        tileManager = new TileManager();
        inputHandler = new InputHandler();
        camera = new Camera(this, 0, 0);
        worldManager = new WorldManager();
        chat = new Chat();
        soundManager = new SoundManager();

        try {
            fonts = new Fonts();
        } catch (IOException | FontFormatException e) {
            e.printStackTrace();
        }

        display.getFrame().addKeyListener(inputHandler);
        display.getCanvas().addMouseListener(inputHandler);
        display.getCanvas().addMouseMotionListener(inputHandler);

        currentScreen = new LoginScreen();

        client = new Client();
    }

    public void reloadDisplay(){
        Game.instance.display.setupDisplay();
        display.getFrame().addKeyListener(inputHandler);
        display.getCanvas().addMouseListener(inputHandler);
        display.getCanvas().addMouseMotionListener(inputHandler);
    }

    @Override
    public void run() {
        begin();

        long lastTime = System.nanoTime();
        double unprocessed = 0;
        double nsPerTick = 1000000000.0 / 60;
        int frames = 0, ticks = 0;
        long lastTimer = System.currentTimeMillis();
        while (running)
        {
            long now = System.nanoTime();
            unprocessed += (now - lastTime) / nsPerTick;
            lastTime = now;
            frames++;
            while (unprocessed >= 1) {
                ticks++;
                tick();
                unprocessed -= 1;
            }

            try {
                Thread.sleep(4);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            if (System.currentTimeMillis() - lastTimer > 1000) {
                lastTimer += 1000;
                System.out.println(ticks + " ticks, " + frames + " fps");
                frames = 0;
                ticks = 0;
            }
            inputHandler.tick();
            render();
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    private void render() {
        if(display == null)
            return;

        display.getCanvas().setSize(new Dimension(display.getFrame().getWidth(),height));
        display.getCanvas().setMinimumSize(new Dimension(display.getFrame().getWidth(),height));
        display.getCanvas().setPreferredSize(new Dimension(display.getFrame().getWidth(),height));
        display.getCanvas().setMaximumSize(new Dimension(display.getFrame().getWidth(),height));

        BufferStrategy bs = display.getCanvas().getBufferStrategy();
        if (bs == null) {
            display.getCanvas().createBufferStrategy(3);
            return;
        }

        Graphics2D graphics = (Graphics2D) bs.getDrawGraphics();

        //graphics.scale(2,2);

        graphics.setColor(Color.black);
        graphics.fillRect(0, 0, width * scale, height * scale);
        if(currentScreen != null)
            currentScreen.render(graphics);

        graphics.dispose();
        bs.show();

        Game.instance.height = display.getFrame().getHeight();
        Game.instance.width = display.getFrame().getWidth();
    }

    private void tick()
    {
        if((System.currentTimeMillis() - lastTime) >= 5000)
        {
            if(client.isConnected && client.loggedIn)
            {
                KeepAlivePacket packet = (KeepAlivePacket) client.packetManager.getPacketById(HeaderStorage.instance.KEEPALIVE.getId());
                packet.sendPacket(packet.constructPacket());
            }

            lastTime = System.currentTimeMillis();
        }

        if(chat != null)
        {
            chat.deleteOutdated();
        }

        if(currentScreen != null)
        {
            currentScreen.tick();
        }
    }
}