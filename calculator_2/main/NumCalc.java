package main;

public class NumCalc {
    //either make fields be protected or wipe with null after
    /**
     * Class fields:
     * TODO: Operators precedence table, as a double array of operator codes (OpNode.OpCode).
     * TODO: Expression list: a double-linked list containing the numbers and operators to be evaluated.
     * TODO: Tracing list: a double-linked list containing raw nodes, each holding a trace frame as a string.
     */
    private static final OpNode.OpCode[][] OPERATORS_PRECEDENCE = {
            {OpNode.OpCode.POWER},
            {OpNode.OpCode.MULTIPLICATION, OpNode.OpCode.DIVISION, OpNode.OpCode.MODULO},
            {OpNode.OpCode.ADDITION, OpNode.OpCode.SUBTRACTION}
    };

    RawNode exprListHead;
    RawNode traceListHead;

    /**
     * Class constructor.
     */
    public NumCalc() {
        // TODO: initialize the calculator
        exprListHead = null;
        traceListHead = null;
    }

    /**
     * Takes the expression strings and builds the internal
     * double-linked list storing the expression nodes.
     *
     * @param exprStrings - components of the expression string
     */
    private void buildExprList(String[] exprStrings) {
        // TODO: For each string in the expression, try creating either
        // TODO: a numeric node or an operator node.
        // TODO: Whichever succeeds first, is added to the tail of the expression list.
        // TODO: If neither nodes could be created, thrown a runtime exception.
        exprListHead = null;
        for (String str : exprStrings) {
            RawNode node = null;
            NumNode numNode = NumNode.createNode(str);
            if (numNode != null) {
                node = numNode;
            } else {
                OpNode opNode = OpNode.createNode(str);
                if (opNode != null) {
                    node = opNode;
                } else {
                    throw new RuntimeException("Invalid expression node: " + str);
                }
            }

            if (exprListHead == null) {
                exprListHead = node;
            } else {
                exprListHead.addTail(node);
            }
        }
    }

    /**
     * Evaluates the expression stored in the double linked list
     * and returns the final result.
     *
     * @return - evaluation result.
     */
    private String evalExprList() {
        // TODO: For each row of operators in the precedence table,
        // TODO: Scan the expression lists and check each operator node.
        // TODO: If the operator code is found in the row of operators,
        // TODO: evaluate it, and replace the operator node and its operands
        // TODO: with the node for the result. After each such reduction of the list
        // TODO: add the entire expression list as a frame into the trace frames list.
        // TODO: When all loops are done, expression list should contain only one numerical node,
        // TODO: which is the final result. Method returns the numerical value, as a string.

        for (OpNode.OpCode[] row : OPERATORS_PRECEDENCE) {
            RawNode current = exprListHead;
            while (current != null) {
                if (current instanceof OpNode) {
                    OpNode currentOp = (OpNode) current;
                    for (OpNode.OpCode opCode : row) {
                        if (currentOp.getOpCode() == opCode) {                                                        
                            NumNode value = currentOp.evaluate();
                            RawNode before = currentOp.getPrev().getPrev();
                            RawNode after = currentOp.getNext().getNext();
                            value.PutBefore(after);
                            value.PutAfter(before);
                            if (before == null)
                            {
                                  exprListHead = value;  
                            }
                            addTraceFrame();
                            break;
                        }
                    }
                }
                current = current.getNext();
            }
        }

        return Double.toString(((NumNode) exprListHead).getNumValue());
    }

    /**
     * Constructs a new trace frame string from the expression list
     * and adds it to the trace list.
     */
    private void addTraceFrame() {
        // TODO: Builds a trace frame from the expression list:
        // TODO: Goes through the expression list nodes and adds their raw content
        // TODO: to a string accumulator, separated by one space character.
        // TODO: The resulting string is added as a new raw node to the tail of the tracing list.
        StringBuilder frame = new StringBuilder();
        RawNode current = exprListHead;
        while (current != null) {
            frame.append(current.getRawContent()).append(" ");
            current = current.getNext();
        }
        if (traceListHead == null) {
            traceListHead = new RawNode(frame.toString());
        } else {
            traceListHead.addTail(new RawNode(frame.toString()));
        }
    }

