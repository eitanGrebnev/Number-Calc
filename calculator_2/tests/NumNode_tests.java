package tests;

import main.NumNode;

public class NumNode_tests {

    public static void main(String[] args) {
        testCreateNode();
    }

    public static void testCreateNode() {
        // Valid numerical nodes
        NumNode node1 = NumNode.createNode("5.7");
        assertEqual("Expected value: 5.7", 5.7, node1.getNumValue(), 0.001);

        NumNode node2 = NumNode.createNode("-3.14");
        assertEqual("Expected value: -3.14", -3.14, node2.getNumValue(), 0.001);

        NumNode node3 = NumNode.createNode("0.0");
        assertEqual("Expected value: 0.0", 0.0, node3.getNumValue(), 0.001);

        // Invalid numerical node
        NumNode invalidNode = NumNode.createNode("abc");
        assertNull("Expected null for invalid node", invalidNode);
    }

    public static void assertEqual(String message, double expected, double actual, double delta) {
        if (Math.abs(expected - actual) > delta) {
            System.out.println(message + " - FAILED");
        } else {
            System.out.println(message + " - PASSED");
        }
    }

    public static void assertNull(String message, Object object) {
        if (object != null) {
            System.out.println(message + " - FAILED");
        } else {
            System.out.println(message + " - PASSED");
        }
    }
}
