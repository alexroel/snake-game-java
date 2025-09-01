# Crea el proyecto

- Crea el proyecto con nombre de snake-game-java
- Estructura del proyecto
  - `snake-game-java/`
    - `src/
      - `Main.java`

- Creación de la primera ventana grafica con Java Swing

```java
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        JFrame myFrame = new JFrame();
        myFrame.setTitle("Mi primera ventana");
        myFrame.setSize(400, 300);
        myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        myFrame.setVisible(true);
    }
}
```
- Explicación del código
  - Importar la librería Swing
  - Crear una clase Main con el método main
  - Crear un objeto JFrame
  - Configurar el título, tamaño y operación de cierre
  - Hacer visible la ventana
- Agregar elementos básicos a la ventana
  - Agregar un panel
  - Agregar un botón
  - Agregar un label
  - Al hacer clic en el botón, cambiar el texto del label

```java
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame myFrame = new JFrame();
        myFrame.setTitle("Mi primera ventana");
        myFrame.setSize(400, 300);
        myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel myPanel = new JPanel();
        myFrame.add(myPanel);

        // Crea un label y un botón
        JLabel myLabel = new JLabel("¡Hola, Mundo!");
        JButton myButton = new JButton("Haz clic aquí");

        // Añade el label y el botón al panel
        myPanel.add(myLabel);
        myPanel.add(myButton);

        // Cambiar el texto del label al hacer clic en el botón
        myButton.addActionListener(e -> myLabel.setText("¡Has hecho clic en el botón!"));

        myFrame.setVisible(true);
    }
}
```

- Explicación del código
  - Crear un JPanel y añadirlo al JFrame
  - Crear un JLabel y un JButton
  - Añadir el JLabel y JButton al JPanel
  - Añadir un ActionListener al botón para cambiar el texto del label al hacer clic
- Ejecutar el proyecto y verificar que la ventana funciona correctamente
