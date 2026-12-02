package view;
import acm.graphics.*;
import config.GameConstants;
import model.Paddle;
import model.Ball;
import model.Brick;
import model.Game;
import model.GameState;
import config.ViewConstants;

//extends برای ارث بری هست که در واقع یه کلاس می‌سازیم که بتونه از امکانات یه کلاس دیگه استفاده کنه
//جی کنوس کلاس والد هست و از قبل در کتابخونه ای سی ام نوشته شده
//فرقش با interface این هست که با extends یه سری کلاس آماده داریم که لازم نیست دوباره بدنه‌شون رو بنویسیم

public class BreakoutCanvas extends GCanvas {
    public BreakoutCanvas(){
        setBackground(ViewConstants.backgroundColor);
    }

    public void drawPaddle(Paddle paddle){
        GRect paddleRect = new GRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());
        paddleRect.setFilled(true);
        paddleRect.setColor(ViewConstants.paddleColor);
        add(paddleRect);
    }

    public void drawBall(Ball ball) {
        GOval ballCirc = new GOval(ball.getX(), ball.getY(), ball.getDiameter(), ball.getDiameter());
        ballCirc.setFilled(true);
        ballCirc.setColor(ViewConstants.ballColor);
        add(ballCirc);
    }

    public void drawBrick(Brick[][] bricks){
        for (int i=0; i<GameConstants.brickRows ; i++){
            for (int j=0; j<GameConstants.brickColumns ; j++){
                if (!bricks[i][j].isDestroyed()){
                    GRect brickRect= new GRect(bricks[i][j].getX(), bricks[i][j].getY(), GameConstants.brickWidth, GameConstants.brickHeight);
                    brickRect.setFilled(true);

//تعیین رنگ آجر بر اساس تعداد ضربه های باقی مانده
                if (bricks[i][j].getRemainingHits() == GameConstants.brickInitialHits){
                    brickRect.setColor(ViewConstants.brickColor);
                }
                else{
                    brickRect.setColor(ViewConstants.damagedBrickColor);
                }

                    add(brickRect);
                }
            }
        }
    }

    public void render(Game game, boolean fileStorageActive){
        removeAll();

        //پدل ها در دو متد جداگانه تعریف شده اند پس قاطی نمیشوند
        //دوره شود
        Paddle paddle = game.getPaddle();
        Ball ball = game.getBall();
        Brick[][] bricks = game.getBricks();

        drawPaddle(paddle);
        drawBall(ball);
        drawBrick(bricks);

//چون ورودی هر متد رو بر اساس اطلاعاتی که برای انجام وظیفه‌اش نیاز داره مشخص می‌کنیم مینویسم گیم و نه هاشیودی
        drawHUD(game, fileStorageActive);
        drawStateMessage(game);
    }

    public void drawHUD(Game game, boolean fileStorageActive){
//ساخت پس زمینه نوار وضعیت
        GRect hudRect = new GRect(0, 0, GameConstants.canvasWidth, GameConstants.hudHeight);
        hudRect.setFilled(true);
        hudRect.setColor(ViewConstants.hudColor);
        add(hudRect);

        String storageMode;
        if (fileStorageActive){
            storageMode = "File";
        }
        else{
            storageMode = "Memory";
        }

        GLabel score = new GLabel("Score: " + game.getScore());
        GLabel lives = new GLabel("Lives: " + game.getLives());
        GLabel highScore = new GLabel("High Score: " + game.getHighScore() + " | " + storageMode + " (S)");

//تعیین رنگ متن ها
        score.setColor(ViewConstants.textColor);
        lives.setColor(ViewConstants.textColor);
        highScore.setColor(ViewConstants.textColor);

//تعیین فونت متن ها
        score.setFont(ViewConstants.hudFont);
        lives.setFont(ViewConstants.hudFont);
        highScore.setFont(ViewConstants.hudFont);

//مشخص کردن مختصات افقی هر متن
        double scoreX = GameConstants.hudTextX;
        double livesX = (GameConstants.canvasWidth - lives.getWidth()) / 2.0;
        double highScoreX = GameConstants.canvasWidth - highScore.getWidth() - GameConstants.hudTextX;

//اضافه کردن متن ها به صفحه
        add(score, scoreX, GameConstants.hudTextY);
        add(lives, livesX, GameConstants.hudTextY);
        add(highScore, highScoreX, GameConstants.hudTextY);
    }

    public void drawStateMessage(Game game){

        String text = "";

        if (game.getState() == GameState.ready){
            text = "Press SPACE to start";
        }
        else if (game.getState() == GameState.paused){
            text = "Paused - Press P to resume";
        }
        else if (game.getState() == GameState.gameOver){
            text = "Game Over - Press R to restart";
        }
        else if (game.getState() == GameState.victory){
            text = "You Win! Score: " + game.getScore() + " - Press R to restart";
        }

        if (!text.equals("")){
            GLabel message = new GLabel(text);

            message.setColor(ViewConstants.textColor);
            message.setFont(ViewConstants.messageFont);
            
            double messageX = (GameConstants.canvasWidth - message.getWidth()) / 2.0;
            double messageY = GameConstants.canvasHeight / 2.0;

            add(message, messageX, messageY);
        }
    }
}