import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** JUnit 4 tests for Q01a, including end-to-end scenarios. */
public class Q01aTester {

  private static Queue<Order> orders(int... idCountPairs) {
    Queue<Order> q = new Queue<Order>();
    for (int i = 0; i < idCountPairs.length; i += 2) {
      q.insert(new Order(idCountPairs[i], idCountPairs[i + 1]));
    }
    return q;
  }

  private static String drain(Queue<Order> q) {
    StringBuilder sb = new StringBuilder();
    while (!q.isEmpty()) {
      Order o = q.remove();
      if (sb.length() > 0) {
        sb.append(',');
      }
      sb.append(o.getId()).append(':').append(o.getCount());
    }
    return sb.toString();
  }

  /** remove_orders_get_count sums and removes the id's orders, keeping the others in order. */
  @Test
  public void removeOrdersGetCount_idPresent_sumsAndKeepsOthersInOrder() {
    Queue<Order> q = orders(1, 20, 2, 3, 1, 15, 3, 4, 1, 30);
    assertEquals(65, Q01a.remove_orders_get_count(q, 1));
    assertEquals("2:3,3:4", drain(q));
  }

  /** remove_orders_get_count returns 0 and leaves the queue unchanged when the id is absent. */
  @Test
  public void removeOrdersGetCount_idAbsent_returnsZeroQueueUnchanged() {
    Queue<Order> q = orders(1, 20, 2, 3);
    assertEquals(0, Q01a.remove_orders_get_count(q, 9));
    assertEquals("1:20,2:3", drain(q));
  }

  /** remove_orders_get_count on an empty queue returns 0. */
  @Test
  public void removeOrdersGetCount_emptyQueue_returnsZero() {
    Queue<Order> q = new Queue<Order>();
    assertEquals(0, Q01a.remove_orders_get_count(q, 1));
    assertTrue(q.isEmpty());
  }

  /** remove_orders_get_count empties the queue when every order has the id. */
  @Test
  public void removeOrdersGetCount_allSameId_emptiesQueue() {
    Queue<Order> q = orders(5, 1, 5, 2, 5, 3);
    assertEquals(6, Q01a.remove_orders_get_count(q, 5));
    assertTrue(q.isEmpty());
  }

  /** remove_orders_get_count with a single matching order empties the queue. */
  @Test
  public void removeOrdersGetCount_singleMatchingOrder_returnsItsCount() {
    Queue<Order> q = orders(4, 7);
    assertEquals(7, Q01a.remove_orders_get_count(q, 4));
    assertTrue(q.isEmpty());
  }

  /** uniteOrders on an empty queue returns an empty queue. */
  @Test
  public void uniteOrders_emptyQueue_returnsEmpty() {
    assertTrue(Q01a.uniteOrders(new Queue<Order>()).isEmpty());
  }

  /** uniteOrders keeps a single order unchanged. */
  @Test
  public void uniteOrders_singleOrder_returnsSameValues() {
    assertEquals("7:12", drain(Q01a.uniteOrders(orders(7, 12))));
  }

  /** uniteOrders sums one customer's orders (20 + 15 + 30 = 65). */
  @Test
  public void uniteOrders_sameCustomer_returnsSingleOrderWithTotal() {
    assertEquals("1:65", drain(Q01a.uniteOrders(orders(1, 20, 1, 15, 1, 30))));
  }

  /** uniteOrders keeps customers in order of first appearance. */
  @Test
  public void uniteOrders_interleavedCustomers_sumsPerCustomerInFirstSeenOrder() {
    Queue<Order> q = orders(1, 20, 2, 3, 1, 15, 3, 4, 1, 30, 2, 5);
    assertEquals("1:65,2:8,3:4", drain(Q01a.uniteOrders(q)));
  }

  /** uniteOrders keeps every order when all customers are different. */
  @Test
  public void uniteOrders_allDistinctCustomers_keepsAllInOrder() {
    assertEquals("3:3,1:1,2:2", drain(Q01a.uniteOrders(orders(3, 3, 1, 1, 2, 2))));
  }

  /** uniteOrders returns a new queue and empties the input queue. */
  @Test
  public void uniteOrders_afterCall_inputQueueIsEmptyAndResultIsNewQueue() {
    Queue<Order> in = orders(1, 1, 1, 2);
    Queue<Order> out = Q01a.uniteOrders(in);
    assertNotSame(in, out);
    assertTrue(in.isEmpty());
    assertEquals("1:3", drain(out));
  }

  /** End to end: a full day of orders is united per customer. */
  @Test
  public void endToEnd_dayOfOrders_unitedPerCustomer() {
    Queue<Order> q =
        orders(101, 20, 102, 3, 101, 15, 103, 9, 104, 4, 101, 30, 102, 6, 104, 5, 105, 1);
    assertEquals("101:65,102:9,103:9,104:9,105:1", drain(Q01a.uniteOrders(q)));
  }

  /** End to end: removing one customer and then uniting the rest gives the remaining totals. */
  @Test
  public void endToEnd_removeCustomerThenUnite_remainingCustomersUnited() {
    Queue<Order> q = orders(1, 2, 2, 3, 1, 4, 3, 5, 2, 6);
    assertEquals(6, Q01a.remove_orders_get_count(q, 1));
    assertEquals("2:9,3:5", drain(Q01a.uniteOrders(q)));
  }
}
