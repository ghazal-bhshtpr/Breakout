package model;
import config.GameConstants;

public class Ball{
    private double x;
    private double y;
    private double vx;
    private double vy;

//این متد یک شی از کلاس Paddle دریافت می‌کند.
    public void attachToPaddle(Paddle paddle) {
        x = paddle.getX() + paddle.getWidth()/2.0 - GameConstants.ballRadius;
        y = paddle.getY() - GameConstants.ballDiameter;
        vx=0;
        vy=0;
    }

    public void launch(){
        vx=0;
        vy=-GameConstants.ballSpeed;
    }

    public void move(){
        x = x + vx;
        y= y + vy;
    }

//برای هر متد یک مسئولیت، پس برای رعایت اصل تک مسئولیتی متدهای جدا از move تعریف می‌کنیم
    public void reverseX(){
        vx=-vx;
    }

    public void reverseY(){
        vy=-vy;
    }

    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }

    public double getVx(){
        return vx;
    }

    public double getVy(){
        return vy;
    }

//صرفا برای یکپارچگی Getterهای بعدی را نیز تعریف می‌کنیم//
    public double getDiameter(){
        return GameConstants.ballDiameter;
    }

    public double getRadius(){
        return GameConstants.ballRadius;
    }

    public void setX(double newX){
        x=newX;
    }

    public void setY(double newY){
        y=newY;
    }

    public void setVx(double newVx){
        vx=newVx;
    }

    public void setVy(double newVy){
        vy=newVy;
    }
}