    /**
     * Takes a raw expression and returns the final evaluation result.
     *
     * @param expression as entered by the user.
     * @return - evaluation result.
     */
    public String evaluate(String expression) {
        // TODO: Resets the expression list and the tracing list,
        // TODO: Splits the expression string around the " " character, into its individual parts
        // TODO: Builds the expression list,
        // TODO: Evaluates the expression and returns the result of the evaluation.
        exprListHead = null;
        traceListHead = null;
        String[] exprStrings = expression.split(" ");

        buildExprList(exprStrings);

        // RawNode current = exprListHead;
        // while (current != null) {
        //     System.out.print(current.getRawContent() + "|");
        //     current = current.getNext();
        // }
        return evalExprList();
    }

    /**
     * Gives the evaluation trace of the last evaluated expression,
     * as a multi-line string.
     */
    @Override
    public String toString() {
        // TODO: Goes through the tracing list nodes adding the node raw content to
        // TODO: an accumulator string, separated by "\n" (each trace frame on a new line)
        // TODO: then returns the accumulated result.
        StringBuilder result = new StringBuilder();
        RawNode current = traceListHead;
        while (current != null) {
            result.append(current.getRawContent().trim()).append("\n");
            current = current.getNext();
        }
        return result.toString();
    }
}


//or can use this:

// package main;

// import org.w3c.dom.Node;

// public class NumCalc {
//     //either make fields be protected or wipe with null after
//     /**
//      * Class fields:
//      * TODO: Operators precedence table, as a double array of operator codes (OpNode.OpCode).
//      * TODO: Expression list: a double-linked list containing the numbers and operators to be evaluated.
//      * TODO: Tracing list: a double-linked list containing raw nodes, each holding a trace frame as a string. 
//      */
//     private static final OpNode.OpCode[][] OPERATORS_PRECEDENCE = {
//         {OpNode.OpCode.POWER},
//         {OpNode.OpCode.MULTIPLICATION, OpNode.OpCode.DIVISION, OpNode.OpCode.MODULO},
//         {OpNode.OpCode.ADDITION, OpNode.OpCode.SUBTRACTION}
//     };

//      RawNode exprListHead;
//      RawNode traceListHead;

//     /**
//      * Class constructor.
//      */
//     public NumCalc() {
//         // TODO: initialize the calculator
//         exprListHead = null;
//         traceListHead = null;
//     }
    
//     /**
//      * Takes the expression strings and builds the internal
//      * double-linked list storing the expression nodes.
//      * @param exprStrings - components of the expression string 
//      */
//     private void buildExprList(String[] exprStrings) {
//         // TODO: For each string in the expression, try creating either
//         // TODO: a numeric node or an operator node.
//         // TODO: Whichever succeeds first, is added to the tail of the expression list.
//         // TODO: If neither nodes could be created, thrown a runtime exception.
//         exprListHead = null;
//         for (String str : exprStrings) {
//             RawNode node = null;
//             NumNode numNode = NumNode.createNode(str);
//             if (numNode != null) {
//                 node = numNode;
//             } else {
//                 OpNode opNode = OpNode.createNode(str);
//                 if (opNode != null) {
//                     node = opNode;
//                 } else {
//                     throw new RuntimeException("Invalid expression node: " + str);
//                 }
//             }

//             if (exprListHead == null) {
//                 exprListHead = node;
//             } else {
//                 exprListHead.addTail(node);
//             }
//         }
//     }
    
//     /**
//      * Evaluates the expression stored in the double linked list
//      * and returns the final result. 
//      * @return - evaluation result.
//      */
//     //private String evalExprList() {
//         // TODO: For each row of operators in the precedence table,
//         // TODO: Scan the expression lists and check each operator node.
//         // TODO: If the operator code is found in the row of operators,
//         // TODO: evaluate it, and replace the operator node and its operands
//         // TODO: with the node for the result. After each such reduction of the list
//         // TODO: add the entire expression list as a frame into the trace frames list.
//         // TODO: When all loops are done, expression list should contain only one numerical node,
//         // TODO: which is the final result. Method returns the numerical value, as a string.

