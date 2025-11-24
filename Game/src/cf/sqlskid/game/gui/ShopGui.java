package cf.sqlskid.game.gui;

import cf.sqlskid.game.Game;
import cf.sqlskid.game.entity.Entity;
import cf.sqlskid.game.gfx.Fonts;
import cf.sqlskid.game.gfx.screen.impl.GameScreen;
import cf.sqlskid.game.item.Item;
import cf.sqlskid.game.item.Items;
import cf.sqlskid.game.shop.ShopItem;
import cf.sqlskid.game.utils.Wrapper;
import me.hideri.ext.client.packet.HeaderStorage;
import me.hideri.ext.client.packet.Packet;
import me.hideri.ext.client.packet.impl.InteractPacket;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ShopGui extends Gui {

    ShopItem selectedItem = null;

    public int id;
    public List<ShopItem> itemsForSale = new ArrayList<>();

    @Override
    public void render(Graphics2D graphics)
    {
        super.render(graphics);

        graphics.setColor(Color.WHITE);
        drawItems(graphics);
    }

   /* public void drawBuyButton(Graphics2D graphics, int x, int y)
    {
        graphics.setColor(Color.WHITE);
        graphics.drawRect(x, y, 32, 32);

        graphics.setFont(Fonts.pixel);
        graphics.setColor(Color.GREEN);
        graphics.drawString("B", x + 9, y + 26);
    }

    public void drawSellButton(Graphics2D graphics, int x, int y)
    {
        graphics.setColor(Color.WHITE);
        graphics.drawRect(x, y, 32, 32);

        graphics.setFont(Fonts.pixel);
        graphics.setColor(Color.RED);
        graphics.drawString("S", x + 9, y + 26);
    }*/

    public void drawItems(Graphics2D graphics)
    {
        int counter = 1;

        for(ShopItem shopItem: itemsForSale)
        {
            drawItem(shopItem, graphics, x + 30, y + (50 * counter));
           // drawBuyButton(graphics, x + 460, y + 32);
           // drawSellButton(graphics, x + 500, y + 32);
            counter++;
        }

        counter = 1;


        for(ShopItem shopItem: itemsForSale)
        {
            int iX = x + 30;
            int iY = y + (50 * counter) - 16;
            int iWidth = 490;
            int iHeight = 32;



            if(mouseInRect(iX, iY, iWidth, iHeight))
            {
                selectedItem = shopItem;
                return;
            }
            else
            {
                selectedItem = null;
            }
            counter++;

        }
    }

    private boolean mouseInRect(int x, int y, int width, int height) {
        return Wrapper.getInputHandler().mouseX >= x && Wrapper.getInputHandler().mouseX <= x + width
                && Wrapper.getInputHandler().mouseY >= y && Wrapper.getInputHandler().mouseY <= y + height;
    }

    public void drawItem(ShopItem item, Graphics2D graphics, int x, int y)
    {
        if(selectedItem != null && selectedItem.equals(item))
        {
            graphics.setColor(new Color(255, 255, 255, 100));
            graphics.fillRect(x, y - 16, 490, 32);
        }

        graphics.setColor(Color.WHITE);
        graphics.drawImage(Items.getItemById(item.itemID).getSprite(), x, y- 16, 32, 32, null);

        graphics.setFont(Fonts.pixelSmall);
        graphics.drawString(Items.getItemById(item.itemID).getName(), x + 32, y + 8);

        graphics.setColor(Color.YELLOW);
        graphics.drawString( "B: "+ item.buyPrice + " coins", x + 230, y );
        graphics.drawString( "S: "+ item.sellPrice + " coins", x + 230, y + 16);
    }


    @Override
    public void mouseClicked(MouseEvent event)
    {
        super.mouseClicked(event);

        if(selectedItem != null && event.getButton() == MouseEvent.BUTTON3){
            if(Game.instance.currentScreen instanceof GameScreen)
                ((GameScreen) Game.instance.currentScreen).actionUI.open(selectedItem, event.getX(), event.getY());
        }

        /*if(mouseX >= x + 460 && mouseX <= x + 460 + 32){
            if(mouseY >= y + 32 && mouseY <= y + 32 + 32){
                InteractPacket buyPacket = (InteractPacket) Game.instance.client.packetManager.getPacketById(HeaderStorage.instance.INTERACT.getId());
                if(buyPacket != null)
                {
                    Packet.Value id = Packet.Value.construct("id", InteractPacket.GUI_INTERACTION);
                    Packet.Value guiType = Packet.Value.construct("gui", "SHOP");
                    Packet.Value itemID = Packet.Value.construct("itemID", selectedItem);
                    Packet.Value action = Packet.Value.construct("action", "Buy");

                }
            }
        }

        if(mouseX >= x + 500 && mouseX <= x + 500 + 32){
            if(mouseY >= y + 32 && mouseY <= y + 32 + 32){
                System.out.println("Sell");
            }
        }*/
    }

}
