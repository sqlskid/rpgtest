package cf.sqlskid.game.gfx.screen.impl;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.entity.Entity;
import cf.sqlskid.game.gfx.Assets;
import cf.sqlskid.game.gfx.Fonts;
import cf.sqlskid.game.gfx.screen.Screen;
import cf.sqlskid.game.gfx.screen.component.impl.ActionUI;
import cf.sqlskid.game.gfx.screen.component.impl.HudButtonUI;
import cf.sqlskid.game.gui.Gui;
import cf.sqlskid.game.gui.SettingsGui;
import cf.sqlskid.game.item.Item;
import cf.sqlskid.game.item.cosmetic.CosmeticItem;
import cf.sqlskid.game.listener.InputHandler;
import cf.sqlskid.game.object.Object;
import cf.sqlskid.game.utils.Globals;
import cf.sqlskid.game.utils.RenderUtils;
import cf.sqlskid.game.utils.Wrapper;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.text.DecimalFormat;

public class GameScreen extends Screen {

    public static final String[] compact = new String[]{"k", "m", "b", "t", "qd", "qt"};
    private int rectX = (Game.instance.width * Game.instance.scale - 100) - 200;
    private final int rectY = 70;
    private final int rectWidth = 275;
    private final int rectHeight = 250;
    private final HudButtonUI inventoryButton = new HudButtonUI(this, "Inventory", Assets.inventoryIcon, 1, Game.instance.display.getFrame().getWidth() - 80, 0, 64, 64);
    private final HudButtonUI statsbutton = new HudButtonUI(this, "Statistics", Assets.statsIcon, 2, Game.instance.display.getFrame().getWidth() - 208, 0, 64, 64);
    private final HudButtonUI logoutButton = new HudButtonUI(this, "Logout", Assets.logoutIcon, 99, Game.instance.display.getFrame().getWidth() - 144, 0, 64, 64);
    private final HudButtonUI settingsButton = new HudButtonUI(this, "Settings", Assets.settingsIcon, 3, Game.instance.display.getFrame().getWidth() - 272, 0, 64, 64);
    public final ActionUI actionUI = new ActionUI(this, 0, 0, 0, 200, 400);
    public Gui openedGui = null;
    private int selectedTab = 0;
    private Item currentItemHoveredOver = null;
    private Object currentObject = null;
    private Entity currentEntity = null;

    public GameScreen() {
        componentList.add(inventoryButton);
        componentList.add(logoutButton);
        componentList.add(statsbutton);
        componentList.add(actionUI);
        componentList.add(settingsButton);
    }

    public static String compactNumber(long number) {
        if (Math.abs(number) < 1000) {
            return String.valueOf(number);
        }

        String numString = String.valueOf(number);
        String mainNums = numString.substring(0, numString.length() - 3);

        int charIndex = 0;

        while (mainNums.length() >= 4) {
            mainNums = String.valueOf(mainNums).substring(0, mainNums.length() - 3);
            charIndex++;
        }

        String decimal = numString.substring(mainNums.length(), mainNums.length() + 1);

        boolean returnDecimal = !decimal.equals("0");

        return mainNums + (returnDecimal ? "." + decimal : "") + compact[charIndex];
    }

    @Override
    public void render(Graphics2D graphics) {
        if (Game.instance.theWorld == null)
            return;
        rectX = (Game.instance.width * Game.instance.scale - 100) - 200;
        logoutButton.setX(Game.instance.display.getFrame().getWidth() - 80);
        statsbutton.setX(Game.instance.display.getFrame().getWidth() - 208);
        inventoryButton.setX(Game.instance.display.getFrame().getWidth() - 144);
        settingsButton.setX(Game.instance.display.getFrame().getWidth() - 272);

        Game.instance.theWorld.render(graphics);
        renderHud(graphics);
        renderInventory(graphics);
        renderChat(graphics);
        objectOverlay(graphics);
        entityOverlay(graphics);

        if(openedGui != null && Globals.isGuiOpen)
        {
            openedGui.render(graphics);
        }

        super.render(graphics);
    }

