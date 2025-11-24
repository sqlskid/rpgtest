package cf.sqlskid.game.sfx;

import java.util.ArrayList;
import java.util.List;

public class SoundManager {

    public List<Sound> soundList = new ArrayList<>();

    public SoundManager(){
        this.soundList.add(new Sound("soundtrack.title", "assets/soundtrack/title.wav"));
    }

    public void stopAllSoundtracks(){
        for(Sound sound: soundList){
            if(sound.name.contains("soundtrack")){
                sound.stop();
            }
        }
    }

    public Sound getSoundByName(String text){
        for(Sound sound: soundList){
            if(sound.name.equals(text)){
                return sound;
            }
        }
        return null;
    }

    public List<Sound> getSoundList() {
        return soundList;
    }
}
