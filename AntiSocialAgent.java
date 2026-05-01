/*
file name:      AntiSocialAgent.java
Authors:        Colin Maloney
last modified:  03/10/2026

How to run:     This is a class definition for AntiSocialAgent. So it is not meant to be run on its own.
*/

import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;

public class AntiSocialAgent extends Agent{
    
    public AntiSocialAgent(double x0, double y0, int radius) {
        super( x0, y0 , radius );
    }

    @Override
    public void draw(Graphics g){
        /* 
        Draws the agent as a red circle. If the agent has moved, draw it as a lighter red circle.
        */
        if(!moved) g.setColor(new Color(255, 0, 0));
        else g.setColor(new Color(255, 125, 125));

        g.fillOval((int) getX(), (int) getY(), 5, 5);
    }

    @Override
    public void updateState(Landscape scape){
        LinkedList<Agent> neighbors = scape.getNeighbors(this.getX(), this.getY(), this.getRadius());
        Random random = new Random();

        if(neighbors.size > 1){
            int ranNum = random.nextInt(-10, 10);
            int ranNum2 = random.nextInt(-10, 10);
            double x1 = this.getX()+ranNum;
            double y1 = this.getY()+ranNum2;
            if((x1)<=scape.width&&(x1)>=0){
                this.setX(x1);
                this.moved = true;
            }
            if((y1)<=scape.height&&(y1)>=0){
                this.setY(y1);
                this.moved = true;
            }
        }
    }
}
