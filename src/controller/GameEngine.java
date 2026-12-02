package controller;

import acm.program.GraphicsProgram;
import acm.graphics.GCanvas;
import config.GameConstants;
import model.Game;
import model.GameState;
import model.Ball;
import model.Paddle;
import model.Brick;
import view.BreakoutCanvas;
import storage.InMemoryScoreStorage;
import java.awt.event.KeyEvent;
import storage.HighScoreStorage;
import storage.FileScoreStorage;

//می خوایم کلاس انجین علاوه بر امکاناتی که خودمون براش مینویسیم امکانات آماده گرفیکزپروگرم رو هم داشته باشه
public class GameEngine extends GraphicsProgram {

    public static final int APPLICATION_WIDTH = GameConstants.canvasWidth;
    public static final int APPLICATION_HEIGHT = GameConstants.canvasHeight;

    private HighScoreStorage memoryStorage;
    private HighScoreStorage fileStorage;

    private boolean fileStorageActive;
    private boolean sPressed;
//می خوایم اینا رو بیاریم و یجورایی بهم وصلشون کنیم
    private Game game;
    private BreakoutCanvas canvas;

//وضعیت فشردن کلیدها
    private boolean leftPressed;
    private boolean rightPressed;
    private boolean spacePressed;
    private boolean pPressed;
    private boolean rPressed;


    //بخش اول: ساخت صفحه گرافیکی مخصوص بازی

    //با Override متد کلاس والد یعنی GraphicsProgram رو بازنویسی می‌کنیم
    //تا به جای ساخت GCanvas معمولی، صفحه گرافیکی خودمون ساخته بشه
    //چون BreakoutCanvas از GCanvas ارث‌بری کرده، می‌تونیم اون رو به عنوان GCanvas برگردونیم
// شی میسازه و بر میگردونه
    @Override
    protected GCanvas createGCanvas(){
        return new BreakoutCanvas();
    }


    //بخش دوم: آماده‌سازی اولیه بازی

    @Override
    public void init(){
        getMenuBar().setVisible(false);

        memoryStorage = new InMemoryScoreStorage();

        fileStorage = new FileScoreStorage(GameConstants.highScoreFileName);

        game = new Game(memoryStorage);

        fileStorageActive = false;

//دریافت صفحه گرافیکی
//دلیل تبدیل: چون نوع خروجی متد getGCanvas() در کتابخانه ACM از نوع GCanvas است، ولی صفحه‌ای که ما قبلاً ساختیم واقعاً از نوع BreakoutCanvas است.
        canvas = (BreakoutCanvas) getGCanvas();

//چون کتابخانه ای سی ام به صورت پیش فرض هنگام تغییر اشکال گرافیکی، درخواست رسم مجدد صفحه رو انجام میده و ما میخوایم که صفحه یکجا نمایش داده بشه نه اینکه با اضافه شدن هر شکل، جداگانه صفحه به روزرسانی بشه
        canvas.setAutoRepaintFlag(false);
        canvas.setFocusable(true);

        addKeyListeners();

//آماده کردن تصویر بازی
        canvas.render(game, fileStorageActive);
//رسم دوباره صفحه گرافیکی
        canvas.repaint();
    }


//بخش سوم: حلقه اصلی بازی

    @Override
    public void run(){

//درخواست دادن تمرکز کیبورد به صفحه بازی
        canvas.requestFocusInWindow();

        while (true){

            long startTime = System.currentTimeMillis();

            updateFrame();

//هر دور حلقه وایل باید حدودا 1000/60=16.67 میلی ثانیه طول بکشه و تصویر رو آپدیت کنه
            double delay = GameConstants.millisecondsPerSecond/ GameConstants.ticksPerSecond;

            double remainingTime = delay - (System.currentTimeMillis() - startTime);

            if (remainingTime > 0){
                pause(remainingTime);
            }
        }
    }


    //به‌روزرسانی و رسم هر فریم

    private synchronized void updateFrame(){

//به روزرسانی موقعیت توپ، سکو و وضعیت بازی
        updateGame();
//آماده سازی تصویر جدید بازی
        canvas.render(game, fileStorageActive);
//درخواست نمایش تصویر جدید
        canvas.repaint();
    }


