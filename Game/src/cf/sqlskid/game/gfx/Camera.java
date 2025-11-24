package cf.sqlskid.game.gfx;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.entity.Entity;
import cf.sqlskid.game.entity.EntityLiving;

public class Camera {
    private Game game;
    private float xOffset, yOffset;

    public Camera(Game game, float xOffset, float yOffset){
        this.game = game;
        this.xOffset = xOffset;
        this.yOffset = yOffset;
    }

    public void centerOnEntity(EntityLiving e){
        xOffset = (float) (e.renderX - (game.width * game.scale) / 2 + (game.tileSize * game.scale) / 2);
        yOffset = (float) (e.renderY - (game.height * game.scale) / 2 + (game.tileSize * game.scale) / 2);
    }

    public void move(float xAmt, float yAmt){
        xOffset += xAmt;
        yOffset += yAmt;
    }

    public float getXOffset() {
        return xOffset;
    }

    public void setXOffset(float xOffset) {
        this.xOffset = xOffset;
    }

    public float getYOffset() {
        return yOffset;
    }

    public void setYOffset(float yOffset) {
        this.yOffset = yOffset;
    }
}
