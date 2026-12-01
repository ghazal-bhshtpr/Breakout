package model;
import config.GameConstants;

public class Paddle{
    private int x = (GameConstants.canvasWidth-GameConstants.paddleWidth)/2; 
    private final int initialX = x;

    public void moveLeft() {
        x = x - GameConstants.paddleSpeed;
        if (x<0) {
            x=0;
        }
    }

    public void moveRight() {
        x = x + GameConstants.paddleSpeed;
        if (x>GameConstants.canvasWidth-GameConstants.paddleWidth) {
            x=GameConstants.canvasWidth-GameConstants.paddleWidth;
        }
    }

    public int getX(){
        return x;
    }

//این سه مورد زیر برای وقتی تعریف شدن که بخوایم مثلا با گرفتن جایزه عرض سک رو زیاد کنیم و گرنه لزوم و اجباری در تعریفشون نداشتیم.

    public int getY(){
        return GameConstants.paddleY;
    }

    public int getWidth(){
        return GameConstants.paddleWidth;
    }

    public int getHeight(){
        return GameConstants.paddleHeight;
    }

    public void reset(){
        x=initialX;
    }
}