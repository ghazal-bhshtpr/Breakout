package model;
import config.GameConstants;

public class Brick{
    private final int x;
    private final int y;
    private boolean destroyed;

    public Brick(int newX, int newY){
        x= newX;
        y= newY;
    }

    public void hit(){
        destroyed=true;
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

    public boolean isDestroyed(){
        return destroyed;
    }
}
