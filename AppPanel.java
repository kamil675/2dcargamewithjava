import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import java.io.File;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.*;

public class AppPanel extends JPanel implements ActionListener, KeyListener {
    private int panelWidth = 500;
    private int panelHeight = 700;

    private BufferedImage bgImage, playerCar, enemyCar1, enemyCar2;
    private int bgY1 = 0, bgY2 = -panelHeight;
    private int playerX = 220, playerY = 550;

    // Enemy cars
    private int enemy1X, enemy1Y = -200;
    private int enemy2X, enemy2Y = -600;

    // Which image to use for enemy
    private BufferedImage currentEnemy1, currentEnemy2;

    private Timer timer;
    private boolean leftPressed = false, rightPressed = false;
    private boolean gameOver = false;

    private int score = 0;
    private int time = 0;
    private int speed = 6;

    private Random rand = new Random();

    public AppPanel() {
        this.setPreferredSize(new Dimension(panelWidth, panelHeight));
        this.setFocusable(true);
        this.addKeyListener(this);

        try {
            bgImage = ImageIO.read(new File("rd1.jpeg"));
            playerCar = ImageIO.read(new File("carr1.jpeg"));
            enemyCar1 = ImageIO.read(new File("car2.jpeg"));
            enemyCar2 = ImageIO.read(new File("car3.jpeg")); // new car image
        } catch (Exception e) {
            e.printStackTrace();
        }

        resetEnemy1();
        resetEnemy2();

        timer = new Timer(30, this);
        timer.start();
    }

    // Reset enemy 1 random position + random car image
    private void resetEnemy1() {
        enemy1X = rand.nextInt(panelWidth - 70);
        enemy1Y = -200;
        currentEnemy1 = rand.nextBoolean() ? enemyCar1 : enemyCar2;
    }

    // Reset enemy 2 random position + random car image
    private void resetEnemy2() {
        enemy2X = rand.nextInt(panelWidth - 70);
        enemy2Y = -600;
        currentEnemy2 = rand.nextBoolean() ? enemyCar1 : enemyCar2;
    }

    private void restartGame() {
        playerX = 220;
        playerY = 550;
        resetEnemy1();
        resetEnemy2();
        score = 0;
        time = 0;
        speed = 6;
        gameOver = false;
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Road
        g.drawImage(bgImage, 0, bgY1, panelWidth, panelHeight, null);
        g.drawImage(bgImage, 0, bgY2, panelWidth, panelHeight, null);

        // Cars
        g.drawImage(playerCar, playerX, playerY, 60, 100, null);
        g.drawImage(currentEnemy1, enemy1X, enemy1Y, 60, 100, null);
        g.drawImage(currentEnemy2, enemy2X, enemy2Y, 60, 100, null);

        // Score and Time
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Time: " + time / 30 + "s", 20, 60);

        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("GAME OVER", 100, 350);

            g.setFont(new Font("Arial", Font.BOLD, 25));
            g.drawString("Final Score: " + score, 170, 400);
            g.drawString("Time: " + time / 30 + "s", 200, 440);

            g.setColor(Color.YELLOW);
            g.drawString("Press SPACE to Restart", 150, 500);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            // Road move
            bgY1 += 5;
            bgY2 += 5;
            if (bgY1 >= panelHeight) bgY1 = -panelHeight;
            if (bgY2 >= panelHeight) bgY2 = -panelHeight;

            // Player move
            // if (leftPressed && playerX > 0) playerX -= 7;
            // if (rightPressed && playerX < panelWidth - 70) playerX += 7;
            // // Player move
            if (leftPressed && playerX > 50) playerX -= 7;   // left border 50px
            if (rightPressed && playerX < panelWidth - 120) playerX += 7; // right border stop


            // Enemy 1 move
            enemy1Y += speed;
            if (enemy1Y > panelHeight) {
                resetEnemy1();
                score += 10;
                if (score % 50 == 0) speed++;
            }

            // Enemy 2 move
            enemy2Y += speed;
            if (enemy2Y > panelHeight) {
                resetEnemy2();
                score += 10;
                if (score % 50 == 0) speed++;
            }

            time++;

            // Collision check
            Rectangle playerRect = new Rectangle(playerX, playerY, 60, 100);
            Rectangle enemyRect1 = new Rectangle(enemy1X, enemy1Y, 60, 100);
            Rectangle enemyRect2 = new Rectangle(enemy2X, enemy2Y, 60, 100);

            if (playerRect.intersects(enemyRect1) || playerRect.intersects(enemyRect2)) {
                gameOver = true;
                timer.stop();
            }
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (!gameOver) {
            if (e.getKeyCode() == KeyEvent.VK_LEFT) leftPressed = true;
            if (e.getKeyCode() == KeyEvent.VK_RIGHT) rightPressed = true;
        } else {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) restartGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) leftPressed = false;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) rightPressed = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}
