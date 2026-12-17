import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** JUnit 4 tests for Q01b, including end-to-end scenarios. */
public class Q01bTester {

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

  private static String drainIds(Queue<Integer> q) {
    StringBuilder sb = new StringBuilder();
    while (!q.isEmpty()) {
      if (sb.length() > 0) {
        sb.append(',');
      }
      sb.append(q.remove());
    }
    return sb.toString();
  }

  /** remove_orders_get_count sums and removes the id's orders, keeping the others in order. */
  @Test
  public void removeOrdersGetCount_idPresent_sumsAndKeepsOthersInOrder() {
    Queue<Order> q = orders(1, 20, 2, 3, 1, 15, 3, 4, 1, 30);
    assertEquals(65, Q01b.remove_orders_get_count(q, 1));
    assertEquals("2:3,3:4", drain(q));
  }

  /** remove_orders_get_count returns 0 and leaves the queue unchanged when the id is absent. */
  @Test
  public void removeOrdersGetCount_idAbsent_returnsZeroQueueUnchanged() {
    Queue<Order> q = orders(1, 20, 2, 3);
    assertEquals(0, Q01b.remove_orders_get_count(q, 9));
    assertEquals("1:20,2:3", drain(q));
  }

  /** remove_orders_get_count on an empty queue returns 0. */
  @Test
  public void removeOrdersGetCount_emptyQueue_returnsZero() {
    Queue<Order> q = new Queue<Order>();
    assertEquals(0, Q01b.remove_orders_get_count(q, 1));
    assertTrue(q.isEmpty());
  }

  /** remove_orders_get_count empties the queue when every order has the id. */
  @Test
  public void removeOrdersGetCount_allSameId_emptiesQueue() {
    Queue<Order> q = orders(5, 1, 5, 2, 5, 3);
    assertEquals(6, Q01b.remove_orders_get_count(q, 5));
    assertTrue(q.isEmpty());
  }

  /** uniteOrders on an empty queue returns an empty queue. */
  @Test
  public void uniteOrders_emptyQueue_returnsEmpty() {
    assertTrue(Q01b.uniteOrders(new Queue<Order>()).isEmpty());
  }

  /** uniteOrders sums one customer's orders (20 + 15 + 30 = 65). */
  @Test
  public void uniteOrders_sameCustomer_returnsSingleOrderWithTotal() {
    assertEquals("1:65", drain(Q01b.uniteOrders(orders(1, 20, 1, 15, 1, 30))));
  }

  /** uniteOrders keeps customers in order of first appearance. */
  @Test
  public void uniteOrders_interleavedCustomers_sumsPerCustomerInFirstSeenOrder() {
    Queue<Order> q = orders(1, 20, 2, 3, 1, 15, 3, 4, 1, 30, 2, 5);
    assertEquals("1:65,2:8,3:4", drain(Q01b.uniteOrders(q)));
  }

  /** uniteOrders returns a new queue and empties the input queue. */
  @Test
  public void uniteOrders_afterCall_inputQueueIsEmptyAndResultIsNewQueue() {
    Queue<Order> in = orders(1, 1, 1, 2);
    Queue<Order> out = Q01b.uniteOrders(in);
    assertNotSame(in, out);
    assertTrue(in.isEmpty());
    assertEquals("1:3", drain(out));
  }

  /** preferredClients on an empty queue returns an empty queue. */
  @Test
  public void preferredClients_emptyQueue_returnsEmpty() {
    Queue<Order> in = new Queue<Order>();
    assertTrue(Q01b.preferredClients(in).isEmpty());
    assertTrue(in.isEmpty());
  }

  /** preferredClients treats exactly 10 products as preferred and 9 as regular. */
  @Test
  public void preferredClients_boundaryTenAndNine_tenIsPreferred() {
    assertEquals("2,1", drainIds(Q01b.preferredClients(orders(1, 9, 2, 10))));
  }

  /** preferredClients adds up a customer's orders before classifying. */
  @Test
  public void preferredClients_smallOrdersAddUp_customerIsPreferred() {
    assertEquals("1,2", drainIds(Q01b.preferredClients(orders(1, 5, 2, 3, 1, 5))));
  }

  /** preferredClients lists preferred clients first, then regular ones, each id once. */
  @Test
  public void preferredClients_mixedCustomers_preferredFirstEachIdOnce() {
    Queue<Order> q = orders(1, 4, 2, 50, 3, 1, 4, 10, 1, 4, 5, 2, 2, 5, 3, 1);
    assertEquals("2,4,1,3,5", drainIds(Q01b.preferredClients(q)));
  }

  /** preferredClients with only regular customers returns them all in first-seen order. */
  @Test
  public void preferredClients_onlyRegular_returnsAll() {
    assertEquals("1,2", drainIds(Q01b.preferredClients(orders(1, 1, 2, 2, 1, 3))));
  }

  /** preferredClients with only preferred customers returns them all in first-seen order. */
  @Test
  public void preferredClients_onlyPreferred_returnsAll() {
    assertEquals("1,2,3", drainIds(Q01b.preferredClients(orders(1, 10, 2, 11, 3, 100))));
  }

  /** preferredClients refills the input queue with the united orders. */
  @Test
  public void preferredClients_afterCall_inputQueueHoldsUnitedOrders() {
    Queue<Order> q = orders(1, 4, 2, 50, 1, 7);
    Q01b.preferredClients(q);
    assertEquals("1:11,2:50", drain(q));
  }

  /** End to end: a day of orders is classified into preferred and regular customers. */
  @Test
  public void endToEnd_dayOfOrders_preferredThenRegular() {
    Queue<Order> q =
        orders(101, 20, 102, 3, 101, 15, 103, 9, 104, 4, 101, 30, 102, 6, 104, 5, 105, 1);
    assertEquals("101,102,103,104,105", drainIds(Q01b.preferredClients(q)));
  }

  /** End to end: classification is repeatable because the input queue is restored united. */
  @Test
  public void endToEnd_callTwice_sameResult() {
    Queue<Order> q = orders(1, 6, 2, 3, 1, 4, 3, 12, 2, 1);
    assertEquals("1,3,2", drainIds(Q01b.preferredClients(q)));
    assertEquals("1,3,2", drainIds(Q01b.preferredClients(q)));
  }
}
