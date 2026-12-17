import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** JUnit 4 tests for Queue, including end-to-end usage scenarios. */
public class QueueTester {

  /** A newly created queue is empty. */
  @Test
  public void constructor_newQueue_isEmpty() {
    Queue<Integer> queue = new Queue<Integer>();
    assertTrue(queue.isEmpty());
    assertEquals("[]", queue.toString());
  }

  /** Inserting one value makes it both the head and the only removed value. */
  @Test
  public void insert_singleValue_headAndRemoveReturnValue() {
    Queue<String> queue = new Queue<String>();
    queue.insert("first");

    assertFalse(queue.isEmpty());
    assertEquals("first", queue.head());
    assertEquals("first", queue.remove());
    assertTrue(queue.isEmpty());
  }

  /** Inserting several values preserves FIFO order and head does not remove. */
  @Test
  public void insert_multipleValues_preservesFifoOrder() {
    Queue<Integer> queue = new Queue<Integer>();
    queue.insert(10);
    queue.insert(20);
    queue.insert(30);

    assertEquals(Integer.valueOf(10), queue.head());
    assertEquals(Integer.valueOf(10), queue.head());
    assertEquals(Integer.valueOf(10), queue.remove());
    assertEquals(Integer.valueOf(20), queue.remove());
    assertEquals(Integer.valueOf(30), queue.remove());
    assertTrue(queue.isEmpty());
  }

  /** Removing the only value allows the queue to be reused. */
  @Test
  public void remove_lastValue_thenInsert_restartsQueue() {
    Queue<String> queue = new Queue<String>();
    queue.insert("old");
    assertEquals("old", queue.remove());

    queue.insert("new");
    assertEquals("new", queue.head());
    assertEquals("new", queue.remove());
    assertTrue(queue.isEmpty());
  }

  /** toString formats an empty, one-value, and multi-value queue. */
  @Test
  public void toString_queueContents_usesBracketAndCommaFormat() {
    Queue<Integer> queue = new Queue<Integer>();
    assertEquals("[]", queue.toString());

    queue.insert(4);
    assertEquals("[4]", queue.toString());

    queue.insert(8);
    queue.insert(15);
    assertEquals("[4,8,15]", queue.toString());
  }

  /** End to end: interleaved inserts and removals preserve the remaining order. */
  @Test
  public void endToEnd_interleavedOperations_preserveFifoAndEmptyState() {
    Queue<String> queue = new Queue<String>();
    queue.insert("A");
    queue.insert("B");
    assertEquals("A", queue.remove());
    queue.insert("C");
    assertEquals("[B,C]", queue.toString());
    assertEquals("B", queue.remove());
    assertFalse(queue.isEmpty());
    assertEquals("C", queue.head());
    assertEquals("C", queue.remove());
    assertTrue(queue.isEmpty());
  }
}
