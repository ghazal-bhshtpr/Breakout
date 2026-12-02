package model;
import config.GameConstants;

public class Brick{
    private final int x;
    private final int y;
    private int remainingHits;

    public Brick(int newX, int newY, int newHits){
        x = newX;
        y = newY;
        remainingHits = newHits;
    }

    public void hit(){
        if (!isDestroyed()){
            remainingHits--;
        }
    }

    public boolean isDestroyed(){
        return remainingHits == 0;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }

    public int getHeight(){
        return GameConstants.brickHeight;
    }

    public int getWidth(){
        return GameConstants.brickWidth;
    }

//برای تعیین رنگ در بخش view
    public int getRemainingHits(){
    return remainingHits;
    }
}
