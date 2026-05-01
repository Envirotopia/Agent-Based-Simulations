/*
file name:      LandscapeTests.java
Authors:        Ike Lage
last modified:  03/04/2025

How to run:     java -ea LandscapeTests
*/

public class LandscapeTests {

    public static double landscapeTests() {

        double score = 0.;

        // case 1: testing Landscape(int, int)
        {
            // set up
            Landscape l1 = new Landscape(2, 4);
            Landscape l2 = new Landscape(10, 10);

            // verify
            System.out.println(l1);
            System.out.println("\n");
            System.out.println(l2);

            // test
            assert l1 != null : "Error in Landscape::Landscape(int, int)";
            assert l2 != null : "Error in Landscape::Landscape(int, int)";
            
            score++;
        }

        // case 2: testing getWidth()
        {

            // set up
            Landscape l1 = new Landscape(2, 4);
            Landscape l2 = new Landscape(10, 10);

            // verify
            System.out.println( l1.getWidth() + " == 2" );
            System.out.println( l2.getWidth() + " == 10" );

            // test
            assert l1.getWidth() == 2 : "Error in Landscape::getWidth()";
            assert l2.getWidth() == 10 : "Error in Landscape::getWidth()";

            score++;
        }

        // case 3: testing getHeight()
        {
            
            // set up
            Landscape l1 = new Landscape(2, 4);
            Landscape l2 = new Landscape(10, 10);

            // verify
            System.out.println( l1.getWidth() + " == 2" );
            System.out.println( l2.getWidth() + " == 10" );

            // test
            assert l1.getWidth() == 2 : "Error in Landscape::getWidth()";
            assert l2.getWidth() == 10 : "Error in Landscape::getWidth()";
            
            score++;
        }

        return score ;
    }

    public static void main(String[] args) {

        System.out.println( landscapeTests() );
    }
}
