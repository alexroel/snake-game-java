package snakegame;

/**
 * Enum Direction representa la dirección del movimiento de la serpiente.
 * UP: Arriba
 * DOWN: Abajo
 * LEFT: Izquierda
 * RIGHT: Derecha
 */

public enum Direction {
    UP, DOWN, LEFT, RIGHT;

    /**
     * Verifica si esta dirección es opuesta a la dirección dada.
     * @param other La otra dirección a comparar
     * @return true si las direcciones son opuestas, false en caso contrario
     */
    public boolean isOpposite(Direction other) {
        if (other == null) {
            return false; // Si la otra dirección es nula, no puede ser opuesta
        }
        // Compara las direcciones para determinar si son opuestas
        // this es la dirección actual, other es la dirección a comparar
        return  (this == UP && other == DOWN) ||
                (this == DOWN && other == UP) ||
                (this == LEFT && other == RIGHT) ||
                (this == RIGHT && other == LEFT);
    }

    /**
     * getDelta:
     * Obtiene el vector de movimiento para esta dirección.
     * @return un array de dos enteros [deltaX, deltaY]
     */
    public int[] getDelta() {
        return switch (this) {
            case UP -> new int[]{0, -1};
            case DOWN -> new int[]{0, 1};
            case LEFT -> new int[]{-1, 0};
            case RIGHT -> new int[]{1, 0};
        };
    }

}
