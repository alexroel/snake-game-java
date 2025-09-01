# Crea ventana para Juego


- Crea una ventana para el juego dentro del paquete `snakegame`.
- Crea el Panel del juego.
- Agrega el Panel a la ventana.
- Inicia la ventana desde la clase `Main`.

```java
// GamePanel.java
package snakegame;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    public GamePanel(){
        // Configuraciones del panel de juego
        setPreferredSize(new Dimension(600, 600));
        setBackground(new Color(18, 18, 18));
        setFocusable(true);
        setDoubleBuffered(true);
    }
}
```

- Explicación de código

```java
// SnakeFrame.java

package snakegame;

import javax.swing.*;

public class SnakeFrame extends JFrame {
    public SnakeFrame(){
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
```
- Explicación de código

```java
// Main.java

import snakegame.SnakeFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(SnakeFrame::new);
    }
}
```

- Explicación de código

