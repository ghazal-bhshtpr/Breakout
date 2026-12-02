package config;

public class GameConstants {
    public static final int canvasWidth = 800;
    public static final int canvasHeight = 600;
    
    public static final int paddleWidth = 100;
    public static final int paddleHeight = 15;
    public static final int paddleY = 545;
    public static final int paddleSpeed = 8;

    public static final double ballDiameter = 16.0;
    public static final double ballRadius = ballDiameter/2.0;
    public static final double ballSpeed = 6.0;

    public static final int brickRows = 5;
    public static final int brickColumns=8;
    public static final int brickWidth=85;
    public static final int brickHeight=25;
    public static final int brickGap=6;
    public static final int brickStartY=60;
    public static final int brickStartX=39;
    public static final int brickPoint=100;

    public static final int initialLives=3;

    public static final int hudHeight = 35;
    public static final int hudTextX = 10;
    public static final int hudTextY = 25;

    public static final int ticksPerSecond = 60;
    public static final double millisecondsPerSecond = 1000.0;
    public static final double maxBounceAngle = 60.0;

    public static final int brickInitialHits = 2;
    public static final int normalBrickHits = 1;
    public static final int resistantBrickRows = 2;

    public static final String highScoreFileName = "highscore.txt";
}

