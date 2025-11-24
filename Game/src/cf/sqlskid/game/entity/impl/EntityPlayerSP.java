package cf.sqlskid.game.entity.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.entity.Direction;
import cf.sqlskid.game.entity.EntityLiving;
import cf.sqlskid.game.gfx.Assets;
import cf.sqlskid.game.inventory.Inventory;
import cf.sqlskid.game.item.Item;
import cf.sqlskid.game.item.cosmetic.CosmeticItem;
import cf.sqlskid.game.listener.InputHandler;
import cf.sqlskid.game.object.Object;
import cf.sqlskid.game.utils.Globals;
import cf.sqlskid.game.utils.Wrapper;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.impl.ChatPacket;
import me.hideri.ext.client.packet.impl.ObjectPacket;
import me.hideri.ext.client.packet.impl.PositionPacket;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Objects;

public class EntityPlayerSP extends EntityLiving {

    private InputHandler inputHandler = Game.instance.inputHandler;

    private float moveX = 0, moveY = 0;
    private float speed = 4.0f;
    private double lastX, lastY;
    public int ping;

    private BufferedImage currentSprite = Assets.diamondFront1;

    private Inventory inventory = new Inventory();

    public EntityPlayerSP() {
        this.entityID = 1;
        isDead = true;
        health = 20;
        maxHealth = 20;

        bounds.x = 24;
        bounds.y = 20;
        bounds.width = 15;
        bounds.height = 18;
    }

    @Override
    public void render(Graphics2D graphics) {
        graphics.setColor(Color.YELLOW);
        if(!isDead) graphics.drawImage(currentSprite, (int) ((renderX ) - Game.instance.camera.getXOffset()),(int) ((renderY  - Game.instance.camera.getYOffset())), (Game.instance.tileSize * Game.instance.scale), (Game.instance.tileSize * Game.instance.scale) ,null);

        for(Item item: inventory.getItems()){
            if(item instanceof CosmeticItem && item != null){
                if(((CosmeticItem) item).isEquipped()){
                    ((CosmeticItem) item).render(graphics,getDirection(),this);
                }
            }
        }

    }

    @Override
    public void tick() {
        Game.instance.camera.centerOnEntity(this);

        if(isDead)
            return;


        if(!Globals.isGuiOpen) {
            if (inputHandler.up || inputHandler.aUp) {
                setDirection(Direction.UP);
                moveY = -speed;
            }
            if (inputHandler.down || inputHandler.aDown) {
                setDirection(Direction.DOWN);
                moveY = speed;
            }
            if (inputHandler.left || inputHandler.aLeft) {
                setDirection(Direction.LEFT);
                moveX = -speed;
            }
            if (inputHandler.right || inputHandler.aRight) {
                setDirection(Direction.RIGHT);
                moveX = speed;
            }
        }
        double fixedSpeed = Math.sqrt(Math.abs(moveX) + Math.abs(moveY));

        if(fixedSpeed != 0)
        {
            moveY /= fixedSpeed;
            moveX /= fixedSpeed;
        }

        move();
        animate();

        moveX = 0;
        moveY = 0;

        x = renderX / (Game.instance.tileSize * Game.instance.scale);
        y = renderY / (Game.instance.tileSize * Game.instance.scale);

        sendPackets();

        lastX = x;
        lastY = y;

    }

    public void move()
    {
        moveY();
        moveX();
    }

