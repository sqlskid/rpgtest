package cf.sqlskid.game.gfx.screen.component.impl;

import cf.sqlskid.game.gfx.Fonts;
import cf.sqlskid.game.gfx.screen.Screen;
import cf.sqlskid.game.gfx.screen.component.Component;
import cf.sqlskid.game.gui.Gui;

import java.awt.*;
import java.awt.event.KeyEvent;

public class ButtonUI extends Component {

    private String text;

    public Color textColor = new Color(255,255,255);
    public Color rectColor = new Color(20, 20, 20);
    public Font font;

    public ButtonUI(Screen screen,int id, String text, int x, int y, int width, int height) {
        super(screen,id, x, y, width, height);
        this.text = text;
    }

    public ButtonUI(Gui gui, int id, String text, int x, int y, int width, int height) {
        super(gui,id, x, y, width, height);
        this.text = text;
    }

    @Override
    public void render(Graphics2D graphics) {
        graphics.setFont(font);
        graphics.setColor(rectColor);
        graphics.fillRect(x,y,width,height);

        graphics.setColor(textColor);
        graphics.drawString(text,x + ((width/2)) - (graphics.getFontMetrics().stringWidth(text) /2),y+ (height/2));
    }

    @Override
    public void clicked() {
        if(isHoveredOver()){
            if(screen != null)
                screen.actionPerformed(this.id);

            if(gui != null)
                gui.actionPerformed(this.id);

        }
    }

    @Override
    public void keyTyped(KeyEvent event) {

    }

    public String getText() {
        return text;
    }

    public void setText(String i){
        this.text = i;
    }

    public void setFont(Font font) {
        this.font = font;
    }
}
