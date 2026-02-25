

package tests;

import main.RawNode;

public class RawNode_tests {

    public static void main(String[] args) {
        testCreateRawNode();
        testAddNext();
        testAddTail();
    }

    public static void testCreateRawNode() {
        // Create a new RawNode
        RawNode node = new RawNode("Testcontent");
        assertEqual("Expected 'Testcontent' ", "Testcontent", node.getRawContent());
        assertNull("Expect null for previous node", node.getPrev());
        assertNull("Expect null for the next node", node.getNext());
    }

    public static void testAddNext() {
        // Create two nodes, n1 and n2, add one next to the other and
        // verify their links are pointing to their respective nodes.
        // Create a third node n3, add it after n1 and verify its links
        // are pointing to n1 and n2 respectively, and that
        // the n1 and n2 links were adjusted accordingly as well.

        RawNode n1 = new RawNode("Node1");
        RawNode n2 = new RawNode("Node2");
        RawNode n3 = new RawNode("Node3");

        n1.addNext(n2);
        assertEqual("Expected n1 next is n2", n2, n1.getNext());
        assertEqual("Expected n2 previous is n1", n1, n2.getPrev());

        n3.addNext(n1);
        assertEqual("Expected n1 previous to be n3", n3, n1.getPrev());
        assertEqual("Expected n1 next to be n2", n2, n1.getNext());
        assertEqual("Expected n3 next to be n1", n1, n3.getNext());
        assertNull("Expected null for n3 previous", n3.getPrev());
    }

    public static void testAddTail() {
        // Create three nodes, n1, n2, and n3, add them into a three nodes list
        // then create a fourth node n, adding it to the tail of the list pointed by n1.
        // verify n links are pointing to n3 and null, while n3 next link is now pointing to n.

        RawNode n1 = new RawNode("Node1");
        RawNode n2 = new RawNode("Node2");
        RawNode n3 = new RawNode("Node3");
        RawNode n = new RawNode("Node4");

        n1.addNext(n2);
        n2.addNext(n3);

        n1.addTail(n);
        assertEqual("Expected n previous to be n3", n3, n.getPrev());
        assertNull("Expected null for n next", n.getNext());
        assertEqual("Expected n3 next to be n", n, n3.getNext());
    }

    public static void assertEqual(String message, String expected, String actual) {
        if (!expected.equals(actual)) {
            System.out.println(message + " - FAILED");
        } else {
            System.out.println(message + " - PASSED");
        }
    }

    public static void assertEqual(String message, RawNode expected, RawNode actual) {
        if (expected != actual) {
            System.out.println(message + " - FAILED");
        } else {
            System.out.println(message + " - PASSED");
        }
    }

    public static void assertNull(String message, RawNode node) {
        if (node != null) {
            System.out.println(message + " - FAILED");
        } else {
            System.out.println(message + " - PASSED");
        }
    }
}










/* 
package tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;
import main.RawNode;

public class RawNode_tests {

    @Test
    public void test_createRawNode() {
        // TODO: Create a new RawNode
        // TODO: and verify the content is as expected
        // TODO: and that its links are null.
        
        RawNode node = new RawNode("TestContent");
        assertEquals("Expected content: TestContent", "TestContent", node.getRawContent());
        assertNull("Expected null for previous node", node.getPrev());
        assertNull("Expected null for next node", node.getNext());
    }

    @Test
    public void test_addNext() {
        // TODO: Create two nodes, n1 and n2, add one next to the other and
        // TODO: verify their links are pointing to their respective nodes.
        // TODO: Create a third node n3, add it after n1 and verify its links
        // TODO: are pointing to n1 and n2 respectively, and that
        // TODO: the n1 and n2 links were adjusted accordingly as well.

        RawNode n1 = new RawNode("Node1");
        RawNode n2 = new RawNode("Node2");
        RawNode n3 = new RawNode("Node3");

        n1.addNext(n2);
        assertEquals("Expected n1 next to be n2", n2, n1.getNext());
        assertEquals("Expected n2 previous to be n1", n1, n2.getPrev());

        n3.addNext(n1);
        assertEquals("Expected n1 previous to be n3", n3, n1.getPrev());
        assertEquals("Expected n1 next to be n2", n2, n1.getNext());
        assertEquals("Expected n3 next to be n1", n1, n3.getNext());
        assertNull("Expected null for n3 previous", n3.getPrev());
    }

    @Test
    public void test_addTail() {
        // TODO: Create three nodes, n1, n2 and n3, add them into a three nodes list
        // TODO: then create a fourth node n, adding it to the tail of the list pointed by n1.
        // TODO: verify n links are pointing to n3 and null, while n3 next link is now pointing to n.

        RawNode n1 = new RawNode("Node1");
        RawNode n2 = new RawNode("Node2");
        RawNode n3 = new RawNode("Node3");
        RawNode n = new RawNode("Node4");

        n1.addNext(n2);
        n2.addNext(n3);

        n1.addTail(n);
        assertEquals("Expected n previous to be n3", n3, n.getPrev());
        assertNull("Expected null for n next", n.getNext());
        assertEquals("Expected n3 next to be n", n, n3.getNext());
    }
}
*/