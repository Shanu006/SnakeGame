import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

public class SnakeGame extends JPanel implements ActionListener, KeyListener {

    private final int BOX_SIZE = 25;
    private final int WIDTH = 600;
    private final int HEIGHT = 600;
    private final int TOTAL_BOXES = (WIDTH * HEIGHT) / (BOX_SIZE * BOX_SIZE);
    private final int[] x = new int[TOTAL_BOXES];
    private final int[] y = new int[TOTAL_BOXES];
    private int snakeLength = 5;
    private int foodX, foodY;
    private boolean running = false;
    private Timer timer;
    private char direction = 'R'; // U, D, L, R
    private boolean gameOver = false;

    public SnakeGame() {
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(Color.black);
        this.setFocusable(true);
        this.addKeyListener(this);
        startGame();
    }

    public void startGame() {
        newFood();
        running = true;
        timer = new Timer(100, this);
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        if (!gameOver) {
            // Draw food
            g.setColor(Color.red);
            g.fillOval(foodX, foodY, BOX_SIZE, BOX_SIZE);

            // Draw snake
            for (int i = 0; i < snakeLength; i++) {
                g.setColor(i == 0 ? Color.green : Color.white);
                g.fillRect(x[i], y[i], BOX_SIZE, BOX_SIZE);
            }

            // Score
            g.setColor(Color.white);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Score: " + (snakeLength - 5), 10, 20);
        } else {
            showGameOver(g);
        }
    }

    public void newFood() {
        Random random = new Random();
        foodX = random.nextInt(WIDTH / BOX_SIZE) * BOX_SIZE;
        foodY = random.nextInt(HEIGHT / BOX_SIZE) * BOX_SIZE;
    }

    public void move() {
        for (int i = snakeLength; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }

        switch (direction) {
            case 'U':
                y[0] -= BOX_SIZE;
                break;
            case 'D':
                y[0] += BOX_SIZE;
                break;
            case 'L':
                x[0] -= BOX_SIZE;
                break;
            case 'R':
                x[0] += BOX_SIZE;
                break;
        }
    }

    public void checkFood() {
        if (x[0] == foodX && y[0] == foodY) {
            snakeLength++;
            newFood();
        }
    }

    public void checkCollision() {
        // Check wall
        if (x[0] < 0 || x[0] >= WIDTH || y[0] < 0 || y[0] >= HEIGHT) {
            gameOver = true;
        }

        // Check self-collision
        for (int i = 1; i < snakeLength; i++) {
            if (x[0] == x[i] && y[0] == y[i]) {
                gameOver = true;
            }
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void showGameOver(Graphics g) {
        g.setColor(Color.red);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("Game Over", WIDTH / 3, HEIGHT / 2);

        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Final Score: " + (snakeLength - 5), WIDTH / 3 + 30, HEIGHT / 2 + 40);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            checkFood();
            checkCollision();
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                if (direction != 'R') direction = 'L';
                break;
            case KeyEvent.VK_RIGHT:
                if (direction != 'L') direction = 'R';
                break;
            case KeyEvent.VK_UP:
                if (direction != 'D') direction = 'U';
                break;
            case KeyEvent.VK_DOWN:
                if (direction != 'U') direction = 'D';
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    // Main method to run game
    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game - Java");
        SnakeGame gamePanel = new SnakeGame();
        frame.add(gamePanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }
}
