package cf.sqlskid.game.gfx.screen.component.impl;

import cf.sqlskid.game.gfx.screen.Screen;
import cf.sqlskid.game.gfx.screen.component.Component;
import cf.sqlskid.game.utils.RenderUtils;
import cf.sqlskid.game.utils.Wrapper;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

public class HudButtonUI extends Component {

    private final BufferedImage image;
    private final String text;

    public HudButtonUI(Screen screen,String text, BufferedImage image, int id, int x, int y, int width, int height) {
        super(screen, id, x, y, width, height);
        this.image = image;
        this.text = text;
    }

    @Override
    public void render(Graphics2D graphics) {
        graphics.drawImage(image, x, y,width,height, null);

        if (isHoveredOver()) {
            RenderUtils.renderToolTip(graphics,text, Wrapper.getInputHandler().mouseX, Wrapper.getInputHandler().mouseY + 20);
        }
    }

    @Override
    public void clicked() {
        if(isHoveredOver()){
            screen.actionPerformed(this.id);
        }
    }

    @Override
    public void keyTyped(KeyEvent event) {

    }

    public void setX(int i) {
        this.x = i;
    }

    public void setY(int i)
    {
        this.y = i;
    }
}
