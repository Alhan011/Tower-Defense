import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.swing.*;

public class Main extends Canvas implements MouseListener, MouseMotionListener {

    static final int WIDTH = 1280;
    static final int HEIGHT = 720;
    static final int FRAME_DELAY = 16;
   
    static int wallet = 80;
    static int lives = 15;
    static int livesFlashFrames = 0;
    static boolean gameOver = false;

    static int mouseX = WIDTH / 2;
    static int mouseY = HEIGHT / 2;

    static final int TURRET_SIZE = 60;
    static boolean isTurretSelected = false;
    static boolean justSelected = false;
    static int currentTurret = 0;
    static final int TURRET1RANGE = 200;
    static final int TURRET2RANGE = 150;
    static final int TURRET3RANGE = 100;
    static BufferedImage basicBase;
    static BufferedImage doubleBase;
    static BufferedImage tripleBase;
    static BufferedImage basicBarrel;
    static BufferedImage doubleBarrel;
    static BufferedImage tripleBarrel;

    static boolean cantPlace = false;
    static int turretLeft, turretTop, turretRight, turretBottom;
    static int turretCol1, turretRow1, turretCol2, turretRow2;
    static java.util.ArrayList<int[]> placedTurrets = new java.util.ArrayList<>();

    static BufferedImage closedGarbage;
    static BufferedImage openGarbage;
    static int binX = 20;
    static int binY = HEIGHT - 120;
    static int binW = 80;
    static int binH = 100;

    static final int TILE_SIZE = 64;
    public static final int GRASS = 0;
    public static final int PATH  = 1;
    static BufferedImage grassTile;
    static BufferedImage pathTile;
    static BufferedImage heart;

    static final int ENEMY_SIZE  = 40;
    static int[][][] allWaves;
    static int[][] enemies;
    static int currentWave = -1;
    static boolean waveActive = false;
    static boolean gameWon = false;
    static BufferedImage lightEnemy;
    static BufferedImage mediumEnemy;
    static BufferedImage heavyEnemy;

    static final int EXPLOSION_SIZE = ENEMY_SIZE + 5;
    static BufferedImage explosion;

    static boolean isShopOpen = false;
    static int turretShopX = WIDTH-105;
    static int turret1Y = 130;
    static int turret2Y = 290;
    static int turret3Y = 460;
    static int hoverTurret = 0;

