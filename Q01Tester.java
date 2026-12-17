import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.Test;

/** JUnit 4 tests for question 1 (Q01a and Q01b), including end-to-end scenarios. */
public class Q01Tester {

  private static Queue<Order> orders(int... idCountPairs) {
    Queue<Order> q = new Queue<Order>();
    for (int i = 0; i < idCountPairs.length; i += 2) {
      q.insert(new Order(idCountPairs[i], idCountPairs[i + 1]));
    }
    return q;
  }

  private static Map<Integer, Integer> totalsOf(Queue<Order> q) {
    Map<Integer, Integer> totals = new HashMap<Integer, Integer>();
    while (!q.isEmpty()) {
      Order o = q.remove();
      assertTrue("id " + o.getId() + " appears more than once", !totals.containsKey(o.getId()));
      totals.put(o.getId(), o.getCount());
    }
    return totals;
  }

  private static List<Integer> idsOf(Queue<Integer> q) {
    List<Integer> ids = new ArrayList<Integer>();
    while (!q.isEmpty()) {
      ids.add(q.remove());
    }
    return ids;
  }

  private static Map<Integer, Integer> expected(int... idCountPairs) {
    Map<Integer, Integer> m = new HashMap<Integer, Integer>();
    for (int i = 0; i < idCountPairs.length; i += 2) {
      m.put(idCountPairs[i], idCountPairs[i + 1]);
    }
    return m;
  }

  /** removeOrdersGetCount sums and removes all orders of the id, keeping the others in order. */
  @Test
  public void removeOrdersGetCount_idPresent_removesAndSums() {
    Queue<Order> q = orders(1, 20, 2, 3, 1, 15, 3, 4, 1, 30);
    assertEquals(65, Q01a.remove_orders_get_count(q, 1));
    assertEquals("2:3,3:4", idsAndCounts(q));
  }

  /** remove_orders_get_count returns 0 and keeps the queue when the id is absent. */
  @Test
  public void removeOrdersGetCount_idAbsent_returnsZeroQueueUnchanged() {
    Queue<Order> q = orders(1, 20, 2, 3);
    assertEquals(0, Q01a.remove_orders_get_count(q, 9));
    assertEquals("1:20,2:3", idsAndCounts(q));
  }

  /** remove_orders_get_count on an empty queue returns 0. */
  @Test
  public void removeOrdersGetCount_emptyQueue_returnsZero() {
    Queue<Order> q = new Queue<Order>();
    assertEquals(0, Q01a.remove_orders_get_count(q, 1));
    assertTrue(q.isEmpty());
  }

  /** remove_orders_get_count removes everything when all orders belong to the id. */
  @Test
  public void removeOrdersGetCount_allSameId_emptiesQueue() {
    Queue<Order> q = orders(5, 1, 5, 2, 5, 3);
    assertEquals(6, Q01a.remove_orders_get_count(q, 5));
    assertTrue(q.isEmpty());
  }

