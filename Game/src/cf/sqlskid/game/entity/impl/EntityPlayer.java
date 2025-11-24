package cf.sqlskid.game.entity.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.entity.Direction;
import cf.sqlskid.game.entity.EntityLiving;
import cf.sqlskid.game.gfx.Assets;
import cf.sqlskid.game.gfx.Fonts;
import cf.sqlskid.game.item.cosmetic.CosmeticItem;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class EntityPlayer extends EntityLiving {

    public String name;

    private BufferedImage currentSprite;

    public List<CosmeticItem> equippedCosmeticItems = new ArrayList<>();

    public Direction direction;

    public EntityPlayer(String name)
    {
        this.entityID = 2;
        this.name = name;
        this.direction = Direction.DOWN;
    }

    @Override
    public void render(Graphics2D graphics) {

        graphics.setColor(Color.YELLOW);
        if(name.equals("sqlskid") || name.equals("Hideri")){
            graphics.setColor(Color.red);
        }
        graphics.setFont(Fonts.pixelSmall);
        graphics.drawString(name, (int) (x * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()),(int) (y * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getYOffset() - 10));
        graphics.drawImage(currentSprite, (int) (x * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getXOffset()),(int) (y * (Game.instance.tileSize * Game.instance.scale)- Game.instance.camera.getYOffset()), (Game.instance.tileSize * Game.instance.scale), (Game.instance.tileSize * Game.instance.scale) ,null);

        for(CosmeticItem cosmeticItem: equippedCosmeticItems){
            cosmeticItem.render(graphics,direction,this);
        }

    }

    double lastX, lastY;

    @Override
    public void tick() {
        if(lastX != x || lastY != y){
            animate();
        }

        lastX = x;
        lastY = y;
    }

    long lastTime;
    boolean animSwitch;

    private void animate(){
        long now = System.currentTimeMillis() - lastTime;

        if(now > 600){
            animSwitch = !animSwitch;
            lastTime = System.currentTimeMillis();
        }

        if(x < lastX){
            currentSprite = animSwitch ? Assets.diamondLeft2 : Assets.diamondLeft1;
            direction = Direction.LEFT;
        }
        if(x > lastX){
            currentSprite = animSwitch ? Assets.diamondRight2 : Assets.diamondRight1;
            direction = Direction.RIGHT;
        }
        if(y < lastY){
            currentSprite = animSwitch ? Assets.diamondBack2 : Assets.diamondBack1;
            direction = Direction.UP;
        }
        if(y > lastY){
            currentSprite = animSwitch ? Assets.diamondFront2 : Assets.diamondFront1;
            direction = Direction.DOWN;
        }
    }

}