    static int[][] grid = {
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        { 0, 0, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1},
        { 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
        { 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
        { 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
        { 1, 1, 1, 0, 0, 0, 0, 1, 0, 0, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0},
        { 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0},
        { 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0},
        { 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0},
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
    };


    public static void main(String[] args) {


        JFrame frame = new JFrame("My Game");
        Main game = new Main();
        game.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        loadWaves("waves.txt");
        enemies = new int[0][0];

        try {
            closedGarbage = javax.imageio.ImageIO.read(new java.io.File("Closed.png"));
            openGarbage   = javax.imageio.ImageIO.read(new java.io.File("Open.png"));
            explosion = javax.imageio.ImageIO.read(new java.io.File("explosion.png"));
            lightEnemy = javax.imageio.ImageIO.read(new java.io.File("light.png"));
            mediumEnemy = javax.imageio.ImageIO.read(new java.io.File("medium.png"));
            heavyEnemy = javax.imageio.ImageIO.read(new java.io.File("heavy.png"));
            grassTile = javax.imageio.ImageIO.read(new java.io.File("grass.jpg"));
            pathTile = javax.imageio.ImageIO.read(new java.io.File("path.png"));
            basicBase = javax.imageio.ImageIO.read(new java.io.File("basicBase.png"));
            doubleBase = javax.imageio.ImageIO.read(new java.io.File("doubleBase.png"));
            tripleBase = javax.imageio.ImageIO.read(new java.io.File("tripleBase.png"));
            basicBarrel = javax.imageio.ImageIO.read(new java.io.File("basicBarrel.png"));
            doubleBarrel = javax.imageio.ImageIO.read(new java.io.File("doubleBarrel.png"));
            tripleBarrel = javax.imageio.ImageIO.read(new java.io.File("tripleBarrel.png"));
            heart = javax.imageio.ImageIO.read(new java.io.File("heart.png"));
            
        }
        catch (IOException e) {
            System.out.print(e.getMessage());
        }

        game.addMouseListener(game);
        game.addMouseMotionListener(game);


        game.createBufferStrategy(3);
        java.awt.image.BufferStrategy bs = game.getBufferStrategy();

        while (true) {
            Graphics g = bs.getDrawGraphics();
            Graphics2D g2d = (Graphics2D) g;


            for (int row = 0; row < game.grid.length; row++) {
                for (int col = 0; col < game.grid[row].length; col++) {
                    if (game.grid[row][col] == PATH) {
                        g2d.drawImage(pathTile, col * TILE_SIZE, row * TILE_SIZE, TILE_SIZE, TILE_SIZE, null);
                    } 
                    else {
                        g2d.drawImage(grassTile, col * TILE_SIZE, row * TILE_SIZE, TILE_SIZE, TILE_SIZE, null);
                    }
                }
            }

            drawTurrets(g2d);
            drawGhostTurrets(g2d);
            drawGarbage(g2d);
            drawEnemy(g2d);
            drawShop(g2d);
            drawShopComponents(g2d);
            drawWallet(g2d);
            drawLives(g2d);
            drawWaveCounter(g2d);
            drawWaveButton(g2d);
            drawWinScreen(g2d);
            drawGameOverScreen(g2d);
            
            if (waveActive && enemies.length > 0 && isWaveCleared()) {
                waveActive = false;
                wallet += 20 + (currentWave * 8);
                if (currentWave == 6) {
                    gameWon = true;
                }
            }

            g.dispose();
            bs.show();

            try {
                Thread.sleep(FRAME_DELAY);
            }
            catch (Exception e) {
            }
        }
    }


    public static void drawTurrets(Graphics g2d) {
        if (gameOver){
            return;
        }
        for (int[] turret : placedTurrets) {
            BufferedImage turretDesign;
            if (turret[2] == 1) {
                 turretDesign = basicBase;
            } 
            else if (turret[2] == 2) {
                turretDesign = doubleBase;
            } 
            else {
                turretDesign = tripleBase;
            }
            g2d.drawImage(turretDesign, turret[0], turret[1], TURRET_SIZE, TURRET_SIZE, null);
            Graphics2D g2 = (Graphics2D) g2d;
            int cx = turret[0] + TURRET_SIZE / 2;
            int cy = turret[1] + TURRET_SIZE / 2;
            java.awt.geom.AffineTransform old = g2.getTransform();
            g2.rotate(Math.toRadians(turret[4]), cx, cy);

            int recoil = 0;
            if (turret[5] > 0) {
                recoil = 5;
                turret[5]--;
            }

            if (turret[2] == 1) {
                g2.drawImage(basicBarrel, turret[0] + 7, turret[1] - 15 + recoil, TURRET_SIZE - 15, TURRET_SIZE + 3, null);
            } 
            else if (turret[2] == 2) {
                g2.drawImage(doubleBarrel, turret[0] + 4, turret[1] - 15 + recoil, TURRET_SIZE - 10, TURRET_SIZE, null);
            } 
            else {
                g2.drawImage(tripleBarrel, turret[0] + 4, turret[1] - 15 + recoil, TURRET_SIZE - 10, TURRET_SIZE, null);
            }
            g2.setTransform(old);

            if (turret[5] > 0) {
                double angleRad = Math.toRadians(turret[4] - 90);
                int turretTipX = (int)(cx + Math.cos(angleRad) * 50);
                int turretTipY = (int)(cy + Math.sin(angleRad) * 50);
                g2d.drawImage(explosion, turretTipX - 15, turretTipY - 15, 30, 30, null);
            }
        }

        for (int[] turret : placedTurrets) {

            turret[3]++;

            int turretCenterX = turret[0] + TURRET_SIZE / 2;
            int turretCenterY = turret[1] + TURRET_SIZE / 2;
            int range;

            if (turret[2] == 1) {
                range = TURRET1RANGE;
            }
            else if (turret[2] == 2) {
                range = TURRET2RANGE;
            }
            else {
                range = TURRET3RANGE;
            }

            int target = -1;

            for (int i = 0; i < enemies.length; i++) {
                if (enemies[i][3] == 0 || enemies [i][3] == 2) {
                    continue;
                }
                int enemyCenterX = enemies[i][0]+(ENEMY_SIZE/2);
                int enemyCenterY = enemies[i][1]+(ENEMY_SIZE/2);

                double distance = Math.sqrt((turretCenterX - enemyCenterX) * (turretCenterX - enemyCenterX) + (turretCenterY - enemyCenterY) * (turretCenterY - enemyCenterY));

                if (distance <= range) {
                    if (target == -1 || enemies[i][2] > enemies[target][2]) {
                        target = i;
                    }
                }
            }
            if (target == -1) {
                continue;
            }

            turret[4] = (int) Math.toDegrees(Math.atan2(enemies[target][1] + ENEMY_SIZE/2 - turretCenterY, enemies[target][0] + ENEMY_SIZE/2 - turretCenterX)) + 90;

            int fireRate;
            if (turret[2] == 1){
                fireRate = 40;
            }
            else if (turret[2] == 2){
                fireRate = 25;
            }
            else {
                fireRate = 15;
            }

            if (turret[3] >= fireRate) {
                turret[3] = 0;
                turret[5] = 5;
                enemies[target][5]--;
                if (enemies[target][5] <= 0) {
                    enemies[target][3] = 2;
                    wallet++;
                    java.awt.Toolkit.getDefaultToolkit().beep();
                }
                else {
                    enemies[target][6] = 10; 
                }
            }
        }
    }

    public static boolean overlapsPlacedTurret(int left, int top) { 
        for (int[] t : placedTurrets) {
            if (left < t[0] + TURRET_SIZE && left + TURRET_SIZE > t[0] &&
                top  < t[1] + TURRET_SIZE && top  + TURRET_SIZE > t[1])
            {
                return true;
            }
        }
        return false;
    }

    public static void drawGhostTurrets(Graphics2D g2d){
        if (currentTurret == 0)
        {
            return;
        }

        if (turretRow1 >= 0 && turretRow2 < grid.length && turretCol1 >= 0 && turretCol2 < grid[0].length)
        {
            if (grid[turretRow1][turretCol1] == GRASS && grid[turretRow1][turretCol2] == GRASS && 
                grid[turretRow2][turretCol1] == GRASS && grid[turretRow2][turretCol2] == GRASS && 
                !overlapsPlacedTurret(turretLeft, turretTop) && 
                ((currentTurret == 1 && wallet >= 50) || (currentTurret == 2 && wallet >= 100) || (currentTurret == 3 && wallet >= 150))){
                
                cantPlace = false;
            }
            else {
                cantPlace = true;
            }
        }
        int range;
        if (currentTurret == 1) {
            range = TURRET1RANGE;
        } 
        else if (currentTurret == 2) {
            range = TURRET2RANGE;
        } 
        else {
            range = TURRET3RANGE;
        }
        int ghostCentreX = turretLeft + TURRET_SIZE / 2;
        int ghostCentreY = turretTop + TURRET_SIZE / 2;
        g2d.setColor(new Color(255, 255, 255, 40));
        g2d.fillOval(ghostCentreX - range, ghostCentreY - range, range * 2, range * 2);
        g2d.setColor(new Color(255, 255, 255, 100));
        g2d.drawOval(ghostCentreX - range, ghostCentreY - range, range * 2, range * 2);

        BufferedImage ghostImg;
        if (currentTurret == 1) {
            ghostImg = basicBase;
        } 
        else if (currentTurret == 2) {
            ghostImg = doubleBase;
        } 
        else {
            ghostImg = tripleBase;
        }

        if (cantPlace) {
            g2d.drawImage(ghostImg, turretLeft, turretTop, TURRET_SIZE, TURRET_SIZE, null);
            if (currentTurret == 1) {
                g2d.drawImage(basicBarrel, turretLeft + 7, turretTop - 15, TURRET_SIZE - 15, TURRET_SIZE + 3, null);
            } 
            else if (currentTurret == 2) {
                g2d.drawImage(doubleBarrel, turretLeft + 4, turretTop - 15, TURRET_SIZE - 10, TURRET_SIZE, null);
            } 
            else {
                g2d.drawImage(tripleBarrel, turretLeft + 4, turretTop - 15, TURRET_SIZE - 10, TURRET_SIZE, null);
            }
            g2d.setColor(new Color(255, 0, 0, 120));
            g2d.fillRoundRect(turretLeft, turretTop, TURRET_SIZE, TURRET_SIZE, 15, 15);
        } 
        else {
            g2d.setColor(new Color(255, 255, 255, 120));
            g2d.fillRoundRect(turretLeft-2, turretTop-2, TURRET_SIZE+4, TURRET_SIZE+4, 15, 15);
            g2d.drawImage(ghostImg, turretLeft, turretTop, TURRET_SIZE, TURRET_SIZE, null);
            if (currentTurret == 1) {
                g2d.drawImage(basicBarrel, turretLeft + 7, turretTop - 15, TURRET_SIZE - 15, TURRET_SIZE + 3, null);
            } 
            else if (currentTurret == 2) {
                g2d.drawImage(doubleBarrel, turretLeft + 4, turretTop - 15, TURRET_SIZE - 10, TURRET_SIZE, null);
            } 
            else {
                g2d.drawImage(tripleBarrel, turretLeft + 4, turretTop - 15, TURRET_SIZE - 10, TURRET_SIZE, null);
            }
        }

        if (cantPlace && 
            grid[turretRow1][turretCol1] == GRASS && grid[turretRow1][turretCol2] == GRASS &&
            grid[turretRow2][turretCol1] == GRASS && grid[turretRow2][turretCol2] == GRASS &&
            !overlapsPlacedTurret(turretLeft, turretTop))
        {
            g2d.setFont(new Font("Monospaced", Font.BOLD, 30));
            g2d.setColor(Color.RED);
            g2d.drawString("NOT ENOUGH FUNDS", WIDTH/2 - 150, HEIGHT/2);
        }
    }

    public static void drawGarbage(Graphics2D g2d)
    {
        if (!isTurretSelected){
            return;
        }
        if (mouseX >= binX && mouseX <= binX + binW && mouseY >= binY && mouseY <= binY + binH)
        {
            g2d.drawImage(openGarbage, binX, binY, binW, binH, null);
        }
        else
        {
            g2d.drawImage(closedGarbage, binX, binY, binW, binH, null);
        }
    }

    public static void drawEnemy(Graphics2D g2d){
        if (gameOver){
            return;
        }
        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i][3] == 1){
                if (enemies[i][4] == 1){
                    g2d.drawImage(heavyEnemy, enemies[i][0], enemies[i][1], ENEMY_SIZE, ENEMY_SIZE, null);
                }
                else if (enemies[i][4] == 2){
                    g2d.drawImage(mediumEnemy, enemies[i][0], enemies[i][1], ENEMY_SIZE, ENEMY_SIZE, null);
                }
                else {
                    g2d.drawImage(lightEnemy, enemies[i][0], enemies[i][1], ENEMY_SIZE, ENEMY_SIZE, null);
                }

                if (enemies[i][5] < enemies[i][7]){
                    g2d.setColor(Color.RED);
                    g2d.fillRoundRect(enemies[i][0], enemies[i][1] - 10, ENEMY_SIZE, 6, 5, 5);

                    g2d.setColor(Color.GREEN);
                    int healthWidth = (int)((double)enemies[i][5] / enemies[i][7] * ENEMY_SIZE);
                    g2d.fillRoundRect(enemies[i][0], enemies[i][1] - 10, healthWidth, 6, 5, 5);
                }
                moveEnemy(i);
            }
            else if (enemies[i][3] == 2) {
                if (enemies[i][6] > 0) {
                    g2d.drawImage(explosion, enemies[i][0] - 10, enemies[i][1] - 10, EXPLOSION_SIZE + 20, EXPLOSION_SIZE + 20, null);
                    enemies[i][6]--;
                } 
                else {
                    enemies[i][3] = 0;
                }
            }
        }
    }