    //بخش چهارم: تشخیص فشرده شدن کلیدهای کیبورد

    @Override
    public synchronized void keyPressed(KeyEvent e){

        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT){
            leftPressed = true;
        }

        else if (key == KeyEvent.VK_RIGHT){
            rightPressed = true;
        }

        else if (key == KeyEvent.VK_SPACE){

            if (!spacePressed && game.getState() == GameState.ready){
                game.getBall().launch();
                game.setState(GameState.running);
            }

            spacePressed = true;
        }

        else if (key == KeyEvent.VK_P){

            if (!pPressed){

                if (game.getState() == GameState.running){
                    game.setState(GameState.paused);
                }

                else if (game.getState() == GameState.paused){
                    game.setState(GameState.running);
                }
            }

            pPressed = true;
        }

        else if (key == KeyEvent.VK_R){
            if (!rPressed){
                game.reset();
            }

            rPressed = true;
        }

        else if (key == KeyEvent.VK_S){
            if (!sPressed){
                switchStorage();
            }

            sPressed = true;
        }
    }


    //بخش پنجم: تشخیص رها شدن کلیدها

    @Override
    public synchronized void keyReleased(KeyEvent e){

        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT){
            leftPressed = false;
        }

        else if (key == KeyEvent.VK_RIGHT){
            rightPressed = false;
        }

        else if (key == KeyEvent.VK_SPACE){
            spacePressed = false;
        }

        else if (key == KeyEvent.VK_P){
            pPressed = false;
        }

        else if (key == KeyEvent.VK_R){
            rPressed = false;
        }

        else if (key == KeyEvent.VK_S){
            sPressed = false;
        }
    }


    //بخش ششم: به‌روزرسانی بازی بر اساس وضعیت فعلی

    private void updateGame(){

        if (game.getState() == GameState.ready){

            movePaddle();

            game.getBall().attachToPaddle(game.getPaddle());
        }

        else if (game.getState() == GameState.running){

            movePaddle();

            game.getBall().move();

            checkWallCollision();

            checkPaddleCollision();

            if (game.getBall().getY() + game.getBall().getDiameter()
                    > GameConstants.canvasHeight){

                handleLostLife();

                return;
            }

            checkBrickCollision();

            if (game.allBricksDestroyed()){

                game.setState(GameState.victory);

                game.getBall().setVx(0);
                game.getBall().setVy(0);

                game.updateHighScore();
            }
        }
    }


    //بخش هفتم: حرکت سکو

    private void movePaddle(){

        Paddle paddle = game.getPaddle();

        if (leftPressed && !rightPressed){
            paddle.moveLeft();
        }

        else if (rightPressed && !leftPressed){
            paddle.moveRight();
        }
    }


    //بخش هشتم: برخورد توپ با دیواره‌ها

    private void checkWallCollision(){

        Ball ball = game.getBall();

//برخورد با دیواره چپ

        if (ball.getX() <= 0){

            ball.setX(0);

            if (ball.getVx() < 0){
                ball.reverseX();
            }
        }


//برخورد با دیواره راست

        else if (ball.getX() + ball.getDiameter()
                >= GameConstants.canvasWidth){

            ball.setX(GameConstants.canvasWidth - ball.getDiameter());

            if (ball.getVx() > 0){
                ball.reverseX();
            }
        }


//برخورد با دیواره بالایی

        if (ball.getY() <= GameConstants.hudHeight){

            ball.setY(GameConstants.hudHeight);

            if (ball.getVy() < 0){
                ball.reverseY();
            }
        }
    }


//بخش نهم: تشخیص برخورد توپ با سکو

    private void checkPaddleCollision(){

        Ball ball = game.getBall();
        Paddle paddle = game.getPaddle();

        double ballBottom = ball.getY() + ball.getDiameter();

        double previousBottom = ballBottom - ball.getVy();

        if (ball.getVy() > 0
                && previousBottom <= paddle.getY()
                && ballBottom >= paddle.getY()
                && ball.getX() + ball.getDiameter() > paddle.getX()
                && ball.getX() < paddle.getX() + paddle.getWidth()){

            bounceOffPaddle();
        }
    }


