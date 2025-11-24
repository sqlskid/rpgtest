package cf.sqlskid.game.gfx.screen.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.gfx.Display;
import cf.sqlskid.game.gfx.Fonts;
import cf.sqlskid.game.gfx.screen.Screen;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public class SettingsScreen extends Screen {

    private int width, height;

    private int selected = 0;


    public SettingsScreen()
    {
        width = Game.instance.display.getFrame().getWidth();
        height = Game.instance.display.getFrame().getHeight();
    }

    @Override
    public void render(Graphics2D graphics) {
        graphics.setFont(Fonts.pixel);

        graphics.setColor(Color.BLACK);
        graphics.fillRect(0,0,width,height);

        graphics.setColor(Color.GREEN);
        graphics.drawString("Settings",width / 2 - 50 ,height / 2 - 80);

        if(selected == 0)
            graphics.setColor(Color.YELLOW);
        else
            graphics.setColor(Color.WHITE);

        graphics.drawString("Scaling: " + Game.instance.scale + "x", width / 2 - 50, height / 2 - 40);

        if(selected == 1)
            graphics.setColor(Color.YELLOW);
        else
            graphics.setColor(Color.WHITE);
        graphics.drawString("WIP", width / 2 - 50, height / 2 - 20);

        if(selected == 2)
            graphics.setColor(Color.YELLOW);
        else
            graphics.setColor(Color.WHITE);
        graphics.drawString("Back", width / 2 - 50, height / 2 - 0);

    }

    long lastTime = System.currentTimeMillis(), now;

    @Override
    public void tick() {

        now = System.currentTimeMillis();

        if(Game.instance.inputHandler.down && now - lastTime >= 500){
            selected++;
            if(selected > 2)
                selected = 0;


            lastTime = now;
        }

        if(Game.instance.inputHandler.up && now - lastTime >= 500){
            selected--;
            if(selected < 0)
                selected = 2;
            lastTime = now;
        }

        if(Game.instance.inputHandler.enter && now - lastTime >= 500){
            switch (selected){
                case 2:
                    Game.instance.currentScreen = new MenuScreen();
                    break;
            }
            lastTime = now;
        }

        if(Game.instance.inputHandler.left && now - lastTime >= 500){
            Game.instance.scale--;
            if(Game.instance.scale < 1)
                Game.instance.scale = 1;
            Game.instance.reloadDisplay();
            lastTime = now;
        }
        if(Game.instance.inputHandler.right && now - lastTime >= 500){
            Game.instance.scale++;
            if(Game.instance.scale > 3)
                Game.instance.scale = 3;
            Game.instance.reloadDisplay();
            lastTime = now;
        }
    }

    @Override
    public void keyTyped(KeyEvent event) {

    }

    @Override
    public void mouseClicked(MouseEvent event) {

    }
}
