public class Box {
  private Cube[] cubes;
  private int count;

  public Box() {
    this.cubes = new Cube[3];
    this.count = 0;
  }

  /**
   * Returns the cubes array.
   *
   * @return the array of cubes
   */
  public Cube[] getCubes() {
    return cubes;
  }

  /**
   * Returns the number of cubes in the box.
   *
   * @return the cube count
   */
  public int getCount() {
    return count;
  }

  /**
   * Adds a cube if the box has room and all cubes share the new cube's type or all share its size.
   *
   * @param cube the cube to add
   * @return true if the cube was added, false otherwise
   */
  public boolean add(Cube cube) {
    if (count == cubes.length) {
      return false;
    }
    boolean sameType = true;
    boolean sameSize = true;
    for (int i = 0; i < count; i++) {
      if (cubes[i].getType() != cube.getType()) {
        sameType = false;
      }
      if (cubes[i].getSize() != cube.getSize()) {
        sameSize = false;
      }
    }
    if (!sameType && !sameSize) {
      return false;
    }
    cubes[count] = cube;
    count++;
    return true;
  }

  /**
   * Returns true if the box holds 3 cubes that share both type and size.
   *
   * @return true if the box is perfect, false otherwise
   */
  public boolean isPerfect() {
    if (count != cubes.length) {
      return false;
    }
    for (int i = 1; i < count; i++) {
      if (cubes[i].getType() != cubes[0].getType() || cubes[i].getSize() != cubes[0].getSize()) {
        return false;
      }
    }
    return true;
  }


}
