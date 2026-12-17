import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class Q02b1Tester {

  /** Packing stops at the first cube that does not fit and leaves it in the queue. */
  @Test
  public void packBox_incompatibleCube_stopsAndKeepsIt() {
    Queue<Cube> q = new Queue<>();
    q.insert(new Cube(5, 'R'));
    q.insert(new Cube(5, 'B'));
    q.insert(new Cube(7, 'G'));
    q.insert(new Cube(5, 'R'));

    Box box = Q02b.packBox(q);

    assertEquals(2, box.getCount());
    assertEquals(7, q.remove().getSize());
    assertEquals(5, q.remove().getSize());
    assertTrue(q.isEmpty());
  }

  /** A box holds at most three cubes; the remaining cube stays in the queue. */
  @Test
  public void packBox_fullBox_leavesRemainingCubes() {
    Queue<Cube> q = new Queue<>();
    for (int i = 0; i < 4; i++) {
      q.insert(new Cube(5, 'R'));
    }

    Box box = Q02b.packBox(q);

    assertEquals(3, box.getCount());
    assertTrue(box.isPerfect());
    q.remove();
    assertTrue(q.isEmpty());
  }
}

