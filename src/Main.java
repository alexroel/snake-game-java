import snakegame.SnakeFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(SnakeFrame::new);
    }
}