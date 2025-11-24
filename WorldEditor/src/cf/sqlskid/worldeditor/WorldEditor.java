package cf.sqlskid.worldeditor;

import cf.sqlskid.game.gfx.Assets;
import cf.sqlskid.worldeditor.gfx.Camera;
import cf.sqlskid.worldeditor.gfx.Display;
import cf.sqlskid.worldeditor.gfx.SpriteSheet;
import cf.sqlskid.worldeditor.listener.InputHandler;
import cf.sqlskid.worldeditor.world.World;
import cf.sqlskid.worldeditor.world.WorldManager;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class WorldEditor extends Thread {

    public WorldEditor instance;

    public String[] args;

    public WorldEditor(String[] args){
        this.args = args;
    }

    public Camera camera;
    public Display display;
    public InputHandler inputHandler;
    public SpriteSheet spriteSheet;
    public boolean running = true;
    BufferedImage[] tileTexture;
    public World world;
    public WorldManager worldManager;
    public int currentTile = 1;

    public Font font;

    public int selectedTileX = 0, selectedTileY = 0;
    public void run(){
        instance = this;
        camera = new Camera(this, 0 ,0);
        display = new Display("World Editor",800,600);
        inputHandler = new InputHandler(this);
        worldManager = new WorldManager();
        tileTexture = new BufferedImage[32];
        tileTexture[1] = Assets.grass;
        tileTexture[2] = Assets.dirt;
        tileTexture[3] = Assets.stone;
        tileTexture[4] = Assets.goldBlock;
        tileTexture[5] = Assets.ironBlock;
        tileTexture[6] = Assets.plank;
        tileTexture[7] = Assets.water;
        tileTexture[8] = Assets.gravel;
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        try {
            font = Font.createFont(Font.TRUETYPE_FONT, new File("pixel.ttf")).deriveFont(12f);
        } catch (FontFormatException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        ge.registerFont(font);
        try {
            world = worldManager.loadWorld(new File(args[0]));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        display.getFrame().addKeyListener(inputHandler);
        display.getCanvas().addMouseListener(inputHandler);
        display.getCanvas().addMouseMotionListener(inputHandler);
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
                Thread.sleep(2);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            render();
        }
    }

    private void tick() {
    }

    private void render() {
        BufferStrategy bs = display.getCanvas().getBufferStrategy();
        if (bs == null) {
            display.getCanvas().createBufferStrategy(3);
            return;
        }

        Graphics2D graphics = (Graphics2D) bs.getDrawGraphics();

        graphics.setColor(Color.black);
        graphics.fillRect(0, 0, display.getFrame().getWidth(), display.getFrame().getHeight());

        int xStart = (int) Math.max(0, camera.getXOffset() / 64);
        int xEnd = (int) Math.min(world.getSizeX(), (camera.getXOffset() + 800) / 64 + 1);
        int yStart = (int) Math.max(0, camera.getYOffset() / 64);
        int yEnd = (int) Math.min(world.getSizeY(), (camera.getYOffset() + 600) / 64 + 1);

        for(int x = xStart; x < xEnd; x++) {
            for (int y = yStart; y < yEnd; y++) {
                if(world.getTile(x,y) != 0)
                {
                    graphics.drawImage(tileTexture[world.getTile(x,y)],( x * 64 - (int)camera.getXOffset()), (y * 64 - (int) camera.getYOffset()), 64, 64,null);
                }
            }
        }

        graphics.setColor(new Color(255, 255, 255, 50));
        graphics.fillRect((int) (selectedTileX * 64 - camera.getXOffset()), (int) (selectedTileY * 64 - camera.getYOffset()), 64, 64);

        graphics.setColor(Color.BLACK);
        graphics.fillRect(0,0, 240, 100);

        graphics.setFont(font);
        graphics.setColor(Color.WHITE);
        graphics.drawString("WorldEditor", 10, 15);
        graphics.drawString("Selected tile: " + currentTile, 10, 30);
        graphics.drawString("X: " + (selectedTileX), 10, 45);
        graphics.drawString("Y: " + (selectedTileY), 10, 60);

        graphics.dispose();
        bs.show();
    }

    private boolean left, up, down, right;

    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_W){
            camera.move(0, -10);
        }
        if(e.getKeyCode() == KeyEvent.VK_A){
            camera.move(-10, 0);
        }
        if(e.getKeyCode() == KeyEvent.VK_D){
            camera.move(10, 0);
        }
        if(e.getKeyCode() == KeyEvent.VK_S){
            camera.move(0, 10);
        }
        if(e.getKeyCode() == KeyEvent.VK_Q){
            if(currentTile < 1) return;

            currentTile--;
        }
        if(e.getKeyCode() == KeyEvent.VK_E){
            if(currentTile > 31) return;

            currentTile++;
        }

        if(e.getKeyCode() == KeyEvent.VK_ENTER){
            try {
                worldManager.saveWorld(world,new File(args[0]));
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }



    public void mouseClicked(MouseEvent e) {
        int actualX = (int) ((camera.getXOffset() + e.getX() ) / 64);
        int actualY = (int) ((camera.getYOffset() + e.getY() ) / 64);
        world.setTile(actualX,actualY,currentTile);
    }

    public void mouseMoved(MouseEvent e) {
        if (world.getTile((int) ((camera.getXOffset() + e.getX()) / 64), (int) ((camera.getYOffset() + e.getY()) / 64)) != 0) {
            selectedTileX = (int) ((camera.getXOffset() + e.getX()) / 64);
            selectedTileY = (int) ((camera.getYOffset() + e.getY()) / 64);
        }
    }
}
