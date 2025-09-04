//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Hobbemoun Iterator Implementation
// Course:   CS 300 Spring 2025
//
// Author:   Ayush Patra
// Email:    apatra8@wisc.edu
// Lecturer: Mouna Kacem
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
// TA helped with the understanding what to set the starting node as
//
///////////////////////////////////////////////////////////////////////////////

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * An iterator for traversing a HobbemounTree in ascending order (from weakest to strongest).
 * Implements the standard Java Iterator interface to provide sequential access to Hobbemouns.
 *
 * The iterator maintains state to track the next element to be returned, starting with
 * the weakest Hobbemoun in the tree and progressing to the strongest.
 */
public class HobbemounIterator extends Object implements Iterator<Hobbemoun> {

  // The tree being iterated over
  private HobbemounTree tree;

  // The next Hobbemoun to be returned by the iterator
  private Hobbemoun nextHobbemoun;

  /**
   * Constructs a new HobbemounIterator for the specified tree.
   * Initializes the iterator to start at the weakest Hobbemoun in the tree.
   *
   * @param tree the HobbemounTree to iterate over (cannot be null)
   */
  public HobbemounIterator(HobbemounTree tree) {
    this.tree = tree;
    // Start iteration from the weakest Hobbemoun
    nextHobbemoun = tree.getWeakest();
  }

  /**
   * Checks if there are more elements to iterate over.
   *
   * @return true if the iterator has more elements, false otherwise
   */
  @Override
  public boolean hasNext() {
    return nextHobbemoun != null;
  }

  /**
   * Returns the next Hobbemoun in the iteration sequence.
   *
   * @return the next Hobbemoun in the iteration
   * @throws NoSuchElementException if there are no more elements to iterate over
   */
  @Override
  public Hobbemoun next() {
    if (!hasNext()) {
      throw new NoSuchElementException("No more elements");
    }

    // Get current Hobbemoun to return
    Hobbemoun current = nextHobbemoun;
    // Advance to next Hobbemoun in sequence
    nextHobbemoun = tree.next(current);
    return current;
  }
}