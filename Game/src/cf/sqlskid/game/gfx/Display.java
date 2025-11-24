package cf.sqlskid.game.gfx;

import cf.sqlskid.game.Game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class Display {

    private JFrame frame;
    private Canvas canvas;

    private int width, height;
    private String title;

    public Display(String title, int width, int height)
    {
        this.title = title;
        this.width = width * Game.instance.scale;
        this.height = height * Game.instance.scale;
        setupDisplay();
    }

    public void setupDisplay() {
        if(frame != null){
            frame.dispose();
        }

        this.width = Game.instance.width * Game.instance.scale;
        this.height = Game.instance.height * Game.instance.scale;
        frame = new JFrame(title);
        frame.setSize(new Dimension(width,height));
        frame.setMinimumSize(new Dimension(width,height));
        frame.setPreferredSize(new Dimension(width,height));
        frame.setMaximumSize(new Dimension(width,height));
        frame.setResizable(true);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        canvas = new Canvas();
        canvas.setSize(new Dimension(width,height));
        canvas.setMinimumSize(new Dimension(width,height));
        canvas.setPreferredSize(new Dimension(width,height));
        canvas.setMaximumSize(new Dimension(width,height));
        canvas.setFocusable(false);

        frame.add(canvas);

        frame.setVisible(true);

        frame.pack();
    }

    public JFrame getFrame() {
        return frame;
    }

    public Canvas getCanvas() {
        return canvas;
    }
}
