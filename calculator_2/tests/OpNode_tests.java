package tests;

import main.OpNode;
import main.OpNode.OpCode;
import main.RawNode;
import main.NumNode;

public class OpNode_tests {

    public static void main(String[] args) {
        testCreateNode();
        testEvaluate();
    }

    public static void testCreateNode() {
        // Valid OpNodes for each supported operator
        OpNode opNodeAdd = OpNode.createNode("+");
        assertOpCode("Expected OpCode.ADDITION", OpCode.ADDITION, opNodeAdd.getOpCode());

        OpNode opNodeSubtract = OpNode.createNode("-");
        assertOpCode("Expected OpCode.SUBTRACTION", OpCode.SUBTRACTION, opNodeSubtract.getOpCode());

        OpNode opNodeMultiply = OpNode.createNode("*");
        assertOpCode("Expected OpCode.MULTIPLICATION", OpCode.MULTIPLICATION, opNodeMultiply.getOpCode());

        OpNode opNodeDivide = OpNode.createNode("/");
        assertOpCode("Expected OpCode.DIVISION", OpCode.DIVISION, opNodeDivide.getOpCode());

        OpNode opNodePower = OpNode.createNode("^");
        assertOpCode("Expected OpCode.POWER", OpCode.POWER, opNodePower.getOpCode());

        OpNode opNodeModulo = OpNode.createNode("%");
        assertOpCode("Expected OpCode.MODULO", OpCode.MODULO, opNodeModulo.getOpCode());
    }

    public static void testEvaluate() { // this ughing took me like 50 minutes
    // Valid sequence of NumNode, OpNode, NumNode
    NumNode numNode1 = new NumNode("5");
    OpNode opNode = new OpNode("+");
    NumNode numNode2 = new NumNode("3");

    numNode1.addNext(opNode);
    opNode.addNext(numNode2);

    double result = evaluateNodes(numNode1);
    assertEqual("Expected result: 8.0", 8.0, result, 0.001);
}

private static double evaluateNodes(RawNode startNode) {
    RawNode current = startNode;
    double result = ((NumNode) current).getNumValue();

    while (current.getNext() != null && current.getNext() instanceof OpNode && current.getNext().getNext() instanceof NumNode) {
        OpNode operator = (OpNode) current.getNext();
        NumNode operand = (NumNode) operator.getNext();

        switch (operator.getOpCode()) {
            case ADDITION:
                result += operand.getNumValue();
                break;
            case SUBTRACTION:
                result -= operand.getNumValue();
                break;
            case MULTIPLICATION:
                result *= operand.getNumValue();
                break;
            case DIVISION:
                result /= operand.getNumValue();
                break;
            // Handle other cases for different operators
        }

        current = operand;
    }

    return result;
}
    

    public static void assertOpCode(String message, OpCode expected, OpCode actual) {
        if (expected != actual) {
            System.out.println(message + " - FAILED");
        } else {
            System.out.println(message + " - PASSED");
        }
    }

    public static void assertEqual(String message, double expected, double actual, double delta) {
        if (Math.abs(expected - actual) > delta) {
            System.out.println(message + " - FAILED");
        } else {
            System.out.println(message + " - PASSED");
        }
    }
}
