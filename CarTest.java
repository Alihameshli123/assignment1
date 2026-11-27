public class CarTest {
    private static int failures = 0;

    private static void reportResult(String testName, boolean success) {
        IO.println((success ? "SUCCESS: " : "FAILURE: ") + testName);
        if (!success) {
            failures++;
        }
    }

    private static boolean approxEquals(double a, double b) {
        return Math.abs(a - b) < 1e-9;
    }

    /** Tests whether a Saab95 with turbo enabled
     *  gains more speed than one without.
     */
    private static void testTurbo() {
        Saab95 slowSaab = new Saab95();
        Saab95 fastSaab = new Saab95();
        fastSaab.setTurboOn();
        slowSaab.setTurboOff();
        fastSaab.gas(0.5);
        slowSaab.gas(0.5);
        boolean result = slowSaab.getCurrentSpeed() < fastSaab.getCurrentSpeed();
        reportResult("Turbo yields more speed", result);
    }

    private static void testStartEngine() {
        Volvo240 volvo = new Volvo240();
        volvo.startEngine();
        reportResult("startEngine sets speed to 0.1", approxEquals(volvo.getCurrentSpeed(), 0.1));
    }

    private static void testStopEngine() {
        Volvo240 volvo = new Volvo240();
        volvo.startEngine();
        volvo.gas(1);
        volvo.stopEngine();
        reportResult("stopEngine sets speed to 0", approxEquals(volvo.getCurrentSpeed(), 0));
    }

    // 100 * 0.01 * 1.25 = 1.25
    private static void testVolvoAcceleration() {
        Volvo240 volvo = new Volvo240();
        volvo.gas(1);
        reportResult("Volvo240 full gas adds 1.25 speed", approxEquals(volvo.getCurrentSpeed(), 1.25));
    }

    private static void testMoveUp() {
        Volvo240 volvo = new Volvo240();
        volvo.startEngine();
        volvo.move();
        boolean result = approxEquals(volvo.getY(), 0.1) && approxEquals(volvo.getX(), 0);
        reportResult("Moving while facing up increases y only", result);
    }

    private static void testMoveDown() {
        Volvo240 volvo = new Volvo240();
        volvo.startEngine();
        volvo.turnLeft();
        volvo.turnLeft();
        volvo.move();
        boolean result = volvo.getY() < 0 && approxEquals(volvo.getX(), 0);
        reportResult("Moving while facing down decreases y only", result);
    }

    private static void testTurnLeftThenMove() {
        Saab95 saab = new Saab95();
        saab.startEngine();
        saab.turnLeft();
        saab.move();
        boolean result = saab.getX() < 0 && approxEquals(saab.getY(), 0);
        reportResult("Turn left then move decreases x", result);
    }

    private static void testTurnRightThenMove() {
        Saab95 saab = new Saab95();
        saab.startEngine();
        saab.turnRight();
        saab.move();
        boolean result = saab.getX() > 0 && approxEquals(saab.getY(), 0);
        reportResult("Turn right then move increases x", result);
    }

    private static void testFullTurn() {
        Volvo240 volvo = new Volvo240();
        String start = volvo.getDirection();
        for (int i = 0; i < 4; i++) {
            volvo.turnRight();
        }
        boolean rightOk = volvo.getDirection().equals(start);
        for (int i = 0; i < 4; i++) {
            volvo.turnLeft();
        }
        boolean leftOk = volvo.getDirection().equals(start);
        reportResult("Four turns in one direction is a full circle", rightOk && leftOk);
    }

    private static void testLeftThenRightCancels() {
        Volvo240 volvo = new Volvo240();
        String start = volvo.getDirection();
        volvo.turnLeft();
        volvo.turnRight();
        reportResult("Turn left then right faces the original direction", volvo.getDirection().equals(start));
    }

    static void main() {
        testTurbo();
        testStartEngine();
        testStopEngine();
        testVolvoAcceleration();
        testMoveUp();
        testMoveDown();
        testTurnLeftThenMove();
        testTurnRightThenMove();
        testFullTurn();
        testLeftThenRightCancels();


        IO.println(failures == 0 ? "\nAll tests passed." : "\n" + failures + " test(s) failed.");
    }
}