//بخش دهم: بازتاب زاویه‌دار توپ از سکو

    private void bounceOffPaddle(){

        Ball ball = game.getBall();
        Paddle paddle = game.getPaddle();

//محاسبه مرکز توپ و سکو

        double paddleCenter = paddle.getX() + paddle.getWidth() / 2.0;

        double ballCenter = ball.getX() + ball.getRadius();

        double deltaX = ballCenter - paddleCenter;

        double halfWidth = paddle.getWidth() / 2.0;


//محاسبه فاصله نسبی محل برخورد از مرکز سکو

        double offset = deltaX / halfWidth;

        offset = Math.max(-1.0, Math.min(1.0, offset));


//محاسبه زاویه بازتاب و اندازه سرعت توپ

        double angle = offset
                * Math.toRadians(GameConstants.maxBounceAngle);

        double speed = Math.hypot(ball.getVx(), ball.getVy());


//تعیین سرعت جدید افقی و عمودی توپ

        ball.setVx(speed * Math.sin(angle));

        ball.setVy(-Math.abs(speed * Math.cos(angle)));


//جلوگیری از گیر کردن توپ داخل سکو

        ball.setY(paddle.getY() - ball.getDiameter());
    }


//بخش یازدهم: کم شدن تعداد جان‌ها

    private void handleLostLife(){

        game.loseLife();

        if (game.getLives() > 0){

            game.getBall().attachToPaddle(game.getPaddle());

            game.setState(GameState.ready);
        }

        else {

            game.setState(GameState.gameOver);

            game.getBall().setVx(0);
            game.getBall().setVy(0);

            game.updateHighScore();
        }
    }


//بخش دوازدهم: تشخیص برخورد توپ با آجرها

    private void checkBrickCollision(){

        Ball ball = game.getBall();
        Brick[][] bricks = game.getBricks();

        for (int i = 0; i < GameConstants.brickRows; i++){

            for (int j = 0; j < GameConstants.brickColumns; j++){

                Brick brick = bricks[i][j];

                if (brick.isDestroyed()){
                    continue;
                }


//محاسبه میزان همپوشانی توپ و آجر در محور افقی

                double overlapX = Math.min(
                        ball.getX() + ball.getDiameter(),
                        brick.getX() + brick.getWidth()
                ) - Math.max(ball.getX(), brick.getX());


//محاسبه میزان همپوشانی توپ و آجر در محور عمودی

                double overlapY = Math.min(
                        ball.getY() + ball.getDiameter(),
                        brick.getY() + brick.getHeight()
                ) - Math.max(ball.getY(), brick.getY());


//اگر در هر دو محور همپوشانی داشته باشیم، برخورد رخ داده

                if (overlapX > 0 && overlapY > 0){
                    brick.hit();

                    if (brick.isDestroyed()){
                        game.addScore();
                    }

//بازتاب در محوری که همپوشانی کمتری دارد

                    if (overlapX < overlapY){

                        ball.reverseX();

                        if (ball.getX() + ball.getRadius()
                                < brick.getX() + brick.getWidth() / 2.0){

                            ball.setX(brick.getX() - ball.getDiameter());
                        }

                        else {
                            ball.setX(brick.getX() + brick.getWidth());
                        }
                    }

                    else {

                        ball.reverseY();

                        if (ball.getY() + ball.getRadius()
                                < brick.getY() + brick.getHeight() / 2.0){

                            ball.setY(brick.getY() - ball.getDiameter());
                        }

                        else {
                            ball.setY(brick.getY() + brick.getHeight());
                        }
                    }

                    return;
                }
            }
        }
    }

//تعویض روش ذخیره سازی رکورد
    private void switchStorage(){
        if (fileStorageActive){
            game.setStorage(memoryStorage);
            fileStorageActive = false;
        }

        else{
            game.setStorage(fileStorage);
            fileStorageActive = true;
        }
    }
}