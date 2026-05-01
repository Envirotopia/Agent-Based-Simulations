/*
file name:      Agent.java
Authors:        Colin Maloney
last modified:  03/10/2026

How to run:     This is a class definition for agent. So it is not meant to be run on its own.
*/
import java.awt.Graphics;

public abstract class Agent{
    double x;
    double y;
    protected int radius;
    protected boolean moved;

    public Agent(double x0, double y0, int radius){
        this.x = x0;
        this.y =y0;
        this.radius = radius;
    }

    public double getX(){
        return this.x;
    }

    public double getY(){
        return this.y;
    }

    public int getRadius(){
        return this.radius;
    }

    public boolean getMoved(){
        return this.moved;
    }

    public void setX(double x){
        this.x = x;
    }

    public void setY(double y){
        this.y = y;
    }

    public void setRadius(int r){
        this.radius = r;
    }

    @Override
    public String toString(){
        return "("+this.x+", "+this.y+")";
    }

    public abstract void updateState( Landscape scape );

    public abstract void draw(Graphics g);
}
