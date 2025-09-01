package snakegame;

import java.awt.*;
import java.util.List;
import java.util.Random;

/**
 * Clase que representa la comida en el juego Snake.
 * Maneja la posición y generación de nueva comida.
 */
public class Food {
    private Point position;
    private final Random random;
    private final int boardCols;
    private final int boardRows;

    /**
     * Constructor de la clase Food.
     * @param boardCols Número de columnas del tablero
     * @param boardRows Número de filas del tablero
     */
    public Food(int boardCols, int boardRows) {
        this.boardCols = boardCols;
        this.boardRows = boardRows;
        this.random = new Random();
    }

    /**
     * Genera una nueva posición para la comida que no esté ocupada por la serpiente.
     * @param snakePositions Lista de posiciones ocupadas por la serpiente
     */
    public void spawn(List<Point> snakePositions) {
        Point newPosition;
        do {
            newPosition = new Point(
                    random.nextInt(boardCols),
                    random.nextInt(boardRows)
            );
        } while (snakePositions.contains(newPosition));

        this.position = newPosition;
    }

    /**
     * Obtiene la posición actual de la comida.
     * @return La posición de la comida
     */
    public Point getPosition() {
        return position;
    }

    /**
     * Verifica si la comida está en la posición especificada.
     * @param point La posición a verificar
     * @return true si la comida está en esa posición, false en caso contrario
     */
    public boolean isAt(Point point) {
        return position != null && position.equals(point);
    }

    /**
     * Dibuja la comida en el gráfico proporcionado.
     * @param g2 El contexto gráfico
     * @param tileSize El tamaño de cada celda
     */
    public void draw(Graphics2D g2, int tileSize) {
        if (position == null) return;

        int x = position.x * tileSize;
        int y = position.y * tileSize;

        // Dibujar la comida como un círculo rojo
        g2.setColor(new Color(220, 60, 60));
        // Dibujar el círculo más pequeño
        g2.fillOval(x + 3, y + 3, tileSize - 6, tileSize - 6);
        // fillOval -> es un método de la clase Graphics2D que dibuja un óvalo relleno.
        // x + 3, y + 3 -> es la posición del óvalo
        // tileSize - 6, tileSize - 6 -> es el ancho y alto del óvalo

        // Borde más claro
        g2.setColor(new Color(255, 120, 120));
        // Dibujar el borde más claro
        g2.drawOval(x + 3, y + 3, tileSize - 6, tileSize - 6);
        // drawOval -> es un método de la clase Graphics2D que dibuja un óvalo.
        // x + 3, y + 3 -> es la posición del óvalo
        // tileSize - 6, tileSize - 6 -> es el ancho y alto del óvalo
    }
}
