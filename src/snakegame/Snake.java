package snakegame;

import java.awt.*;
import java.util.LinkedList;
import java.util.List;

/**
 * Clase que representa la serpiente en el juego Snake.
 * Maneja el movimiento, crecimiento y renderizado de la serpiente.
 */
public class Snake {
    private final LinkedList<Point> body;
    private Direction currentDirection;
    private Direction nextDirection;

    /**
     * Constructor de la clase Snake.
     */
    public Snake() {
        this.body = new LinkedList<>();
        this.currentDirection = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
    }

    /**
     * Inicializa la serpiente en la posición inicial.
     * @param startX Posición X inicial de la cabeza
     * @param startY Posición Y inicial de la cabeza
     */
    public void initialize(int startX, int startY) {
        body.clear();
        // Crear serpiente inicial de 3 segmentos
        body.addFirst(new Point(startX, startY));
        body.addLast(new Point(startX - 1, startY));
        body.addLast(new Point(startX - 2, startY));

        currentDirection = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
    }

    /**
     * Establece la próxima dirección de movimiento si es válida.
     * @param direction La nueva dirección
     */
    public void setDirection(Direction direction) {
        // Evitar movimientos opuestos
        if (!currentDirection.isOpposite(direction)) {
            nextDirection = direction;
        }
    }

    /**
     * Mueve la serpiente en la dirección actual.
     * @return La nueva posición de la cabeza
     */
    public Point move() {
        // Actualizar dirección al inicio del movimiento
        currentDirection = nextDirection;

        Point head = body.getFirst();
        int[] delta = currentDirection.getDelta();
        Point newHead = new Point(head.x + delta[0], head.y + delta[1]);

        body.addFirst(newHead);
        return newHead;
    }

    /**
     * Hace crecer la serpiente (no remueve la cola en el próximo movimiento).
     */
    public void grow() {
        // El crecimiento se maneja no removiendo la cola después de mover
        // Este método se puede usar para lógica adicional si es necesario
    }

    /**
     * Remueve la cola de la serpiente (usado cuando no come).
     */
    public void removeTail() {
        if (!body.isEmpty()) {
            body.removeLast();
        }
    }

    /**
     * Verifica si la cabeza de la serpiente colisiona con su cuerpo.
     * @return true si hay colisión, false en caso contrario
     */
    public boolean checkSelfCollision() {
        if (body.size() < 2) return false;

        Point head = body.getFirst();
        // Verificar colisión con el resto del cuerpo (excluyendo la cabeza)
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Verifica si la cabeza está en la posición especificada.
     * @param point La posición a verificar
     * @return true si la cabeza está en esa posición
     */
    public boolean isHeadAt(Point point) {
        return !body.isEmpty() && body.getFirst().equals(point);
    }

    /**
     * Obtiene la posición de la cabeza.
     * @return La posición de la cabeza
     */
    public Point getHead() {
        return body.isEmpty() ? null : body.getFirst();
    }

    /**
     * Obtiene todas las posiciones del cuerpo de la serpiente.
     * @return Lista con todas las posiciones
     */
    public List<Point> getBody() {
        return new LinkedList<>(body);
    }

    /**
     * Obtiene el tamaño de la serpiente.
     * @return El número de segmentos
     */
    public int getSize() {
        return body.size();
    }

    /**
     * Verifica si alguna parte de la serpiente está en la posición dada.
     * @param point La posición a verificar
     * @return true si la serpiente ocupa esa posición
     */
    public boolean contains(Point point) {
        return body.contains(point);
    }

    /**
     * Dibuja la serpiente en el gráfico proporcionado.
     * @param g2 El contexto gráfico
     * @param tileSize El tamaño de cada celda
     */
    public void draw(Graphics2D g2, int tileSize) {
        for (int i = 0; i < body.size(); i++) {
            Point segment = body.get(i);
            int x = segment.x * tileSize;
            int y = segment.y * tileSize;

            if (i == 0) {
                // Cabeza - color más brillante
                g2.setColor(new Color(60, 200, 120));
            } else {
                // Cuerpo - color más oscuro
                g2.setColor(new Color(40, 160, 100));
            }

            g2.fillRoundRect(x + 1, y + 1, tileSize - 2, tileSize - 2, 8, 8);
        }
    }
}