//         for (OpNode.OpCode[] row : OPERATORS_PRECEDENCE) {
//             Node current = exprListHead;
//             while (current != null) {
//                 if (current instanceof OpNode) {
//                     OpNode currentOp = (OpNode) current;
//                     for (OpNode.OpCode opCode : row) {
//                         if (currentOp.getOpCode() == opCode) {
//                             currentOp.evaluate();
//                             addTraceFrame();
//                             break;





//     //         for(opCode[] row : _precendence) {
//     //             RawNode temp = _expressionList;
//     //             while(temp.getNext() != null)
//     //             /* temp = temp.getnext
//     //              * if temp instaprof
//     //              * opnode op = (opcnode) temp
//     //              * for(opcode operator : row) {
//     //              * if(opertator == op.getoncode()){
//     //              * temp = op.evaluate
//     //              * if(temp.getprv() == null( {
//     //              * _expressionList = temp;
//     //              * }
//     //              * })
//     //              * 
//     //              * todo odd for result
//     //              * add for entire exprrssion list
//     //              * addTraceFrame();
//     //              * break;
//     //              */
//     //         }
//     //                     }
//     //                 }
//     //             }
//     //             current = current.getNext();
//     //         }
//     //     }

//     //     return Double.toString(((NumNode)exprListHead).getNumValue());
//     // }
    
//     // /**
//     //  * Constructs a new trace frame string from the expression list
//     //  * and adds it to the trace list.
//     //  */
//     // private void addTraceFrame() {
//     //     // TODO: Builds a trace frame from the expression list:
//     //     // TODO: Goes through the expression list nodes and adds their raw content
//     //     // TODO: to a string accumulator, separated by one space character.
//     //     // TODO: The resulting string is added as a new raw node to the tail of the tracing list. 
//     //     StringBuilder frame = new StringBuilder();
//     //     Node current = exprListHead;
//     //     while (current != null) {
//     //         frame.append(current.getRawContent()).append(" ");
//     //         current = current.getNext();
//     //     }
//     //     if (traceListHead == null) {
//     //         traceListHead = new RawNode(frame.toString());
//     //     } else {
//     //         traceListHead.addToTail(new RawNode(frame.toString()));
//     //     }
//     // }
    
//     // /**
//     //  * Takes a raw expression and returns the final evaluation result.
//     //  * @param expression as entered by the user.
//     //  * @return - evaluation result.
//     //  */
//      public String evaluate(String expression) {
//     //     // TODO: Resets the expression list and the tracing list,
//     //     // TODO: Splits the expression string around the " " character, into its individual parts
//     //     // TODO: Builds the expression list,
//     //     // TODO: Evaluates the expression and returns the result of the evaluation.
//     //     exprListHead = null;
//     //     traceListHead = null;
//          String[] exprStrings = expression.split(" ");

//          buildExprList(exprStrings);

//          RawNode current = exprListHead;
//          while (current != null)
//          {
//             System.out.print(current.getRawContent() + "|1111111111");
//             current = current.getNext();
//          }
//     //     return evalExprList();
//     return null;
//      }
    
//     // /**
//     //  * Gives the evaluation trace of the last evaluated expression,
//     //  * as a multi-line string.
//     //  */
//     // @Override
//     // public String toString() {
//     //     // TODO: Goes through the tracing list nodes adding the node raw content to
//     //     // TODO: an accumulator string, separated by "\n" (each trace frame on a new line)
//     //     // TODO: then returns the accumulated result.
//     //     StringBuilder result = new StringBuilder();
//     //     Node current = traceListHead;
//     //     while (current != null) {
//     //         result.append(current.getRawContent().trim()).append("\n");
//     //         current = current.getNext();
//     //     }
//     //     return result.toString();
    
//      }

