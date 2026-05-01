/*
file name:      Landscape.java
Authors:        Colin Maloney
last modified:  03/10/2026

How to run:     This is a class definition for Landscape. So it is not meant to be run on its own.
*/

import java.awt.Graphics;
import java.util.Random;

public class Landscape {
    protected int width;
    protected int height;
    protected LinkedList<Agent> agents;

    public Landscape(int w, int h){
        this.width = w;
        this.height = h;
        this.agents = new LinkedList<Agent>();
    }

    public int getHeight(){
        return this.height;
    }

    public int getWidth(){
        return this.width;
    }

    public void addAgent( Agent a ){
        this.agents.add(a);
    }

    public String toString(){
        return "Number of agents: "+this.agents.size;
    }

    public LinkedList<Agent> getNeighbors(double x0, double y0, double radius){
        /* 
        Returns a list of all agents within the specified radius of the given coordinates.
        */
        LinkedList<Agent> printAgents = new LinkedList<Agent>();
        for(int i = 0; i<agents.size; i++){
            double x = agents.get(i).getX();
            double y = agents.get(i).getY();
            if(Math.sqrt(Math.pow((x0-x), 2)+Math.pow((y0-y), 2))<=radius){
                printAgents.add(agents.get(i));
            }
        }
        return printAgents;
    }

    public void draw(Graphics g){
        for(int i=0; i<agents.size; i++){
            agents.get(i).draw(g);
        }
    }

    public int updateAgents(){
        /* 
        Updates the state of all agents in the landscape. Returns the number of agents that moved.
        */
        Random r = new Random();
        int index = r.nextInt(0,agents.size);
        // get the x, y and radius of the agent at the index and then remove it from the landscape
        double x= agents.get(index).x;
        double y= agents.get(index).y;
        int radius = agents.get(index).radius;
        agents.remove(index);

        // creating an AntisocialAgent using the x, y, and radius fields above.
        AntiSocialAgent aSocial = new AntiSocialAgent(x, y, radius);
        this.agents.add(aSocial);

        int numMoved = 0;
        for (int i = 0; i < agents.size; i++) {
            agents.get(i).updateState(this);
            if(agents.get(i).moved){
                numMoved++;
            }
        }
        return numMoved;
    }
}
