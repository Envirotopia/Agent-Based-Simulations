/*
file name:      AgentSimulation.java
Authors:        Colin Maloney
last modified:  03/11/2026

How to run:     java AgentSimulation
*/

import java.util.Random;

public class AgentSimulation {
    public static int runExpt(int N) throws InterruptedException{
        Landscape scape = new Landscape(500, 500);
        int numMoved = 1;
        Random r = new Random();

        for (int i = 0; i < N; i++) {
            double x = r.nextDouble(0, scape.getWidth());
            double y = r.nextDouble(0, scape.getHeight());
            SocialAgent a = new SocialAgent(x, y, 25);
            scape.addAgent(a);
        }

        LandscapeDisplay display = new LandscapeDisplay(scape);
        int simRan = 0;
        while(numMoved>0&&simRan<5000){
            numMoved = scape.updateAgents();
            display.repaint();
            Thread.sleep(1);
            simRan++;
        }
        return simRan;
    }

    public static void main(String[] args) throws InterruptedException{
        // check for command line arguments
        if(args == null || args.length < 1){
            System.out.println("You must input one command line argument of type int to represent the number of agents.");
            return;
        }
        int n = Integer.parseInt(args[0]);
        int simRan = runExpt(n);
        System.out.println("Simulation ran " + simRan + " times.");
    }
}