    public void moveY()
    {
        if(moveY < 0)
        {
            int ty = (int) Math.floor(renderY + moveY + bounds.y) / (Game.instance.tileSize * Game.instance.scale);
            if(!collisionWithTile((int) Math.floor(renderX + bounds.x)/ (Game.instance.tileSize * Game.instance.scale), ty) &&
                    !collisionWithTile((int) Math.floor(renderX + bounds.x + bounds.width)/ (Game.instance.tileSize * Game.instance.scale), ty)
            && !collisionWithObject((int) Math.floor(renderX + bounds.x)/ (Game.instance.tileSize * Game.instance.scale), ty) &&
                    !collisionWithObject((int) Math.floor(renderX + bounds.x + bounds.width)/ (Game.instance.tileSize * Game.instance.scale), ty))
            {
                renderY += moveY;
            }
            else
            {
                renderY = ty * (Game.instance.tileSize * Game.instance.scale) + (Game.instance.tileSize * Game.instance.scale) - bounds.y;
            }
        }
        else if(moveY > 0) //this causes problems
        {
            int ty = (int) Math.floor(renderY + moveY + bounds.y + bounds.height) / (Game.instance.tileSize * Game.instance.scale);
            if (!collisionWithTile((int) Math.floor(renderX + bounds.x) / (Game.instance.tileSize * Game.instance.scale), ty) &&
                    !collisionWithTile((int) Math.floor(renderX + bounds.x + bounds.width) / (Game.instance.tileSize * Game.instance.scale), ty)
            &&!collisionWithObject((int) Math.floor(renderX + bounds.x) / (Game.instance.tileSize * Game.instance.scale), ty) &&
                    !collisionWithObject((int) Math.floor(renderX + bounds.x + bounds.width) / (Game.instance.tileSize * Game.instance.scale), ty))
            {
                renderY += moveY;
            }
            else
            {
                renderY = ty * (Game.instance.tileSize * Game.instance.scale) - bounds.y - bounds.height - 1;
            }
        }
    }

    public void moveX()
    {
        if(moveX > 0) //this causes problems
        {
            int tx = (int) Math.floor(renderX + moveX + bounds.x + bounds.width) / (Game.instance.tileSize * Game.instance.scale);
            if(!collisionWithTile(tx, (int)Math.floor(renderY + bounds.y) / (Game.instance.tileSize * Game.instance.scale)) &&
            !collisionWithTile(tx,(int)Math.floor(renderY + bounds.y + bounds.height) / (Game.instance.tileSize * Game.instance.scale))
            && !collisionWithObject(tx, (int)Math.floor(renderY + bounds.y) / (Game.instance.tileSize * Game.instance.scale)) &&
                    !collisionWithObject(tx,(int)Math.floor(renderY + bounds.y + bounds.height) / (Game.instance.tileSize * Game.instance.scale)))
            {
                renderX += moveX ;
            }
            else
            {
                renderX = tx * (Game.instance.tileSize * Game.instance.scale) - bounds.x - bounds.width - 1;
            }

        }
        else if(moveX < 0)
        {
            int tx = (int) Math.floor(renderX + moveX + bounds.x) / (Game.instance.tileSize * Game.instance.scale);
            if(!collisionWithTile(tx, (int)Math.floor(renderY + bounds.y) / (Game.instance.tileSize * Game.instance.scale)) &&
                    !collisionWithTile(tx,(int)Math.floor(renderY + bounds.y + bounds.height) / (Game.instance.tileSize * Game.instance.scale))
            && !collisionWithObject(tx, (int)Math.floor(renderY + bounds.y) / (Game.instance.tileSize * Game.instance.scale)) &&
                    !collisionWithObject(tx,(int)Math.floor(renderY + bounds.y + bounds.height) / (Game.instance.tileSize * Game.instance.scale)))
            {
                renderX += moveX;
            }
            else
            {
                renderX = tx * (Game.instance.tileSize * Game.instance.scale) + (Game.instance.tileSize * Game.instance.scale) - bounds.x;
            }
        }
    }

    boolean animSwitch;
    long lastTime;

    private void animate()
    {
        long now = System.currentTimeMillis() - lastTime;

        if(now > 600)
        {
            animSwitch = !animSwitch;
            lastTime = System.currentTimeMillis();
        }

        if(moveX == 0 && moveY == 0)
            return;

        switch (getDirection()){
            case LEFT:
                currentSprite = animSwitch ? Assets.diamondLeft2 : Assets.diamondLeft1;
                break;
            case RIGHT:
                currentSprite = animSwitch ? Assets.diamondRight2 : Assets.diamondRight1;
                break;
            case UP:
                currentSprite = animSwitch ? Assets.diamondBack2 : Assets.diamondBack1;
                break;
            case DOWN:
                currentSprite = animSwitch ? Assets.diamondFront2 : Assets.diamondFront1;
                break;
        }
    }

