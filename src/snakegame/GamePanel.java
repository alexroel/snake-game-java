package snakegame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Panel de juego que maneja el renderizado y los controles del juego Snake.
 * Implementa el patrón Observer para recibir notificaciones del estado del juego.
 */
public class GamePanel extends JPanel implements Game.GameStateListener {
    private final Game game;

    /**
     * Constructor del GamePanel.
     */
    public GamePanel() {
        // Inicializar el juego
        this.game = new Game(this);

        // Configurar el panel
        setPreferredSize(new Dimension(Game.WIDTH, Game.HEIGHT));
        setBackground(new Color(18, 18, 18));
        setFocusable(true);
        setDoubleBuffered(true);

        // Configurar controles
        setupControls();

        // Iniciar el juego
        game.start();
    }


    /**
     * Configura los controles del juego usando Key Bindings.
     */
    private void setupControls() {
        // Controles de movimiento
        bindKey("UP", () -> game.changeDirection(Direction.UP));
        bindKey("W", () -> game.changeDirection(Direction.UP));
        bindKey("DOWN", () -> game.changeDirection(Direction.DOWN));
        bindKey("S", () -> game.changeDirection(Direction.DOWN));
        bindKey("LEFT", () -> game.changeDirection(Direction.LEFT));
        bindKey("A", () -> game.changeDirection(Direction.LEFT));
        bindKey("RIGHT", () -> game.changeDirection(Direction.RIGHT));
        bindKey("D", () -> game.changeDirection(Direction.RIGHT));

        // Controles del juego
        bindKey("P", game::togglePause);
        bindKey("R", game::restart);
    }

    /**
     * Vincula una tecla con una acción.
     * @param keyStroke La tecla a vincular
     * @param action La acción a ejecutar
     */
    private void bindKey(String keyStroke, Runnable action) {
        String actionKey = "ACTION_" + keyStroke;
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke("pressed " + keyStroke), actionKey
        );
        getActionMap().put(actionKey, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                action.run();
            }
        });
    }

    /**
     * Renderiza el juego.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Dibujar fondo tipo tablero
        drawBackground(g2);

        // Dibujar elementos del juego
        game.getFood().draw(g2, Game.TILE_SIZE);
        game.getSnake().draw(g2, Game.TILE_SIZE);

        // Dibujar HUD
        drawHUD(g2);

        // Dibujar overlays de estado
        drawStateOverlays(g2);

        g2.dispose();
    }

    /**
     * Dibuja el fondo tipo tablero de ajedrez.
     * @param g2 Contexto gráfico
     */
    private void drawBackground(Graphics2D g2) {
        for (int y = 0; y < Game.ROWS; y++) {
            for (int x = 0; x < Game.COLS; x++) {
                boolean isEven = ((x + y) % 2 == 0);
                g2.setColor(isEven ? new Color(24, 24, 24) : new Color(28, 28, 28));
                g2.fillRect(x * Game.TILE_SIZE, y * Game.TILE_SIZE,
                        Game.TILE_SIZE, Game.TILE_SIZE);
            }
        }
    }

    /**
     * Dibuja la información del HUD (puntuación, récord, velocidad).
     * @param g2 Contexto gráfico
     */
    private void drawHUD(Graphics2D g2) {
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 14f));
        g2.setColor(Color.WHITE);

        String hudText = String.format(
                "Puntos: %d    Récord: %d    Velocidad: %dms",
                game.getScore(),
                game.getHighScore(),
                game.getCurrentDelay()
        );

        g2.drawString(hudText, 10, 18);
    }

    /**
     * Dibuja los overlays de estado (pausa, game over).
     * @param g2 Contexto gráfico
     */
    private void drawStateOverlays(Graphics2D g2) {
        if (game.isPaused()) {
            drawCenteredOverlay(g2, "PAUSA", "P para reanudar");
        } else if (!game.isRunning()) {
            drawCenteredOverlay(g2, "GAME OVER", "R para reiniciar");
        }
    }

    /**
     * Dibuja un overlay centrado con texto principal y secundario.
     * @param g2 Contexto gráfico
     * @param mainText Texto principal
     * @param subText Texto secundario
     */
    private void drawCenteredOverlay(Graphics2D g2, String mainText, String subText) {
        // Fondo semitransparente
        g2.setColor(new Color(0, 0, 0, 140));
        g2.fillRect(0, 0, Game.WIDTH, Game.HEIGHT);

        // Texto principal
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 24f));
        g2.setColor(Color.WHITE);
        FontMetrics mainFm = g2.getFontMetrics();
        int mainWidth = mainFm.stringWidth(mainText);
        int mainHeight = mainFm.getAscent();
        g2.drawString(mainText,
                (Game.WIDTH - mainWidth) / 2,
                (Game.HEIGHT + mainHeight) / 2 - 12);

        // Texto secundario
        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 16f));
        FontMetrics subFm = g2.getFontMetrics();
        int subWidth = subFm.stringWidth(subText);
        g2.drawString(subText,
                (Game.WIDTH - subWidth) / 2,
                (Game.HEIGHT + mainHeight) / 2 + 20);

        // Ayuda de controles
        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 14f));
        String helpText = "Flechas / WASD: mover | P: pausa | R: reiniciar";
        FontMetrics helpFm = g2.getFontMetrics();
        int helpWidth = helpFm.stringWidth(helpText);
        g2.drawString(helpText,
                (Game.WIDTH - helpWidth) / 2,
                (Game.HEIGHT + mainHeight) / 2 + 50);
    }

    /**
     * Callback llamado cuando cambia el estado del juego.
     */
    @Override
    public void onGameStateChanged() {
        SwingUtilities.invokeLater(this::repaint);
    }

    /**
     * Callback llamado cuando cambia la puntuación.
     * @param score Puntuación actual
     * @param highScore Récord actual
     */
    @Override
    public void onScoreChanged(int score, int highScore) {
        SwingUtilities.invokeLater(this::repaint);
    }

    /**
     * Solicita el foco para recibir eventos de teclado.
     */
    public void requestGameFocus() {
        requestFocusInWindow();
    }
}