    @Override
    public void tick() {
        if (Game.instance.theWorld == null)
            return;

        if(!Wrapper.getSoundManager().getSoundByName("soundtrack.title").isPlaying && Globals.music)
        {
            Wrapper.getSoundManager().getSoundByName("soundtrack.title").loop();
        }

        //Just to be sure!
        if(openedGui != null && !Globals.isGuiOpen)
            Globals.isGuiOpen = true;

        if(openedGui == null && Globals.isGuiOpen)
            Globals.isGuiOpen = false;

        if (Game.instance.inputHandler.chat && !Globals.isGuiOpen)
            Game.instance.chatOpened = true;

        Game.instance.theWorld.tick();

        if(openedGui != null && Globals.isGuiOpen)
        {
            openedGui.tick();
        }
    }

    @Override
    public void keyTyped(KeyEvent event) {
        super.keyTyped(event);
        if (Game.instance.chatOpened) {

            if (event.getKeyChar() == KeyEvent.VK_ENTER) {

                if(Game.instance.chatString == null)
                    return;

                Game.instance.thePlayer.sendMessage(Game.instance.chatString);
                Game.instance.chatString = "";
                Game.instance.chatOpened = false;
                return;
            }

            if (event.getKeyChar() == KeyEvent.VK_BACK_SPACE) {
                if (Game.instance.chatString.length() > 0)
                    Game.instance.chatString = Game.instance.chatString.substring(0, Game.instance.chatString.length() - 1);
                return;
            }

            Game.instance.chatString += event.getKeyChar();
        }
    }

    @Override
    public void mouseMoved(MouseEvent event) {
        super.mouseMoved(event);
        if(openedGui != null && Globals.isGuiOpen)
        {
            openedGui.mouseMoved(event);
            return;
        }
    }



    @Override
    public void mouseClicked(MouseEvent event) {
        super.mouseClicked(event);


        if (actionUI.show)
            return;

        if(openedGui != null && Globals.isGuiOpen)
        {
            openedGui.mouseClicked(event);
            if(openedGui.closeClickAction(event.getX(), event.getY())){
                openedGui = null;
                Globals.isGuiOpen = false;
            }
            return;
        }

        if (!inventoryButton.isHoveredOver() && !logoutButton.isHoveredOver() && !statsbutton.isHoveredOver() && !mouseInRect(rectX, rectY, rectWidth, rectHeight))
            selectedTab = 0;


     /*   if (event.getButton() == MouseEvent.BUTTON1 && currentItemHoveredOver != null && mouseInRect(rectX, rectY, rectWidth, rectHeight) && selectedTab == 1 && currentItemHoveredOver instanceof CosmeticItem) {
            ((CosmeticItem) currentItemHoveredOver).equipToggle();
            CosmeticPacket packet = (CosmeticPacket) Game.instance.client.packetManager.getPacketById(HeaderStorage.instance.COSMETIC.getId());
            Packet.Value action = Packet.Value.construct("action", ((CosmeticItem) currentItemHoveredOver).isEquipped() ? "equip" : "unequip");
            Packet.Value item = Packet.Value.construct("item", currentItemHoveredOver.getId());
            try {
                packet.sendPacket(packet.constructPacket(action, item));
            } catch (PacketWriteException e) {
                e.printStackTrace();
            }
        }*/
        if (event.getButton() == MouseEvent.BUTTON3 && currentItemHoveredOver != null && mouseInRect(rectX, rectY, rectWidth, rectHeight) && selectedTab == 1)
        {
            actionUI.open(currentItemHoveredOver, Wrapper.getInputHandler().mouseX, Wrapper.getInputHandler().mouseY);
            currentItemHoveredOver = null;
            return;
            //Wrapper.getInventory().dropItem(currentItemHoveredOver.getId(), 1);
        }

        if (mouseInRect(rectX, rectY, rectWidth, rectHeight) || mouseInRect(0, 0, Game.instance.width * Game.instance.scale, 64))
            return;

        if (Game.instance.thePlayer != null && Game.instance.theWorld != null && event.getButton() == MouseEvent.BUTTON1) {
            Game.instance.thePlayer.interact(event.getX(), event.getY(), "");
            return;
        }

        if (event.getButton() == MouseEvent.BUTTON3 && currentEntity != null) {
            actionUI.open(currentEntity, Wrapper.getInputHandler().mouseX, Wrapper.getInputHandler().mouseY);
            currentEntity = null;
            return;
        }

        if (event.getButton() == MouseEvent.BUTTON3 && currentObject != null) {
            actionUI.open(currentObject, Wrapper.getInputHandler().mouseX, Wrapper.getInputHandler().mouseY);
            currentObject = null;
            return;
        }

        currentItemHoveredOver = null;
        currentObject = null;
        currentEntity = null;
        actionUI.close();
    }

