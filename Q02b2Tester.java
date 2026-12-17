import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class Q02b2Tester {

  /** packAll returns one box per group of cubes, in packing order. */
  @Test
  public void packAll_mixedCubes_returnsBoxesInOrder() {
    Queue<Cube> q = new Queue<>();
    for (int i = 0; i < 3; i++) {
      q.insert(new Cube(5, 'R'));
    }
    q.insert(new Cube(5, 'B'));

    Queue<Box> boxes = Q02b.packAll(q);

    assertEquals(3, boxes.remove().getCount());
    assertEquals(1, boxes.remove().getCount());
    assertTrue(boxes.isEmpty());
    assertTrue(q.isEmpty());
  }
}
