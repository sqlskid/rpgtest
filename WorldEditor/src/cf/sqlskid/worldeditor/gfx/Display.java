package cf.sqlskid.worldeditor.gfx;

import javax.swing.*;
import java.awt.*;

public class Display {

    private JFrame frame;
    private Canvas canvas;

    private int width, height;
    private String title;

    public Display(String title, int width, int height)
    {
        this.title = title;
        this.width = width;
        this.height = height;
        setupDisplay();
    }

    public void setupDisplay() {
        if(frame != null){
            frame.dispose();
        }

        frame = new JFrame(title);
        frame.setSize(new Dimension(width,height));
        frame.setMinimumSize(new Dimension(width,height));
        frame.setPreferredSize(new Dimension(width,height));
        frame.setMaximumSize(new Dimension(width,height));
        frame.setResizable(false);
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