    @Override
    public void actionPerformed(int id) {
        super.actionPerformed(id);
        switch (id) {
            case 1:
                selectedTab = 1;
                break;
            case 2:
                selectedTab = 2;
                break;
            case 3:
                openedGui = new SettingsGui();
                break;
            case 99:
                Game.instance.client.disconnect();

                if (Game.instance.currentScreen instanceof GameScreen)
                    Game.instance.currentScreen = new LoginScreen();
                break;
        }
    }

    private void renderHud(Graphics2D graphics) {
        graphics.setColor(new Color(0, 0, 0, 50));
        graphics.fillRect(0, 0, Game.instance.width * Game.instance.scale, 64);

        graphics.setColor(Color.YELLOW);
        graphics.setFont(Fonts.pixelSmall);

        DecimalFormat dfrmt = new DecimalFormat("#.##");

        if(Globals.showPos) {
            graphics.drawString("X: " + dfrmt.format(Game.instance.thePlayer.x), 120, 15);
            graphics.drawString("Y: " + dfrmt.format(Game.instance.thePlayer.y), 120, 35);
        }

        graphics.drawString("HP: " + Game.instance.thePlayer.health, 5, 35);
        graphics.drawString("Ping: " + Game.instance.thePlayer.ping + "ms", 5, 55);
        if (Game.instance.playerName.equals("sqlskid") || Game.instance.playerName.equals("Hideri")) {
            graphics.setColor(Color.red);
        }
        graphics.drawString(Game.instance.playerName, 5, 15);


        graphics.setColor(Color.WHITE);

        if (Game.instance.chatString != null && Game.instance.chatOpened)
            graphics.drawString("> " + Game.instance.chatString, 5, 80);

    }

    public void objectOverlay(Graphics2D graphics) {
        for (Object o : Wrapper.getWorld().objectList) {
            if (Wrapper.getInputHandler().mouseX + Game.instance.camera.getXOffset() > o.getX() * (Game.instance.tileSize * Game.instance.scale) && Wrapper.getInputHandler().mouseX + Game.instance.camera.getXOffset() <= o.getX() * (Game.instance.tileSize * Game.instance.scale) + (Game.instance.tileSize * Game.instance.scale)
                    && Wrapper.getInputHandler().mouseY + Game.instance.camera.getYOffset() > o.getY() * (Game.instance.tileSize * Game.instance.scale) && Wrapper.getInputHandler().mouseY + Game.instance.camera.getYOffset() <= o.getY() * (Game.instance.tileSize * Game.instance.scale) + (Game.instance.tileSize * Game.instance.scale)) {
                if (mouseInRect(rectX, rectY, rectWidth, rectHeight) || mouseInRect(0, 0, Game.instance.width * Game.instance.scale, 64))
                    return;

                if(o.getAvailableActions().size() > 0)
                    RenderUtils.renderToolTip(graphics, o.getDefaultAction() + " " + o.getName(), Wrapper.getInputHandler().mouseX, Wrapper.getInputHandler().mouseY + 15);

                currentObject = o;
                return;
            }else{
                currentObject = null;
            }
        }
    }

