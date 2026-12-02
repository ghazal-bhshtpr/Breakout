package model;
import config.GameConstants;
import storage.HighScoreStorage;

//کلاسی که مسئول کل بازی و آماده کردن اجزای اون هست رو می‌سازیم
public class Game {
    private Paddle paddle;
    private Ball ball;
    private Brick[][] bricks;
    private GameState state;
    private int score;
    private int lives;
    private HighScoreStorage storage;
    private int highScore;

    public Game(HighScoreStorage newStorage){
        storage = newStorage;
        highScore = storage.loadHighScore();
        reset();
    }

//حالت اولیه شروع بازی رو مشخص کردم
    public void reset(){
        paddle = new Paddle();
        ball = new Ball();
        ball.attachToPaddle(paddle);
        state=GameState.ready;
        score=0;
        lives= GameConstants.initialLives;

            bricks = new Brick[GameConstants.brickRows][GameConstants.brickColumns];
            for (int i=0 ; i<GameConstants.brickRows; i++){
                int y = GameConstants.brickStartY + i * (GameConstants.brickHeight + GameConstants.brickGap);
                for (int j=0; j <GameConstants.brickColumns; j++){
                    int x = GameConstants.brickStartX + j * (GameConstants.brickWidth + GameConstants.brickGap);
//مرور شود
//تعیین مقاومت آجر بر اساس شماره ردیف
                if (i < GameConstants.resistantBrickRows){
                    bricks[i][j] = new Brick(x, y, GameConstants.brickInitialHits);
                }
                else{
                    bricks[i][j] = new Brick(x, y, GameConstants.normalBrickHits);
                }
                }
            }
    }

    public Paddle getPaddle() {
        return paddle;
    }

    public Ball getBall() {
        return ball;
    }

    public Brick[][] getBricks() {
        return bricks;
    }

    public GameState getState() {
        return state;
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    public void addScore() {
        score = score + GameConstants.brickPoint;
    }

    public void loseLife() {
        lives --;
    }

    public void setState(GameState newState){
        state = newState;
    }

    public boolean allBricksDestroyed(){
        for (int i=0 ; i<GameConstants.brickRows; i++){
            for (int j=0 ; j<GameConstants.brickColumns; j++){
                if (!bricks[i][j].isDestroyed()){
                    return false;
                }
            }
        }
        return true;
    }

    public int getHighScore(){
        return highScore;
    }

    public void updateHighScore(){
        if (score > highScore){
            highScore = score;
            storage.saveHighScore(highScore);
        }
    }

//تغییر روش ذخیره سازی رکورد
    public void setStorage(HighScoreStorage newStorage){
        storage = newStorage;
        highScore = Math.max(highScore, storage.loadHighScore());
        storage.saveHighScore(highScore);
    }
}