    public void sendMessage(String message)
    {
        ChatPacket packet = (ChatPacket) Game.instance.client.packetManager.getPacketById(HeaderStorage.instance.CHAT.getId());
        Packet.Value msg = Packet.Value.construct("message", message);

        packet.sendPacket(packet.constructPacket(msg));

        if(message == null || message.startsWith("/"))
        {
            return;
        }

        Wrapper.getChat().createUser(Game.instance.playerName, message, 6000L);
    }


    public Inventory getInventory() {
        return inventory;
    }

    public void setPosition(double x, double y)
    {
        renderX = x * (Game.instance.tileSize * Game.instance.scale);
        renderY = y * (Game.instance.tileSize * Game.instance.scale);
    }

    public void sendPackets()
    {
        if(x != lastX || y != lastY)
        {
            PositionPacket packet = (PositionPacket) Game.instance.client.packetManager.getPacketById(HeaderStorage.instance.POSITION.getId());
            packet.sendPacket(packet.constructPacket());
        }
    }

    public void interactDirect(int x, int y, String action) {
        for(Object object: Game.instance.theWorld.objectList)
        {

            if(x == object.getX() && y == object.getY() )
            {
                    if (Objects.equals(action, "")) {
                        action = object.getDefaultAction();
                    }

                    ObjectPacket packet = (ObjectPacket) Game.instance.client.packetManager.getPacketById(HeaderStorage.instance.OBJECT.getId());

                    Packet.Value mode = Packet.Value.construct("mode", 2);
                    Packet.Value objId = Packet.Value.construct("id", object.getId());
                    Packet.Value objX = Packet.Value.construct("x", object.getX());
                    Packet.Value objY = Packet.Value.construct("y", object.getY());
                    Packet.Value objAction = Packet.Value.construct("action", action);

                    packet.sendPacket(packet.constructPacket(mode, objId, objX, objY, objAction));
            }
        }
    }


    //TODO: fix shit code
    public void interact(int x, int y, String action)
    {
        int mouseX = (int) Math.floor(x + Game.instance.camera.getXOffset());
        int mouseY = (int) Math.floor(y + Game.instance.camera.getYOffset());

        for(Object object: Game.instance.theWorld.objectList)
        {
            int objectX = (int) Math.floor(object.getX() * (Game.instance.tileSize * Game.instance.scale));
            int objectY = (int) Math.floor(object.getY() * (Game.instance.tileSize * Game.instance.scale));

            int objectWidth = object.getX() * (Game.instance.tileSize * Game.instance.scale) + (Game.instance.tileSize * Game.instance.scale);
            int objectHeight = object.getY() * (Game.instance.tileSize * Game.instance.scale) + (Game.instance.tileSize * Game.instance.scale);

            if(mouseX >= objectX && mouseX <= objectWidth)
            {
                if(mouseY >= objectY && mouseY <= objectHeight)
                {
                    if (Objects.equals(action, "")) {
                        action = object.getDefaultAction();
                    }

                    ObjectPacket packet = (ObjectPacket) Game.instance.client.packetManager.getPacketById(HeaderStorage.instance.OBJECT.getId());

                    Packet.Value mode = Packet.Value.construct("mode", 2);
                    Packet.Value objId = Packet.Value.construct("id", object.getId());
                    Packet.Value objX = Packet.Value.construct("x", object.getX());
                    Packet.Value objY = Packet.Value.construct("y", object.getY());
                    Packet.Value objAction = Packet.Value.construct("action", action);

                    packet.sendPacket(packet.constructPacket(mode, objId, objX, objY, objAction));
                }
            }
        }
    }
}