    public void entityOverlay(Graphics2D graphics){
        for(Entity e: Wrapper.getWorld().entityList){
            if (Wrapper.getInputHandler().mouseX + Game.instance.camera.getXOffset() > e.x * (Game.instance.tileSize * Game.instance.scale) && Wrapper.getInputHandler().mouseX + Game.instance.camera.getXOffset() <= e.x * (Game.instance.tileSize * Game.instance.scale) + (Game.instance.tileSize * Game.instance.scale)
                    && Wrapper.getInputHandler().mouseY + Game.instance.camera.getYOffset() > e.y * (Game.instance.tileSize * Game.instance.scale) && Wrapper.getInputHandler().mouseY + Game.instance.camera.getYOffset() <= e.y * (Game.instance.tileSize * Game.instance.scale) + (Game.instance.tileSize * Game.instance.scale)) {
                if (mouseInRect(rectX, rectY, rectWidth, rectHeight) || mouseInRect(0, 0, Game.instance.width * Game.instance.scale, 64))
                    return;
                currentEntity = e;
                return;
            }else {
                currentEntity = null;
            }
        }
    }


    public void renderInventory(Graphics2D graphics) {
        graphics.setFont(Fonts.pixelSmall);
        graphics.setColor(new Color(0, 0, 0, 150));
        int counter = 1;
        int actualCounter = 1;
        int y = 0;

        if (inventoryButton.isHoveredOver() || selectedTab == 1) {
            graphics.fillRect(rectX, rectY, rectWidth, rectHeight);
            graphics.setColor(Color.white);

            for (Item item : Wrapper.getInventory().getItems()) {
                if (actualCounter % 5 == 0) {
                    counter = 1;
                    y += 64;
                }

                int itemLocX = rectX + (64 * counter) - 60;
                int itemLocY = 60 + 20 + y;


                graphics.drawImage(item.getSprite(), itemLocX, itemLocY, 64, 64, null);
                if (item.isStackable())
                    graphics.drawString(compactNumber(item.getAmount()), itemLocX, itemLocY + 24);

                if (item instanceof CosmeticItem) {
                    if (((CosmeticItem) item).isEquipped()) {
                        graphics.drawString("Eq.", itemLocX + 3, itemLocY + 50);
                    }
                }

                counter++;
                actualCounter++;

            }

            counter = 1;
            actualCounter = 1;
            y = 0;

            /*
            * TODO: Make this more optimized, using two for loops isn't very efficient.
            * Just a quick fix.
            * */
            for (Item item : Wrapper.getInventory().getItems()) {
                if (actualCounter % 5 == 0) {
                    counter = 1;
                    y += 64;
                }

                int itemLocX = rectX + (64 * counter) - 60;
                int itemLocY = 60 + 20 + y;

                counter++;
                actualCounter++;

                if (mouseInRect(itemLocX, itemLocY, 64, 64)) {
                    RenderUtils.renderToolTip(graphics, item.getName(), Wrapper.getInputHandler().mouseX, Wrapper.getInputHandler().mouseY + 15);
                    currentItemHoveredOver = item;
                    return;
                }
                else {
                    currentItemHoveredOver = null;
                }
            }
        }
    }

    private boolean mouseInRect(int x, int y, int width, int height) {
        return Wrapper.getInputHandler().mouseX >= x && Wrapper.getInputHandler().mouseX <= x + width
                && Wrapper.getInputHandler().mouseY >= y && Wrapper.getInputHandler().mouseY <= y + height;
    }

    public void renderChat(Graphics2D graphics) {

        graphics.setFont(Fonts.pixelSmall);
        graphics.setColor(Color.white);

        if (Wrapper.getChat().getMessages().isEmpty()) {
            return;
        }

        int counter = 1;
        long[] minmax = Wrapper.getChat().getMinMax();
        for (long i = minmax[0]; i <= minmax[1]; i++) {

            Wrapper.getChat().draw(graphics, 5, 90 + (counter * 15), Fonts.pixelSmall, Color.WHITE, i);
            counter++;
        }
    }
}
