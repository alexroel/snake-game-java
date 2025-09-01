package snakegame;

import javax.swing.Timer;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Clase que maneja el estado y la lógica principal del juego Snake.
 * Coordina las interacciones entre la serpiente, la comida y el estado del juego.
 */
public class Game implements ActionListener {
    // Configuración del tablero
    public static final int TILE_SIZE = 20;
    public static final int COLS = 30;
    public static final int ROWS = 25;
    public static final int WIDTH = COLS * TILE_SIZE;
    public static final int HEIGHT = ROWS * TILE_SIZE;

    // Configuración del juego
    private static final int INITIAL_DELAY = 120;
    private static final int MIN_DELAY = 60;
    private static final int SPEED_INCREASE_INTERVAL = 5;
    private static final int SPEED_DECREASE = 10;
    private static final int POINTS_PER_FOOD = 10;

    // Componentes del juego
    private final Snake snake;
    private final Food food;
    private final Timer gameTimer;
    private final GameStateListener stateListener;

    // Estado del juego
    private boolean running;
    private boolean paused;
    private int score;
    private int highScore;
    private int foodsEaten;
    private int currentDelay;

    /**
     * Interface para notificar cambios de estado del juego.
     */
    public interface GameStateListener {
        void onGameStateChanged();
        void onScoreChanged(int score, int highScore);
    }

    /**
     * Constructor de la clase Game.
     * @param stateListener Listener para notificaciones de cambio de estado
     */
    public Game(GameStateListener stateListener) {
        this.stateListener = stateListener;
        this.snake = new Snake();
        this.food = new Food(COLS, ROWS);
        this.gameTimer = new Timer(INITIAL_DELAY, this);
        this.highScore = 0;

        initializeGame();
    }

    /**
     * Inicializa el estado del juego.
     */
    private void initializeGame() {
        // Inicializar serpiente en el centro
        int startX = COLS / 2;
        int startY = ROWS / 2;
        snake.initialize(startX, startY);

        // Resetear estado
        score = 0;
        foodsEaten = 0;
        currentDelay = INITIAL_DELAY;
        paused = false;
        running = true;

        // Generar primera comida
        food.spawn(snake.getBody());

        // Configurar timer
        gameTimer.setDelay(currentDelay);

        // Notificar cambios
        notifyStateChanged();
        notifyScoreChanged();
    }

    /**
     * Inicia el juego.
     */
    public void start() {
        if (!gameTimer.isRunning()) {
            gameTimer.start();
        }
    }

    /**
     * Reinicia el juego.
     */
    public void restart() {
        gameTimer.stop();
        initializeGame();
        start();
    }

    /**
     * Pausa o reanuda el juego.
     */
    public void togglePause() {
        if (!running) return;

        paused = !paused;
        notifyStateChanged();
    }

    /**
     * Cambia la dirección de la serpiente.
     * @param direction Nueva dirección
     */
    public void changeDirection(Direction direction) {
        if (!running || paused) return;
        snake.setDirection(direction);
    }

    /**
     * Lógica principal del juego ejecutada en cada tick del timer.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!running || paused) return;

        // Mover serpiente
        Point newHead = snake.move();

        // Verificar colisión con paredes
        if (isOutOfBounds(newHead)) {
            gameOver();
            return;
        }

        // Verificar colisión con el propio cuerpo
        if (snake.checkSelfCollision()) {
            gameOver();
            return;
        }

        // Verificar si comió comida
        if (food.isAt(newHead)) {
            handleFoodEaten();
        } else {
            // No comió, remover cola
            snake.removeTail();
        }

        notifyStateChanged();
    }

    /**
     * Maneja la lógica cuando la serpiente come comida.
     */
    private void handleFoodEaten() {
        // La serpiente crece automáticamente al no remover la cola
        score += POINTS_PER_FOOD;
        foodsEaten++;

        // Aumentar velocidad cada cierto número de comidas
        if (foodsEaten % SPEED_INCREASE_INTERVAL == 0 && currentDelay > MIN_DELAY) {
            currentDelay -= SPEED_DECREASE;
            gameTimer.setDelay(currentDelay);
        }

        // Generar nueva comida
        food.spawn(snake.getBody());

        notifyScoreChanged();
    }

    /**
     * Verifica si una posición está fuera de los límites del tablero.
     * @param point La posición a verificar
     * @return true si está fuera de límites
     */
    private boolean isOutOfBounds(Point point) {
        return point.x < 0 || point.x >= COLS || point.y < 0 || point.y >= ROWS;
    }

    /**
     * Maneja el fin del juego.
     */
    private void gameOver() {
        running = false;
        paused = false;
        gameTimer.stop();

        // Actualizar récord
        if (score > highScore) {
            highScore = score;
        }

        notifyStateChanged();
        notifyScoreChanged();
    }

    /**
     * Notifica cambios de estado del juego.
     */
    private void notifyStateChanged() {
        if (stateListener != null) {
            stateListener.onGameStateChanged();
        }
    }

    /**
     * Notifica cambios en la puntuación.
     */
    private void notifyScoreChanged() {
        if (stateListener != null) {
            stateListener.onScoreChanged(score, highScore);
        }
    }

    // Getters para el estado del juego
    public Snake getSnake() { return snake; }
    public Food getFood() { return food; }
    public boolean isRunning() { return running; }
    public boolean isPaused() { return paused; }
    public int getScore() { return score; }
    public int getHighScore() { return highScore; }
    public int getCurrentDelay() { return currentDelay; }
}
