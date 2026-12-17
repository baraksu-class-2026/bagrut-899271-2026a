/**
 * Question 1, part a.
 */
public class Q01b {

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

  public static Queue<Integer> preferredClients(Queue<Order> q1) {

    Queue<Order> tempQueue = new Queue<Order>();
    Queue<Integer> result = new Queue<Integer>();
    Queue<Integer> preferred = new Queue<Integer>();
    Queue<Integer> nonPreferred = new Queue<Integer>();

    Queue<Order> oneQueue = uniteOrders(q1);

    while (!oneQueue.isEmpty()) {
      Order current = oneQueue.remove();
      if (current.getCount() >= 10) {
        preferred.insert(current.getId());
      } else {
        nonPreferred.insert(current.getId());
      }
      tempQueue.insert(current);
    }

    while (!preferred.isEmpty()) {
      result.insert(preferred.remove());
    }
    while (!nonPreferred.isEmpty()) {
      result.insert(nonPreferred.remove());
    }
    while (!tempQueue.isEmpty()) {
      q1.insert(tempQueue.remove());
    }
    return result;
  }
}
