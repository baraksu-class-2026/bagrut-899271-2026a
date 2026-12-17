/**
 * Question 1, part a.
 */
public class Q01a {

  public static int remove_orders_get_count(Queue<Order> q, int id) {
    int count = 0;
    Queue<Order> tempQueue = new Queue<Order>();
    while (!q.isEmpty()) {
      Order current = q.remove();
      if (current.getId() == id) {
        count += current.getCount();
      } else {
        tempQueue.insert(current);
      }
    }
    while (!tempQueue.isEmpty()) {
      q.insert(tempQueue.remove());
    }
    return count;
  }

  public static Queue<Order> uniteOrders(Queue<Order> q1) {

    Queue<Order> result = new Queue<Order>();

    while (!q1.isEmpty()) {
      Order current = q1.head();
      int id = current.getId();
      int count = remove_orders_get_count(q1, id);
      result.insert(new Order(id, count));
    }
    return result;


  }
}
