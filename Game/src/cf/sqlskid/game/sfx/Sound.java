package cf.sqlskid.game.sfx;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class Sound {

    private Clip clip;

    public String name;
    public String path;

    public boolean isPlaying = false;

    public Sound(String name, String path)
    {
        this.name = name;
        this.path = path;
        openFile(path);
    }

    public void openFile(String path){
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(getClass().getClassLoader().getResourceAsStream(path));
            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
        } catch (Exception e) {
            System.out.println("Something went wrong: ");
            e.printStackTrace();
        }
    }

    public void play(){
        clip.start();
        isPlaying = true;
    }

    public void loop(){
        clip.loop(Clip.LOOP_CONTINUOUSLY);
        isPlaying = true;
    }

    public void stop(){
        clip.stop();
        isPlaying = false;
    }

}
