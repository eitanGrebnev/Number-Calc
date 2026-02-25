package main;

public class OpNode extends RawNode {
    
    public enum OpCode {
        UNKNOWN,
        ADDITION,
        SUBTRACTION,
        MULTIPLICATION,
        DIVISION,
        POWER,
        MODULO
    }
    
    /**
     * Class fields:
     * TODO: Operator code for this node
     * 
     */
    OpCode Op_user_input;
        
    /**
     * Class constructor. Builds a new operator node.
     * @param rawContent - the raw content stored in this node.
     */
    public OpNode(String rawContent) {
        super(rawContent);
        // TODO: UNKNOWN initial value for this node's operator code
        // TODO: since the raw content is not parsed.
        switch(rawContent)
        {
            case "+": 
                Op_user_input = OpCode.ADDITION;
                break;
            case "-":
                Op_user_input = OpCode.SUBTRACTION;
                break;
            case "*":
                Op_user_input = OpCode.MULTIPLICATION;
                break;
            case "/":
                Op_user_input = OpCode.DIVISION;
                break;
            case "^":
                Op_user_input = OpCode.POWER;
                break;
            case "%":
                Op_user_input = OpCode.MODULO;
                break;
            default:
                Op_user_input = OpCode.UNKNOWN;
                break;
        }

    }
    
    /**
     * OpNode factory method, returning a new operator node 
     * for the given raw content or null if the node could not be created.
     * @param rawContent - the raw content stored in this node.
     * @return the new operator node.
     */
    public static OpNode createNode(String rawContent) {
        // TODO: Tries to parse the raw content into a OpCode value
        // TODO: if successful, creates an OpNode for it and save the operator code value within,
        // TODO: otherwise returns null 
        OpNode opNode = new OpNode(rawContent);
        if (opNode.getOpCode() == OpCode.UNKNOWN) {
            return null;
        }
        return opNode;
    }
    
    /**
     * Gets the node's operator code.
     * @return - the operator code.
     */
    public OpCode getOpCode() {
        // TODO: returns the operator code (OpCode)
        return Op_user_input;
    }
    
    /**
     * Evaluates this operator node, returning the result of the evaluation
     * as a new numerical node.
     * @return the result as a new numerical node.
     */
    public NumNode evaluate() {
        // TODO: precondition for evaluation is that this (operator) node is surrounded
        // TODO: by numerical nodes. Check and throw runtime exceptions if these are not true.
        // TODO: Otherwise get the two numerical (operand) nodes, execute the operator and
        // TODO: return the result as a new numerical node.
       if (getPrev() == null || getNext() == null || !(getPrev() instanceof NumNode) || !(getNext() instanceof NumNode) || !(getNext() instanceof NumNode)) {
          
             throw new RuntimeException("Operator node must have two numerical nodes as operands");
        }
        
        double leftValue = ((NumNode)getPrev()).getNumValue();
        double rightValue = ((NumNode)getNext()).getNumValue();
        switch (getOpCode()) {
            case ADDITION:
                return new NumNode(leftValue + rightValue);
            case SUBTRACTION:
                return new NumNode(leftValue - rightValue);
            case MULTIPLICATION:
                return new NumNode(leftValue * rightValue);
            case DIVISION:
                if (rightValue == 0) {
                    throw new RuntimeException("Division by zero is not allowed");
                }
                return new NumNode(leftValue / rightValue);
            case POWER:
                return new NumNode(Math.pow(leftValue, rightValue));
            case MODULO:
                if (rightValue == 0) {
                    throw new RuntimeException("Modulo by zero is not allowed");
                }
                return new NumNode(leftValue % rightValue);
            default:
                throw new RuntimeException("Unknown operator code");
        }

     //*** */   return null;
    
    }
}
