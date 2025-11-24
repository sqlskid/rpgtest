package cf.sqlskid.game.utils;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.chat.Chat;
import cf.sqlskid.game.entity.impl.EntityPlayerSP;
import cf.sqlskid.game.gfx.screen.Screen;
import cf.sqlskid.game.inventory.Inventory;
import cf.sqlskid.game.listener.InputHandler;
import cf.sqlskid.game.network.Client;
import cf.sqlskid.game.sfx.SoundManager;
import cf.sqlskid.game.world.World;

public class Wrapper {

    public static EntityPlayerSP getPlayer(){
        return Game.instance.thePlayer;
    }

    public static World getWorld(){
        return Game.instance.theWorld;
    }

    public static Chat getChat(){
        return Game.instance.chat;
    }

    public static Inventory getInventory(){
        return Game.instance.thePlayer.getInventory();
    }

    public static InputHandler getInputHandler(){
        return Game.instance.inputHandler;
    }

    public static Client getClient(){return Game.instance.client;}

    public static Screen getScreen(){
        return Game.instance.currentScreen;
    }

    public static SoundManager getSoundManager(){return Game.instance.soundManager;}

}
