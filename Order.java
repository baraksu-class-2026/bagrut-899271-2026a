/**
 * A customer's order.
 */
public class Order {
  private int _id;
  private int _count;

  public Order(int id, int count) {
    _id = id;
    _count = count;
  }

  public int getId() {
    return _id;
  }

  public int getCount() {
    return _count;
  }

  public void setId(int id) {
    _id = id;
  }

  public void setCount(int count) {
    _count = count;
  }
}