    public static void moveEnemy(int i) {
        if (enemies[i][2] == 0) {
            if (enemies[i][0] < (2 * TILE_SIZE)+7) {
                enemies[i][0] += enemies[i][4];
            } 
            else {
                enemies[i][2]++;
            }
        }
        else if (enemies[i][2] == 1) {
            if (enemies[i][1] > (2 * TILE_SIZE)+16) {
                enemies[i][1] -= enemies[i][4];
            } 
            else {
                enemies[i][2]++;
            }
        }
        else if (enemies[i][2] == 2) {
            if (enemies[i][0] < (7 * TILE_SIZE)+10) {
                enemies[i][0] += enemies[i][4];
            } 
            else {
                enemies[i][2]++;
            }
        }
        else if (enemies[i][2] == 3) {
            if (enemies[i][1] < (9 * TILE_SIZE)+10) {
                enemies[i][1] += enemies[i][4];
            } 
            else {
                enemies[i][2]++;
            }
        }
        else if (enemies[i][2] == 4) {
            if (enemies[i][0] < (11 * TILE_SIZE)+10) {
                enemies[i][0] += enemies[i][4];
            } 
            else {
                enemies[i][2]++;
            }
        }
        else if (enemies[i][2] == 5) {
            if (enemies[i][1] > (7 * TILE_SIZE)-50) {
                enemies[i][1] -= enemies[i][4];
            } 
            else {
                enemies[i][2]++;
            }
        }
        else if (enemies[i][2] == 6) {
            if (enemies[i][0] < (15 * TILE_SIZE)+10) {
                enemies[i][0] += enemies[i][4];
            } 
            else {
                enemies[i][2]++;
            }
        }
        else if (enemies[i][2] == 7) {
            if (enemies[i][1] > (2 * TILE_SIZE)+10) {
                enemies[i][1] -= enemies[i][4];
            } 
            else {
                enemies[i][2]++;
            }
        }
        else if (enemies[i][2] == 8) {
            if (enemies[i][0] < 20 * TILE_SIZE) {
                enemies[i][0] += enemies[i][4];
            } 
            else {
                lives--;
                livesFlashFrames = 15;
                enemies[i][3] = 0;
                enemies[i][2]++;
                if (lives <= 0) {
                    lives = 0;
                    gameOver = true;
                }
            }
        }
    }

