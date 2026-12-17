import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class Q02aTester {

  /** An empty box is not perfect. */
  @Test
  public void isPerfect_emptyBox_returnsFalse() {
    Box box = new Box();
    assertFalse(box.isPerfect());
  }

  /** A box with only two cubes is not perfect. */
  @Test
  public void isPerfect_twoCubes_returnsFalse() {
    Box box = new Box();
    assertTrue(box.add(new Cube(5, 'R')));
    assertTrue(box.add(new Cube(5, 'R')));
    assertFalse(box.isPerfect());
  }

  /** Three cubes with the same size and type form a perfect box. */
  @Test
  public void isPerfect_threeSameSizeAndType_returnsTrue() {
    Box box = new Box();
    assertTrue(box.add(new Cube(5, 'R')));
    assertTrue(box.add(new Cube(5, 'R')));
    assertTrue(box.add(new Cube(5, 'R')));
    assertTrue(box.isPerfect());
  }

  /** Three cubes of the same size but mixed types are not perfect. */
  @Test
  public void isPerfect_sameSizeMixedTypes_returnsFalse() {
    Box box = new Box();
    assertTrue(box.add(new Cube(5, 'R')));
    assertTrue(box.add(new Cube(5, 'B')));
    assertTrue(box.add(new Cube(5, 'R')));
    assertFalse(box.isPerfect());
  }

  /** Three cubes of the same type but mixed sizes are not perfect. */
  @Test
  public void isPerfect_sameTypeMixedSizes_returnsFalse() {
    Box box = new Box();
    assertTrue(box.add(new Cube(5, 'R')));
    assertTrue(box.add(new Cube(7, 'R')));
    assertTrue(box.add(new Cube(5, 'R')));
    assertFalse(box.isPerfect());
  }
}
