/*
file name:      AgentTests.java
Authors:        Colin Maloney
last modified:  03/10/2026

How to run:     java -ea AgentTests
*/

public class AgentTests {

    public static double agentTests() {

        double score = 0. ;

        // case 1: testing SocialAgent( double , double , int ) and AntiSocialAgent( double , double , int )
        {
            SocialAgent a = new SocialAgent(0.0, 0.0, 5);
            AntiSocialAgent b = new AntiSocialAgent(3.0, 4.1, 6);

            // verify
            System.out.println(a + " (0.0, 0.0)");
            System.out.println(b + " (3.0, 4.1)");

            // test
            assert a != null : "Error in SocialAgent::SocialAgent()";
            assert b != null : "Error in AntiSocialAgent()::AntiSocialAgent()";

            score++;
        }

        // case 2: testing getX() for both SocialAgent and AntiSocialAgent
        {
            SocialAgent a = new SocialAgent(0.0, 0.0, 5);
            AntiSocialAgent b = new AntiSocialAgent(3.0, 4.1, 6);

            // verify
            System.out.println(a.getX() + " 0.0");
            System.out.println(b.getX() + " 3.0");

            // test
            assert a.getX() == 0.0 : "Error in SocialAgent::SocialAgent() or SocialAgent::getX()";
            assert b.getX() == 3.0 : "Error in AntiSocialAgent::AntiSocialAgent() or AntiSocialAgent::getX()";

            score++;
        }

        // case 3: testing getY() for both SocialAgent and AntiSocialAgent
        {
            SocialAgent a = new SocialAgent(0.0, 0.0, 5);
            AntiSocialAgent b = new AntiSocialAgent(3.0, 4.1, 6);

            // verify
            System.out.println(a.getY() + " 0.0");
            System.out.println(b.getY() + " 4.1");

            // test
            assert a.getY() == 0.0 : "Error in SocialAgent::SocialAgent() or SocialAgent::getY()";
            assert b.getY() == 4.1 : "Error in AntiSocialAgent::AntiSocialAgent() or AntiSocialAgent::getY()";
            
            score++;
        }

        // case 4: testing getRadius() for both SocialAgent and AntiSocialAgent
        {
            SocialAgent a = new SocialAgent(0.0, 0.0, 5);
            AntiSocialAgent b = new AntiSocialAgent(3.0, 4.1, 6);

            // verify
            System.out.println(a.getRadius() + " 5");
            System.out.println(b.getRadius() + " 6");

            // test
            assert a.getRadius() == 5 : "Error in SocialAgent::SocialAgent() or SocialAgent::getRadius()";
            assert b.getRadius() == 6 : "Error in AntiSocialAgent::AntiSocialAgent() or AntiSocialAgent::getRadius()";

            score++;
        }

        // case 5: testing setX() for both SocialAgent and AntiSocialAgent
        {
            SocialAgent a = new SocialAgent(0.0, 0.0, 5);
            AntiSocialAgent b = new AntiSocialAgent(3.0, 4.1, 6);

            a.setX(4.0);
            b.setX(5.0);

            // verify
            System.out.println(a.getX() + " 4.0");
            System.out.println(b.getX() + " 5.0");

            // test
            assert a.getX() == 4.0 : "Error in SocialAgent::getX() or SocialAgent::setX()";
            assert b.getX() == 5.0 : "Error in AntiSocialAgent::getX() or AntiSocialAgent::setX()";

            score++;
        }

        // case 6: testing setY()  for both SocialAgent and AntiSocialAgent
        {
            SocialAgent a = new SocialAgent(0.0, 0.0, 5);
            AntiSocialAgent b = new AntiSocialAgent(3.0, 4.1, 6);

            a.setY(7.0);
            b.setY(9.0);

            // verify
            System.out.println(a.getY() + " 7.0");
            System.out.println(b.getY() + " 9.0");

            // test
            assert a.getY() == 7.0 : "Error in SocialAgent::getY() or SocialAgent::setY()";
            assert b.getY() == 9.0 : "Error in AntiSocialAgent::getY() or AntiSocialAgent::setY()";

            score++;
        }

        // case 7: testing setRadius()  for both SocialAgent and AntiSocialAgent
        {
            SocialAgent a = new SocialAgent(0.0, 0.0, 5);
            AntiSocialAgent b = new AntiSocialAgent(3.0, 4.1, 6);

            a.setRadius(9);
            b.setRadius(7);

            // verify
            System.out.println(a.getRadius() + " 9");
            System.out.println(b.getRadius() + " 7");

            // test
            assert a.getRadius() == 9 : "Error in SocialAgent::getRadius() or SocialAgent::setRadius()";
            assert b.getRadius() == 7 : "Error in AntiSocialAgent::getRadius() or AntiSocialAgent::setRadius()";

            score++;
        }

        // case 8: testing getMoved()  for both SocialAgent and AntiSocialAgent
        {
            SocialAgent a = new SocialAgent(0.0, 0.0, 5);
            AntiSocialAgent b = new AntiSocialAgent(3.0, 4.1, 6);

            // verify
            System.out.println(a.getMoved()+" == false");
            System.out.println(b.getMoved()+" == false");

            // test
            assert a.getMoved() == false: "Error in SocialAgent::SocialAgent() or SocialAgent::getMoved()";
            assert b.getMoved() == false: "Error in AntiSocialAgent::AntiSocialAgent() or AntiSocialAgent::getMoved()";

            score ++;
        }

        return score;
    }
    


    public static void main(String[] args) {

        System.out.println( agentTests() );
    }
}
