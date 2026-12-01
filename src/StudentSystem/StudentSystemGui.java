package StudentSystem;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class StudentSystemGui {
    final static int SIZE = 9;

    private static JFrame frame;

    private static JPanel panel;

    public static void main(String[] args){
        frame = new JFrame();
        frame.setTitle("Student System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);

        panel = new JPanel(new GridLayout(SIZE, SIZE, 5, 5));

        frame.setVisible(true);
    }
}
