package main;

public class NumNode extends RawNode {
    
    /**
     * Class fields:
     * TODO: Numerical content (double) of this node
     */
    private double numValue;
    
    /**
     * Class constructor. Builds a new numerical node.
     * @param rawContent - the raw content stored in this node.
     */
    public NumNode(String rawContent) {
        // Initializes the raw content of this node
        super(rawContent); //good?

        // TODO: Tries to parse the raw content into a double value
        // TODO: if successful, saves the value within the NumNode
        // TODO: otherwise sets the default value to 0.0
        try {
            this.numValue = Double.parseDouble(getRawContent()); //just learning what this. is
            //probably have to add something now; updated code;
        } catch (NumberFormatException e) {
            this.numValue = 0.0 / 0.0;
        }
    }

    public NumNode(double value) {
        super(Double.toString(value)); //'this.' is redundant 
        this.numValue = value;
    }
    
    /**
     * NumNode factory method, returning a new numerical node 
     * for the given raw content or null if the node could not be created.
     * @param rawContent - the raw content stored in this node.
     * @return the new numerical node.
     */
    public static NumNode createNode(String rawContent) {
        // TODO: Tries to parse the raw content into a double value
        // TODO: if successful, creates a NumNode for it and saves the value within,
        // TODO: otherwise returns null 
        NumNode numNode = new NumNode(rawContent);
        return Double.isNaN(numNode.getNumValue()) ? null : numNode;
    }
    
    /**
     * Gets the node's numerical value.
     * @return the numerical (double) content
     */
    public double getNumValue() {
        // TODO: returns the numerical (double) content
   //     double doubleValue = Double.parseDouble(getRawContent());
        return numValue;
    }
}
