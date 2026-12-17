public class Cube {
  private int size;
  private char type;

  /**
   * Creates a cube with the given size and type.
   *
   * @param size the size in square centimeters
   * @param type the cube type
   */
  public Cube(int size, char type) {
    this.size = size;
    this.type = type;
  }

  /**
   * Returns the size of the cube.
   *
   * @return the size in square centimeters
   */
  public int getSize() {
    return size;
  }

  /**
   * Returns the type of the cube.
   *
   * @return the cube type
   */
  public char getType() {
    return type;
  }
}
