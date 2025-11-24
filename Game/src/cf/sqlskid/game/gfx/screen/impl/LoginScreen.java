package cf.sqlskid.game.gfx.screen.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.gfx.Fonts;
import cf.sqlskid.game.gfx.screen.Screen;
import cf.sqlskid.game.gfx.screen.component.impl.ButtonUI;
import cf.sqlskid.game.network.Client;
import cf.sqlskid.game.utils.Wrapper;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.impl.LoginPacket;
import me.hideri.ext.client.packet.impl.SignupPacket;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public class LoginScreen extends Screen {

    private int width = Game.instance.display.getFrame().getWidth(), height = Game.instance.display.getFrame().getHeight();

    private int userX = width / 2, userY = height / 2 - 50;
    private int passX = width / 2, passY = height / 2;
    private int selected = 0;

    private String username = "";
    private String password = "";
    private String status = "";

    private final ButtonUI registerButton = new ButtonUI(this,2,"Register",passX - 250, passY + 150, 200, 50);
    private final ButtonUI loginButton = new ButtonUI(this,1,"Login",passX, passY + 150, 200, 50);

    public LoginScreen(){
        componentList.add(loginButton);
        componentList.add(registerButton);
        Wrapper.getSoundManager().stopAllSoundtracks();
    }

    @Override
    public void actionPerformed(int actionID) {
        switch (actionID){
            case 1:
                login();
                break;
            case 2:
                register();
                break;
        }

        super.actionPerformed(actionID);
    }

    private void register() {
        if(username.replaceAll(" ", "").length() > 1 && password.replaceAll(" ", "").length() > 1)
        {Game.instance.client = new Client();
            status = Game.instance.client.status;
            Game.instance.playerName = username;
            Game.instance.client.username = username;
            Game.instance.client.password = password;
            Game.instance.client.registering = true;
            Game.instance.client.start();


            while (Game.instance.client.status.equals("Logging in...")){
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            status = Game.instance.client.status;

            System.out.println(status);

            if(status.equals("Successfully registered!"))
                Game.instance.currentScreen = new GameScreen();
        }
        else
        {
            status = "Please enter username and password.";
        }
    }

    @Override
    public void render(Graphics2D graphics) {
        graphics.setFont(Fonts.pixel);

        graphics.setColor(Color.BLACK);
        graphics.fillRect(0, 0, width, height);



        graphics.setColor(Color.WHITE);
        graphics.drawString("rpgtest", width / 2 -50, height /2 - 200);
        renderUserTextBox(graphics, userX, userY);
        renderPassTextBox(graphics, passX, passY);

        graphics.drawString(status, width / 2 -50, height / 2 + 50);
        super.render(graphics);
    }

    @Override
    public void tick() {

    }

    @Override
    public void keyTyped(KeyEvent event) {
        super.keyTyped(event);
        if (event.getKeyChar() == KeyEvent.VK_ENTER) {
            login();
            return;
        }

        if (selected == 1) {
            if (event.getKeyChar() == KeyEvent.VK_BACK_SPACE) {
                if (username.length() > 0)
                    username = username.substring(0, username.length() - 1);
                return;
            }

            username += event.getKeyChar();
        }
        if (selected == 2) {
            if (event.getKeyChar() == KeyEvent.VK_BACK_SPACE) {
                if (password.length() > 0)
                    password = password.substring(0, password.length() - 1);
                return;
            }

            password += event.getKeyChar();
        }
    }

    @Override
    public void mouseClicked(MouseEvent event) {
        super.mouseClicked(event);
        if (event.getX() > userX - 25 && event.getX() <= userX + 400
                && event.getY() > userY - 25 && event.getY() <= userY + 40) {
            selected = 1;
        }
        if (event.getX() > passX - 25&& event.getX() <= passX + 400
                && event.getY() > passY - 25&& event.getY() <= passY + 40) {
            selected = 2;
        }
    }

    private void renderUserTextBox(Graphics2D g, int x, int y) {
        g.setColor(Color.white);
        g.setFont(Fonts.pixel);

        g.drawString("Username:", x - (g.getFontMetrics().stringWidth("Username:") + 10), y);

        g.drawString(username, x, y);
    }

    private void renderPassTextBox(Graphics2D g, int x, int y) {
        g.setColor(Color.white);
        g.setFont(Fonts.pixel);

        g.drawString("Password:", x - (g.getFontMetrics().stringWidth("Password:") + 10), y);


        StringBuilder a = new StringBuilder();
        for(int i = 0; i<password.length(); i++){
            a.append("*");
        }

        g.drawString(a.toString(), x, y);
    }

    private void login() {

        if(username.replaceAll(" ", "").length() > 1 && password.replaceAll(" ", "").length() > 1)
            {Game.instance.client = new Client();
            status = Game.instance.client.status;
            Game.instance.playerName = username;
            Game.instance.client.username = username;
            Game.instance.client.password = password;
                Game.instance.client.registering = false;
            Game.instance.client.start();
            while (Game.instance.client.status.equals("Logging in...")){
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            status = Game.instance.client.status;

            System.out.println(status);

            if(status.equals("Logged in!"))
                Game.instance.currentScreen = new GameScreen();
        }
        else
        {
            status = "Please enter username and password.";
        }

    }

}
