//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Hobbemoun Tester
// Course:   CS 300 Spring 2025
//
// Author:   Ayush Patra
// Email:    apatra8@wisc.edu
// Lecturer: Mouna Kacem
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
// ChatGPT help with the testIsValidBSTInvalid()
//
///////////////////////////////////////////////////////////////////////////////

import java.util.NoSuchElementException;
import java.util.Iterator;

/**
 * This test class verifies the correctness of the Hobbemoun and HobbemounTree implementations.
 * It includes comprehensive test cases for all major functionality including:
 * - Comparison operations (compareTo)
 * - Tree properties and operations (isEmpty, size, height, isValidBST, insert, lookup)
 * - Navigation and iteration (next, iterator)
 * - Special operations (getStrongest, getWeakest)
 *
 * Each test method follows the standard testing pattern of:
 * 1. Setting up test data
 * 2. Performing operations
 * 3. Verifying results
 *
 * The main() method runs all tests and reports their results.
 */
public class HobbemounTester {

  /**
   * Tests the compareTo method when comparing Hobbemouns with different type values
   *
   * @return true if test passes, false otherwise
   */
  public static boolean testCompareToByType() {
    Hobbemoun a = new Hobbemoun(HobbemounType.NORMAL,HobbemounType.BUG,"Normal");
    Hobbemoun b = new Hobbemoun(HobbemounType.DRAGON, HobbemounType.BUG, "Normal");
    boolean result1 = a.compareTo(b)>0;
    // test secondry type
    Hobbemoun c = new Hobbemoun(HobbemounType.NORMAL,HobbemounType.NORMAL,"Normal");
    Hobbemoun d = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "Normal");
    boolean result2 = c.compareTo(d)>0;
    return result1 && result2;

  }

  /**
   * Tests the compareTo method when comparing Hobbemouns with same type values but different names
   *
   * @return true if test passes, false otherwise
   */
  public static boolean testCompareToByName() {
    Hobbemoun a = new Hobbemoun(HobbemounType.NORMAL,HobbemounType.BUG,"Alpha");
    Hobbemoun b = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "Beta");

    return a.compareTo(b) <0;

  }

  public static boolean testCompareToSame() {
    Hobbemoun a = new Hobbemoun(HobbemounType.NORMAL,HobbemounType.BUG,"Normal");
    Hobbemoun b = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "Normal");

    return a.compareTo(b) == 0;

  }

  /**
   * Tests that isEmpty returns true for an empty tree and false for a non-empty tree.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testIsEmpty() {
    Hobbemoun a = new Hobbemoun(HobbemounType.NORMAL,HobbemounType.BUG,"Alpha");
    Hobbemoun b = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "Beta");
    HobbemounTree hobbemounTree = new HobbemounTree(new Node<>(a));
    boolean test1 = hobbemounTree.isEmpty();
    HobbemounTree hobbemounTree1 = new HobbemounTree();
    boolean test2 = hobbemounTree1.isEmpty();
    return !test1 && test2;
  }

  /**
   * Tests that size returns the correct number of Hobbemoun objects in the tree.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testSize() {
    // for an empty hobbemountree
    HobbemounTree hbt = new HobbemounTree();
    boolean test1 = hbt.size() == 0;
    // test multiple values
    // intialize hobbemoun object to make a tree
    Hobbemoun a = new Hobbemoun(HobbemounType.NORMAL,HobbemounType.BUG,"Alpha");
    Hobbemoun b = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "Beta");
    Node<Hobbemoun> root = new Node<>(b);
    root.setLeft(new Node<>(a));
    HobbemounTree hobbemounTree = new HobbemounTree(root);
    boolean test2 = hobbemounTree.size() == 2;
    return test1 && test2;
  }

  /**
   * Tests that isValidBST returns true for an empty BST.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testIsValidBSTEmpty() {
    return HobbemounTree.isValidBST(null);
  }

  /**
   * Tests that isValidBST returns true for a valid BST. Should use a tree with depth > 2.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testIsValidBSTValid() {
    // make hobbemoun objects
    Hobbemoun a = new Hobbemoun(HobbemounType.NORMAL,HobbemounType.BUG,"Alpha");
    Hobbemoun b = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "Beta");
    Node<Hobbemoun> root = new Node<>(b);
    root.setLeft(new Node<>(a));
    return HobbemounTree.isValidBST(root);
  }


  /**
   * Tests that isValidBST returns false for an invalid BST. Uses multiple test cases:
   * 1. Right child is less than root
   * 2. Left child is greater than root
   * 3. Deeply nested invalid node
   *
   * @return true if all test cases pass, false otherwise
   */
  public static boolean testIsValidBSTInvalid() {
    // Test Case 1: Right child is less than root
    Hobbemoun root1 = new Hobbemoun(HobbemounType.NORMAL, null, "NORMAL");
    Hobbemoun invalidRight = new Hobbemoun(HobbemounType.BUG, null, "BUG"); // Should be > root
    Node<Hobbemoun> tree1 = new Node<>(root1);
    tree1.setRight(new Node<>(invalidRight));
    boolean case1 = !HobbemounTree.isValidBST(tree1);

    // Test Case 2: Left child is greater than root
    Hobbemoun root2 = new Hobbemoun(HobbemounType.DRAGON, null, "D");
    Hobbemoun invalidLeft = new Hobbemoun(HobbemounType.NORMAL, null, "N"); // Should be < root
    Node<Hobbemoun> tree2 = new Node<>(root2);
    tree2.setLeft(new Node<>(invalidLeft));
    boolean case2 = !HobbemounTree.isValidBST(tree2);

    // Test Case 3: Deeply nested invalid node
    Hobbemoun root3 = new Hobbemoun(HobbemounType.NORMAL, null, "NORMAL");
    Hobbemoun left = new Hobbemoun(HobbemounType.BUG, null, "BUG");
    Hobbemoun leftLeft = new Hobbemoun(HobbemounType.DRAGON, null, "DRAGON"); // Invalid (should be < root)
    Node<Hobbemoun> tree3 = new Node<>(root3);
    tree3.setLeft(new Node<>(left));
    tree3.getLeft().setLeft(new Node<>(leftLeft));
    boolean case3 = !HobbemounTree.isValidBST(tree3);
    return case1 && case2 && case3;
  }
  /**
   * Tests that insert throws IllegalArgumentException when given null
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testInsertNullException() {
    try{
      Hobbemoun a = new Hobbemoun(HobbemounType.NORMAL,HobbemounType.BUG,"Alpha");
      Hobbemoun b = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "Beta");
      Node<Hobbemoun> root = new Node<>(b);
      root.setLeft(new Node<>(a));
      HobbemounTree hobbemounTree = new HobbemounTree(root);

      hobbemounTree.insert(null);
      return false;
    }catch (IllegalArgumentException e){
      return true;
    }
  }

  /**
   * Tests that insert correctly adds a Hobbemoun to an empty tree.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testInsertEmpty() {
    HobbemounTree tree = new HobbemounTree();
    Hobbemoun h = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "Beta");

    // Test insert
    if (!tree.insert(h)) {
      return false;
    }

    // Verify size
    if (tree.size() != 1) {
      return false;
    }

    // Verify root
    if (!tree.getRoot().getData().equals(h)) {
      return false;
    }

    // Verify tree is still valid
    if (!HobbemounTree.isValidBST(tree.getRoot())) {
      return false;
    }

    return true;
  }

  /**
   * Tests that insert correctly adds multiple Hobbemoun objects to a non-empty tree.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testInsertMultiple() {
    HobbemounTree tree = new HobbemounTree();
    Hobbemoun[] hobbemouns = {
      new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "Beta"),
      new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "Alpha"),
      new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "Gamma"),
      new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "Delta")
    };

    // Test inserting each one
    for (int i = 0; i < hobbemouns.length; i++) {
      if (!tree.insert(hobbemouns[i])) {
        return false;
      }
      if (tree.size() != i+1) {
        return false;
      }
      if (!HobbemounTree.isValidBST(tree.getRoot())) {
        return false;
      }
    }

    // Verify all were inserted in correct order
    Iterator<Hobbemoun> it = tree.iterator();
    if (!it.next().equals(hobbemouns[1])) return false; // Alpha
    if (!it.next().equals(hobbemouns[0])) return false; // Beta
    if (!it.next().equals(hobbemouns[3])) return false; // Delta
    if (!it.next().equals(hobbemouns[2])) return false; // Gamma

    return true;
  }

  /**
   * Tests that insert returns false when adding a duplicate Hobbemoun.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testInsertDuplicate() {
    // declare the Hobbemoun objects to insert
    Hobbemoun a = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG,"Alpha");
    Hobbemoun b = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "Beta");
    Hobbemoun g = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG,"Gamma");
    Hobbemoun d = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG,"Delta");
    HobbemounTree hobbemounTree = new HobbemounTree();
    hobbemounTree.insert(b);
    hobbemounTree.insert(a);
    hobbemounTree.insert(g);
    hobbemounTree.insert(d);
    return !hobbemounTree.insert(b); // TODO: implement this test
  }
  /**
   * Tests the lookup method for finding existing and non-existing Hobbemoun objects.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testLookup() {
    try {
      // Test Case 1: Lookup in empty tree
      HobbemounTree emptyTree = new HobbemounTree();
      if (emptyTree.lookup(1, 2) != null) {
        return false;
      }

      // Test Case 2: Single node tree
      Hobbemoun single = new Hobbemoun(10, 20);  // Valid distinct IDs
      HobbemounTree singleTree = new HobbemounTree();
      singleTree.insert(single);

      // Verify found
      Hobbemoun result = singleTree.lookup(10, 20);
      if (result == null || !result.equals(single)) {
        return false;
      }

      // Verify not found
      if (singleTree.lookup(15, 25) != null) {  // Valid but non-existent IDs
        return false;
      }

      // Test Case 3: Multi-level tree with valid distinct ID pairs
      HobbemounTree multiTree = new HobbemounTree();

      // Create Hobbemouns with valid distinct ID pairs
      Hobbemoun root = new Hobbemoun(50, 1);    // Root (50,1)
      Hobbemoun left = new Hobbemoun(25, 2);    // Left child (25,2)
      Hobbemoun right = new Hobbemoun(75, 3);   // Right child (75,3)
      Hobbemoun leftRight = new Hobbemoun(30, 4); // Right child of left (30,4)

      multiTree.insert(root);
      multiTree.insert(left);
      multiTree.insert(right);
      multiTree.insert(leftRight);

      // Test lookups at different levels
      if (!root.equals(multiTree.lookup(50, 1))) {
        return false;
      }

      if (!left.equals(multiTree.lookup(25, 2))) {
        return false;
      }

      if (!right.equals(multiTree.lookup(75, 3))) {
        return false;
      }

      if (!leftRight.equals(multiTree.lookup(30, 4))) {
        return false;
      }

      // Test non-existent Hobbemoun with valid distinct IDs
      if (multiTree.lookup(100, 5) != null) {
        return false;
      }

      return true; // All tests passed
    } catch (IllegalArgumentException e) {
      return false;
    }
  }

  /**
   * Tests the height method for an empty tree, a single node tree, and a multi-level tree.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testHeight() {
    Hobbemoun a = new Hobbemoun(HobbemounType.NORMAL,HobbemounType.BUG,"A");
    Hobbemoun b = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "B");
    Hobbemoun c = new Hobbemoun(HobbemounType.NORMAL,HobbemounType.BUG,"C");
    Hobbemoun d = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "D");
    Node<Hobbemoun> root = new Node<>(b);
    HobbemounTree hobbemounTree = new HobbemounTree(root);
    int height = hobbemounTree.height();
    boolean test1 = false;
    if(height == 1){
      test1 = true;
    }
    // test 2
    root.setLeft(new Node<>(a));
    root.setRight(new Node<>(c));
    root.getRight().setRight(new Node<>(d));
    HobbemounTree hobbemounTree1 = new HobbemounTree(root);
    int h1 = hobbemounTree1.height();
    boolean test2 = false;
    if(h1 == 3){
      test2 = true;
    }
    return test1 && test2;
  }

  /**
   * Tests the getStrongest method.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testGetStrongest() {
    Hobbemoun a = new Hobbemoun(HobbemounType.NORMAL,HobbemounType.BUG,"A");
    Hobbemoun b = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "B");
    Hobbemoun c = new Hobbemoun(HobbemounType.NORMAL,HobbemounType.BUG,"C");
    Hobbemoun d = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "D");
    Node<Hobbemoun> root = new Node<>(b);
    root.setLeft(new Node<>(a));
    root.setRight(new Node<>(c));
    root.getRight().setRight(new Node<>(d));
    HobbemounTree hobbemounTree = new HobbemounTree(root);

    return hobbemounTree.getStrongest().equals(d);
  }

  /**
   * Tests the getWeakest method.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testGetWeakest() {
    Hobbemoun a = new Hobbemoun(HobbemounType.NORMAL,HobbemounType.BUG,"A");
    Hobbemoun b = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "B");
    Hobbemoun c = new Hobbemoun(HobbemounType.NORMAL,HobbemounType.BUG,"C");
    Hobbemoun d = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "D");
    Node<Hobbemoun> root = new Node<>(b);
    root.setLeft(new Node<>(a));
    root.setRight(new Node<>(c));
    root.getRight().setRight(new Node<>(d));
    HobbemounTree hobbemounTree = new HobbemounTree(root);
    return hobbemounTree.getWeakest().equals(a);
  }

  /**
   * Tests that next returns the successor of the given Hobbemoun.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testNext() {
    HobbemounTree tree = new HobbemounTree();
    Hobbemoun a = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG,"Alpha");
    Hobbemoun b = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG, "Beta");
    Hobbemoun g = new Hobbemoun(HobbemounType.NORMAL, HobbemounType.BUG,"Gamma");

    tree.insert(b);
    tree.insert(a);
    tree.insert(g);

    // Successor of Alpha should be Bravo
    return tree.next(a).equals(b);
  }

  /**
   * Tests that next throws IllegalArgumentException when given a null argument.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testNextExceptionEmpty() {
    HobbemounTree tree = new HobbemounTree();

    try {
      tree.next(null);
      return false; // Should not reach here
    } catch (IllegalArgumentException e) {
      return true; // Expected
    } catch (Exception e) {
      return false; // Wrong exception
    }
  }
  /**
   * Tests that next returns null when the Hobbemoun has no successor.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testNextNoSuccessor() {
    HobbemounTree tree = new HobbemounTree();
    Hobbemoun h1 = new Hobbemoun("Alpha");
    Hobbemoun h2 = new Hobbemoun("Bravo");
    Hobbemoun h3 = new Hobbemoun("Charlie"); // rightmost

    tree.insert(h2);
    tree.insert(h1);
    tree.insert(h3);

    return tree.next(h3) == null;
  }


  /**
   * Tests that the iterator works correctly by checking if it returns the correct elements in
   * order.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testIterator() {
    HobbemounTree tree = new HobbemounTree();
    Hobbemoun a = new Hobbemoun("Alpha");
    Hobbemoun b = new Hobbemoun("Bravo");
    Hobbemoun c = new Hobbemoun("Charlie");

    tree.insert(b);
    tree.insert(a);
    tree.insert(c);

    Iterator<Hobbemoun> iterator = tree.iterator();
    if (!iterator.hasNext()) return false;
    if (!iterator.next().equals(a)) return false;
    if (!iterator.next().equals(b)) return false;
    if (!iterator.next().equals(c)) return false;
    return !iterator.hasNext();
  }

  /**
   * Tests that the iterator throws NoSuchElementException when there are no more elements to
   * return.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testIteratorNoSuchElement() {
    HobbemounTree tree = new HobbemounTree();
    Hobbemoun a = new Hobbemoun("Alpha");
    tree.insert(a);

    Iterator<Hobbemoun> iterator = tree.iterator();
    iterator.next(); // Consume the only element

    try {
      iterator.next(); // Should throw NoSuchElementException
      return false;
    } catch (NoSuchElementException e) {
      return true;
    }
  }

  /**
   * Tests that the iterator is empty when the tree is empty. hasNext should return false and next()
   * should throw NoSuchElementException.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testIteratorEmpty() {
    HobbemounTree tree = new HobbemounTree();
    Iterator<Hobbemoun> iterator = tree.iterator();

    if (iterator.hasNext()) return false;

    try {
      iterator.next();
      return false;
    } catch (NoSuchElementException e) {
      return true;
    }
  }

  /**
   * Main method to run all tests
   */
  public static void main(String[] args) {

    System.out.println("Testing Hobbemoun implementation...");

    System.out.println("testCompareToByType: " + testCompareToByType());
    System.out.println("testCompareToByName: " + testCompareToByName());
    System.out.println("testCompareToSame: " + testCompareToSame());
    System.out.println("\nTesting HobbemounTree implementation...");
    System.out.println("testIsEmpty: " + testIsEmpty());
    System.out.println("testSize: " + testSize());
    System.out.println("testIsValidBSTEmpty: " + testIsValidBSTEmpty());
    System.out.println("testIsValidBSTValid: " + testIsValidBSTValid());
    System.out.println("testIsValidBSTInvalid: " + testIsValidBSTInvalid());
    System.out.println("testInsertNullException: " + testInsertNullException());
    System.out.println("testInsertEmpty: " + testInsertEmpty());
    System.out.println("testInsertMultiple: " + testInsertMultiple());
    System.out.println("testInsertDuplicate: " + testInsertDuplicate());
    System.out.println("testLookup: " + testLookup());
    System.out.println("testHeight: " + testHeight());
    System.out.println("testGetStrongest: " + testGetStrongest());
    System.out.println("testGetWeakest: " + testGetWeakest());
    System.out.println("testNext: " + testNext());
    System.out.println("testNextExceptionEmpty: " + testNextExceptionEmpty());
    System.out.println("testNextNoSuccessor: " + testNextNoSuccessor());
    System.out.println("testIterator: " + testIterator());
    System.out.println("testIteratorExceptions: " + testIteratorNoSuchElement());
    System.out.println("testIteratorEmpty: " + testIteratorEmpty());

  }
}
