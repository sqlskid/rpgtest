package cf.sqlskid.worldeditor.gfx;

import cf.sqlskid.worldeditor.WorldEditor;

public class Camera {

    private WorldEditor worldEditor;
    private float xOffset, yOffset;

    public Camera(WorldEditor worldEditor, float xOffset, float yOffset){
        this.worldEditor = worldEditor;
        this.xOffset = xOffset;
        this.yOffset = yOffset;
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
