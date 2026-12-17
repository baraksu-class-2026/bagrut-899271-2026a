public class Q02b {

  /**
   * Packs cubes from the queue into a new box, in arrival order, until the next cube cannot be
   * added. Cubes that were not packed remain in the queue.
   *
   * @param q the queue of cubes to pack
   * @return the packed box
   */
  public static Box packBox(Queue<Cube> q) {
    Box box = new Box();
    while (!q.isEmpty() && box.add(q.head())) {
      q.remove();
    }
    return box;
  }

  /**
   * Packs all cubes from the queue into boxes and prints whether at least one box is perfect.
   *
   * @param q the queue of cubes to pack; it is empty afterwards
   * @return the queue of packed boxes, in packing order
   */
  public static Queue<Box> packAll(Queue<Cube> q) {
    Queue<Box> boxes = new Queue<>();
    boolean anyPerfect = false;
    while (!q.isEmpty()) {
      Box box = packBox(q);
      if (box.isPerfect()) {
        anyPerfect = true;
      }
      boxes.insert(box);
    }
    System.out.println(anyPerfect ? "perfect" : "perfect not");
    return boxes;
  }
}