    public static void drawShop(Graphics2D g2d) {
        if (isShopOpen == false){
            g2d.setColor(new Color(255,255,255, 170));
            g2d.fillRect(WIDTH-40, (HEIGHT/2)-40, WIDTH, 70);
            g2d.setFont(new Font("Serif", Font.BOLD, 30));
            g2d.setColor(Color.BLACK);
            g2d.drawString("<", WIDTH - 28, HEIGHT / 2 +5);
        }
        else if (isShopOpen == true){
            g2d.setColor(new Color(255,255,255,170));
            g2d.fillRect(WIDTH-150, 0, WIDTH, HEIGHT);
            g2d.setColor(new Color(255,255,255, 170));
            g2d.fillRect(WIDTH-190, (HEIGHT/2)-40, 40, 70);
            g2d.setFont(new Font("Serif", Font.BOLD, 30));
            g2d.setColor(Color.BLACK);
            g2d.drawString(">", WIDTH - 178, HEIGHT / 2 +5);

        }
    }

    public static void drawShopComponents(Graphics2D g2d){
        if (isShopOpen == true){
            g2d.setFont(new Font("SansSerif", Font.BOLD, 30));
            g2d.setColor(Color.BLACK);
            g2d.drawString("SHOP", WIDTH-115, 50);

            g2d.drawImage(basicBase, turretShopX, turret1Y, TURRET_SIZE, TURRET_SIZE, null);
            g2d.drawImage(basicBarrel, turretShopX+7, turret1Y-15, TURRET_SIZE-15, TURRET_SIZE+3, null);
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 25));
            g2d.setColor(Color.BLACK);
            g2d.drawString("$50", WIDTH-95, 220);