  private static String idsAndCounts(Queue<Order> q) {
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

  /** uniteOrders on an empty queue returns an empty queue. */
  @Test
  public void uniteOrders_emptyQueue_returnsEmpty() {
    assertTrue(Q01a.uniteOrders(new Queue<Order>()).isEmpty());
    assertTrue(Q01b.uniteOrders(new Queue<Order>()).isEmpty());
  }

  /** uniteOrders keeps a single order unchanged. */
  @Test
  public void uniteOrders_singleOrder_returnsSameOrder() {
    assertEquals(expected(7, 12), totalsOf(Q01a.uniteOrders(orders(7, 12))));
    assertEquals(expected(7, 12), totalsOf(Q01b.uniteOrders(orders(7, 12))));
  }

  /** uniteOrders sums the example from the exam (20 + 15 + 30 = 65). */
  @Test
  public void uniteOrders_sameCustomerThreeOrders_returnsSingleOrderWithTotal() {
    assertEquals(expected(1, 65), totalsOf(Q01a.uniteOrders(orders(1, 20, 1, 15, 1, 30))));
    assertEquals(expected(1, 65), totalsOf(Q01b.uniteOrders(orders(1, 20, 1, 15, 1, 30))));
  }

  /** uniteOrders handles customers interleaved in arbitrary positions. */
  @Test
  public void uniteOrders_interleavedCustomers_sumsPerCustomer() {
    Map<Integer, Integer> want = expected(1, 65, 2, 8, 3, 4);
    assertEquals(want, totalsOf(Q01a.uniteOrders(orders(1, 20, 2, 3, 1, 15, 3, 4, 1, 30, 2, 5))));
    assertEquals(want, totalsOf(Q01b.uniteOrders(orders(1, 20, 2, 3, 1, 15, 3, 4, 1, 30, 2, 5))));
  }

  /** uniteOrders keeps all orders when every customer is different. */
  @Test
  public void uniteOrders_allDistinctCustomers_keepsAll() {
    Map<Integer, Integer> want = expected(1, 1, 2, 2, 3, 3);
    assertEquals(want, totalsOf(Q01a.uniteOrders(orders(3, 3, 1, 1, 2, 2))));
    assertEquals(want, totalsOf(Q01b.uniteOrders(orders(3, 3, 1, 1, 2, 2))));
  }

  /** uniteOrders returns a new queue and leaves no orders in the input queue. */
  @Test
  public void uniteOrders_afterCall_inputQueueIsEmpty() {
    Queue<Order> in = orders(1, 1, 1, 2);
    Queue<Order> out = Q01a.uniteOrders(in);
    assertTrue(in.isEmpty());
    assertEquals(expected(1, 3), totalsOf(out));
  }

  /** preferredClients on an empty queue returns an empty queue. */
  @Test
  public void preferredClients_emptyQueue_returnsEmpty() {
    assertTrue(Q01b.preferredClients(new Queue<Order>()).isEmpty());
  }

  /** preferredClients treats exactly 10 products as preferred and 9 as regular. */
  @Test
  public void preferredClients_boundaryTenAndNine_tenIsPreferred() {
    List<Integer> ids = idsOf(Q01b.preferredClients(orders(1, 9, 2, 10)));
    assertEquals(2, ids.size());
    assertEquals(Integer.valueOf(2), ids.get(0));
    assertEquals(Integer.valueOf(1), ids.get(1));
  }

  /** preferredClients uses the customer's total, not each single order. */
  @Test
  public void preferredClients_smallOrdersAddUp_customerIsPreferred() {
    List<Integer> ids = idsOf(Q01b.preferredClients(orders(1, 5, 2, 3, 1, 5)));
    assertEquals(2, ids.size());
    assertEquals(Integer.valueOf(1), ids.get(0));
    assertEquals(Integer.valueOf(2), ids.get(1));
  }

  /** preferredClients lists every id once with all preferred clients before regular ones. */
  @Test
  public void preferredClients_mixedCustomers_preferredFirstEachIdOnce() {
    List<Integer> ids =
        idsOf(Q01b.preferredClients(orders(1, 4, 2, 50, 3, 1, 4, 10, 1, 4, 5, 2, 2, 5, 3, 1)));
    assertEquals(5, ids.size());
    assertEquals(new java.util.HashSet<Integer>(java.util.Arrays.asList(2, 4, 1)),
        new java.util.HashSet<Integer>(ids.subList(0, 3)));
    assertEquals(new java.util.HashSet<Integer>(java.util.Arrays.asList(3, 5)),
        new java.util.HashSet<Integer>(ids.subList(3, 5)));
  }

  /** preferredClients with only regular customers returns them all. */
  @Test
  public void preferredClients_onlyRegular_returnsAll() {
    List<Integer> ids = idsOf(Q01b.preferredClients(orders(1, 1, 2, 2, 1, 3)));
    assertEquals(2, ids.size());
    assertTrue(ids.contains(1));
    assertTrue(ids.contains(2));
  }

  /** preferredClients with only preferred customers returns them all. */
  @Test
  public void preferredClients_onlyPreferred_returnsAll() {
    List<Integer> ids = idsOf(Q01b.preferredClients(orders(1, 10, 2, 11, 3, 100)));
    assertEquals(3, ids.size());
  }

  /** End to end: a full day of orders is united and then split into preferred and regular. */
  @Test
  public void endToEnd_dayOfOrders_unitedThenClassified() {
    int[] day = {101, 20, 102, 3, 101, 15, 103, 9, 104, 4, 101, 30, 102, 6, 104, 5, 105, 1};

    Map<Integer, Integer> united = totalsOf(Q01a.uniteOrders(orders(day)));
    assertEquals(expected(101, 65, 102, 9, 103, 9, 104, 9, 105, 1), united);

    List<Integer> ids = idsOf(Q01b.preferredClients(orders(day)));
    assertEquals(5, ids.size());
    assertEquals(Integer.valueOf(101), ids.get(0));
    assertTrue(ids.subList(1, 5).containsAll(java.util.Arrays.asList(102, 103, 104, 105)));
  }

  /** End to end: classification is consistent with the united totals for many customers. */
  @Test
  public void endToEnd_manyCustomers_classificationMatchesTotals() {
    Queue<Order> q = new Queue<Order>();
    Map<Integer, Integer> sums = new HashMap<Integer, Integer>();
    for (int i = 0; i < 200; i++) {
      int id = i % 17;
      int count = (i * 7) % 5 + 1;
      q.insert(new Order(id, count));
      Integer old = sums.get(id);
      sums.put(id, old == null ? count : old + count);
    }
    List<Integer> ids = idsOf(Q01b.preferredClients(q));
    assertEquals(sums.size(), ids.size());
    boolean seenRegular = false;
    for (Integer id : ids) {
      boolean preferred = sums.get(id) >= 10;
      if (!preferred) {
        seenRegular = true;
      }
      assertTrue("preferred client listed after a regular one", !(preferred && seenRegular));
    }
  }
}
