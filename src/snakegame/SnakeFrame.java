package snakegame;

import javax.swing.*;

public class SnakeGame extends JFrame {
    public SnakeGame(){
        setTitle("Snake Game con Java");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        GamePanel gamePanel = new GamePanel();
        add(gamePanel);
        pack(); // Ajusta el tamaño de la ventana al tamaño preferido del panel

        setLocationRelativeTo(null); // Centrar la ventana en la pantalla
        setVisible(true); // Hacer visible la ventana



    }
}
