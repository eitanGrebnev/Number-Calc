package tests;

import main.NumCalc;

public class NumCalc_tests {

    public static void main(String[] args) {
        testEvaluate();
        testEvaluationTrace();
    }

    public static void testEvaluate() {
        NumCalc calculator = new NumCalc();

        // Test 1
        String result1 = calculator.evaluate("2 ^ 3 + 5 * 7");
        assertEqual("Expected result: 53.0", "53.0", result1);
        //dont need it, but just in case, test 2
        String result2 = calculator.evaluate("-4.5 * 2 + 8");
        assertEqual("Expected result: -1.0", "-1.0", result2);

        // Test invalid expressions //although pretty sure already have these built in
        try {
            calculator.evaluate("1 + / 3");
            fail("Expected RuntimeException");
        } catch (RuntimeException e) {
            // Exception expected
        }

        try {
            calculator.evaluate("4 * + 7");
            fail("Expected RuntimeException");
        } catch (RuntimeException e) {
            // Exception expected
        }
    }

    public static void testEvaluationTrace() {
        NumCalc calculator = new NumCalc();

        String expectedTrace = "4.0 * 8.0 - 6.0 / 3.0 ^ 0.0 + 7.0 % 5.0 * -2.4 \n"
                             + "32.0 - 6.0 / 3.0 ^ 0.0 + 7.0 % 5.0 * -2.4 \n"
                             + "32.0 - 2.0 + 7.0 % 5.0 * -2.4 \n"
                             + "30.0 + 7.0 % 5.0 * -2.4 \n"
                             + "30.0 + 2.0 * -2.4 \n"
                             + "30.0 + -4.8 \n"
                             + "25.2 \n";

        String result = calculator.evaluate("4 * 8 - 6 / 3 ^ 0 + 7 % 5 * -2.4");
        String trace = calculator.toString().trim();

        assertEqual("Evaluation trace does not match", expectedTrace, trace);
    }

    public static void assertEqual(String message, String expected, String actual) {
        if (!expected.equals(actual)) {
            System.out.println(message + " - FAILED");
        } else {
            System.out.println(message + " - PASSED");
        }
    }

    public static void fail(String message) {
        System.out.println(message + " - FAILED");
    }
}
