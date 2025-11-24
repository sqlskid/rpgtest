package cf.sqlskid.game.gui;

import cf.sqlskid.game.gfx.Fonts;
import cf.sqlskid.game.gfx.screen.component.impl.ButtonUI;
import cf.sqlskid.game.gfx.screen.component.impl.HudButtonUI;
import cf.sqlskid.game.utils.Globals;
import cf.sqlskid.game.utils.Wrapper;

import java.awt.*;

public class SettingsGui extends Gui{

    public ButtonUI music = new ButtonUI(this, 1, "Music: On", x + 30, y + 30, 150, 30);
    public ButtonUI showPos = new ButtonUI(this, 2, "Show Pos: On", x + 190, y + 30, 150, 30);

    public SettingsGui(){
        componentList.add(music);
        componentList.add(showPos);
    }

    @Override
    public void render(Graphics2D graphics)
    {
        graphics.setFont(Fonts.pixelSmall);
        super.render(graphics);

        graphics.setColor(Color.WHITE);
    }

    @Override
    public void actionPerformed(int actionID) {
        switch (actionID){
            case 1:
                if(music.getText().equals("Music: On")){
                    Globals.music = false;
                    Wrapper.getSoundManager().stopAllSoundtracks();
                    music.setText("Music: Off");
                }
                else if(music.getText().equals("Music: Off")){
                    Globals.music = true;
                    music.setText("Music: On");
                }
                break;
            case 2:
                if(showPos.getText().equals("Show Pos: On")){
                    Globals.showPos = false;
                    showPos.setText("Show Pos: Off");
                }
                else if(showPos.getText().equals("Show Pos: Off")){
                    Globals.showPos = true;
                    showPos.setText("Show Pos: On");
                }
                break;
        }
    }
}