            g2d.drawImage(doubleBase, turretShopX, turret2Y, TURRET_SIZE, TURRET_SIZE, null);
            g2d.drawImage(doubleBarrel, turretShopX+4, turret2Y-15, TURRET_SIZE-10, TURRET_SIZE, null);
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 25));
            g2d.setColor(Color.BLACK);
            g2d.drawString("$100", WIDTH-105, 380);

            g2d.drawImage(tripleBase, turretShopX, turret3Y, TURRET_SIZE, TURRET_SIZE, null);
            g2d.drawImage(tripleBarrel, turretShopX+4, turret3Y-15, TURRET_SIZE-10, TURRET_SIZE, null);
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 25));
            g2d.setColor(Color.BLACK);
            g2d.drawString("$150", WIDTH-105, 550);

            g2d.setColor(Color.BLACK);
            g2d.drawLine(WIDTH-130, 590, WIDTH-20, 590);
            
            if(hoverTurret == 1){
                g2d.setFont(new Font("Monospaced", Font.BOLD, 30));
                g2d.drawString("SINGLE", WIDTH-130, 630);
                g2d.drawString("150m", WIDTH-105, 670);
            }
            else if(hoverTurret == 2){
                g2d.setFont(new Font("Monospaced", Font.BOLD, 30));
                g2d.drawString("DOUBLE", WIDTH-130, 630);
                g2d.drawString("100m", WIDTH-105, 670);
            }
            else if(hoverTurret == 3){
                g2d.setFont(new Font("Monospaced", Font.BOLD, 30));
                g2d.drawString("TRIPLE", WIDTH-125, 630);
                g2d.drawString("50m", WIDTH-105, 670);
            }
        }
    }

    public static void drawWallet(Graphics2D g2d) {
        g2d.setFont(new Font("Monospaced", Font.BOLD, 40));
        g2d.setColor(Color.BLACK);
        g2d.drawString("$" + wallet, 80, 50);
    }

    public static void drawLives (Graphics g2d) {
        g2d.setFont(new Font("Monospaced", Font.PLAIN, 30));
        if (livesFlashFrames > 0) {
            g2d.setColor(Color.RED);
            livesFlashFrames--;
        }
        else {
            g2d.setColor(Color.BLACK);
        }
        g2d.drawImage(heart, 630, 25, 30, 30, null);
        g2d.drawString("" + lives, 665, 50);
    }

    public static void drawWaveCounter(Graphics2D g2d) {
        g2d.setFont(new Font("Monospaced", Font.BOLD, 30));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Wave " + (currentWave + 1) + "/7", 85, 85);
    }

    public static void drawWaveButton(Graphics2D g2d) {
        if (!waveActive && !gameWon && !gameOver) {
            g2d.setColor(Color.GRAY);
            g2d.fillOval(20, 15, 50, 50);
            g2d.setFont(new Font("Monospaced", Font.BOLD, 30));
            g2d.setColor(new Color(214, 213, 210));
                g2d.drawString("▶", 33, 50);
        }
        if (waveActive && currentWave >= 0) {
            g2d.setColor(new Color(80, 80, 80));
            g2d.fillOval(20, 15, 50, 50);
            g2d.setFont(new Font("Monospaced", Font.BOLD, 30));
            g2d.setColor(new Color(170, 170, 170));
            g2d.drawString("▶", 33, 50);
        }
    }


    public static boolean isWaveCleared() {
        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i][3] == 1 || enemies[i][3] == 2) {
                return false;
            }
        }
        return true;
    }

    public static void drawWinScreen(Graphics2D g2d) {
        if (!gameWon){
            return;
        }
        g2d.setColor(new Color(0, 0, 0, 150));
        g2d.fillRect(0, 0, WIDTH, HEIGHT);
        g2d.setFont(new Font("Monospaced", Font.BOLD, 80));
        g2d.setColor(Color.YELLOW);
        g2d.drawString("YOU WIN!", WIDTH/2 - 220, HEIGHT/2 - 20);
        g2d.setFont(new Font("Monospaced", Font.PLAIN, 30));
        g2d.setColor(Color.WHITE);
        g2d.drawString("All waves cleared!", WIDTH/2 - 200, HEIGHT/2 + 50);

        g2d.setColor(new Color(255, 255, 255, 200));
        g2d.fillRoundRect(WIDTH/2 - 140, HEIGHT/2 + 80, 200, 50, 20, 20);
        g2d.setFont(new Font("Monospaced", Font.BOLD, 25));
        g2d.setColor(Color.BLACK);
        g2d.drawString("RESTART", WIDTH/2 - 93, HEIGHT/2 + 113);
    }

    public static void drawGameOverScreen(Graphics2D g2d) {
        if (lives > 0 || gameWon){
            return;
        }
        g2d.setColor(new Color(0, 0, 0, 150));
        g2d.fillRect(0, 0, WIDTH, HEIGHT);
        g2d.setFont(new Font("Monospaced", Font.BOLD, 80));
        g2d.setColor(Color.RED);
        g2d.drawString("GAME OVER", WIDTH/2 - 250, HEIGHT/2 - 20);
        g2d.setFont(new Font("Monospaced", Font.PLAIN, 30));
        g2d.setColor(Color.WHITE);
        g2d.drawString("All lives lost!", WIDTH/2 - 180, HEIGHT/2 + 50);

        g2d.setColor(new Color(255, 255, 255, 200));
        g2d.fillRoundRect(WIDTH/2 - 140, HEIGHT/2 + 80, 200, 50, 20, 20);
        g2d.setFont(new Font("Monospaced", Font.BOLD, 25));
        g2d.setColor(Color.BLACK);
        g2d.drawString("RESTART", WIDTH/2 - 93, HEIGHT/2 + 113);
    }


    public static void restart() {
        wallet = 120;
        lives = 15;
        livesFlashFrames = 0;
        currentWave = -1;
        waveActive = false;
        gameWon = false;
        gameOver = false;
        enemies = new int[0][0];
        placedTurrets.clear();
        loadWaves("waves.txt");
    }

    public static void loadWaves(String filename){
        try {
            java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(filename));
            String[] lines = new String[156];
            int lineCount = 0;
            String line = br.readLine();
            while (line != null) {
                lines[lineCount++] = line.trim();
                line = br.readLine();
            }
            br.close();

            allWaves = new int[7][][];
            int[] enemyCounts = new int[7];
            int waveIndex = -1;
            for (int i = 0; i < lineCount; i++) {
                if (lines[i].startsWith("wave")) {
                    waveIndex++;
                    if (waveIndex >= 7) break;
                } 
                else if (!lines[i].isEmpty() && waveIndex >= 0 && waveIndex < 7) {
                    enemyCounts[waveIndex]++;
                }
            }
            for (int i = 0; i < 7; i++) {
                allWaves[i] = new int[enemyCounts[i]][8];
            }
            waveIndex = -1;
            int[] enemyIndex = new int[7];
            for (int i = 0; i < lineCount; i++) {
                if (lines[i].startsWith("wave")) {
                    waveIndex++;
                    if (waveIndex >= 7) break;
                } else if (!lines[i].isEmpty() && waveIndex >= 0 && waveIndex < 7) {
                    String[] parts = lines[i].split(" ");
                    for (int j = 0; j < 8; j++) {
                        allWaves[waveIndex][enemyIndex[waveIndex]][j] = Integer.parseInt(parts[j]);
                    }
                    enemyIndex[waveIndex]++;
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading waves: " + e.getMessage());
        }
    }   

    public void mouseMoved(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();

        turretLeft = mouseX-TURRET_SIZE/2;
        turretTop = mouseY-TURRET_SIZE/2;
        turretRight = mouseX+TURRET_SIZE/2;
        turretBottom = mouseY+TURRET_SIZE/2;
        turretCol1 = turretLeft/TILE_SIZE;
        turretRow1 = turretTop/TILE_SIZE;
        turretCol2 = turretRight/TILE_SIZE;
        turretRow2 = turretBottom/TILE_SIZE;

        if (isShopOpen) {
            if (mouseX >= WIDTH-110 && mouseX <= WIDTH-30 && mouseY >= 130 && mouseY <= 190) {
                hoverTurret = 1;
            }
            else if (mouseX >= WIDTH-110 && mouseX <= WIDTH-30 && mouseY >= 290 && mouseY <= 350) {
                hoverTurret = 2;
            }
            else if (mouseX >= WIDTH-110 && mouseX <= WIDTH-30 && mouseY >= 460 && mouseY <= 520) {
                hoverTurret = 3;
            }
            else {
                hoverTurret = 0;
            }
        }
    }


    public void mouseDragged(MouseEvent e) {}


    public void mousePressed(MouseEvent e) {
        int clickedX = e.getX();
        int clickedY = e.getY();
        if ((gameWon || gameOver) && clickedX >= WIDTH/2 - 140 && clickedX <= WIDTH/2 + 60 && clickedY >= HEIGHT/2 + 80 && clickedY <= HEIGHT/2 + 130) {
            restart();
            return;
        }
        if (isShopOpen == false){
            if (clickedX >= 20 && clickedX <= 60 && clickedY >= 15 && clickedY <= 55 && !waveActive && !gameWon && !gameOver) {
                currentWave++;
                enemies = allWaves[currentWave];
                waveActive = true;
            }
            else if (clickedX >= WIDTH-40 && clickedY >= (HEIGHT/2)-40 && clickedY <= (HEIGHT/2) + 30 && !isTurretSelected) {
                isShopOpen = true;
            }
        }
        else {
            if (clickedX >= WIDTH-190 && clickedX <= WIDTH-150 && clickedY >= (HEIGHT/2) - 40 && clickedY <= (HEIGHT/2) + 30) {
                isShopOpen = false;
            }
            else if (clickedX >= WIDTH-110 && clickedX <= WIDTH-30 && clickedY >= 140 && clickedY <= 220) {
                currentTurret = 1;
                isTurretSelected = true;
                isShopOpen = false;
                justSelected = true;
            }
            else if (clickedX >= WIDTH-110 && clickedX <= WIDTH-30 && clickedY >= 290 && clickedY <= 350) {
                currentTurret = 2;
                isTurretSelected = true;
                isShopOpen = false;
                justSelected = true;
            }
            else if (clickedX >= WIDTH-110 && clickedX <= WIDTH-30 && clickedY >= 460 && clickedY <= 520) {
                currentTurret = 3;
                isTurretSelected = true;
                isShopOpen = false;
                justSelected = true;
            }
        }
    }

    public void mouseReleased(MouseEvent e) {}

    public void mouseClicked(MouseEvent e) {
        if (justSelected == true){
            justSelected = false;
            return;
        }

        boolean clickedGarbage = (mouseX >= binX && mouseX <= binX + binW && mouseY >= binY && mouseY <= binY + binH);

        if (clickedGarbage && isTurretSelected) {
            isTurretSelected = false;
            currentTurret = 0;
            cantPlace = false;
            return;
        }

        if (isTurretSelected && !isShopOpen && !cantPlace && !overlapsPlacedTurret(turretLeft, turretTop)){
            placedTurrets.add(new int[]{turretLeft, turretTop, currentTurret, 0, 0, 0}); 

            if (currentTurret == 1){
                wallet -= 50;
            }
            else if (currentTurret == 2){
                wallet -= 100;
            }
            else if (currentTurret == 3){
                wallet -= 150;
            }

            isTurretSelected = false;
            currentTurret = 0;
        }
    }

    public void mouseEntered(MouseEvent e) {}

    public void mouseExited(MouseEvent e) {}
}