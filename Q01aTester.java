import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class Q01aTester {

  /**
   * Converts a DigitCount list into a "digit:count" string for easy comparison.
   */
  private static String toText(Node<DigitCount> head) {
    StringBuilder sb = new StringBuilder();
    for (Node<DigitCount> p = head; p != null; p = p.getNext()) {
      if (sb.length() > 0) {
        sb.append(' ');
      }
      sb.append(p.getValue().getDigit()).append(':').append(p.getValue().getCount());
    }
    return sb.toString();
  }

  /** A single-digit number produces one node with count 1. */
  @Test
  public void buildList_singleDigit_returnsOneNode() {
    assertEquals("7:1", toText(Q01a.buildList(7)));
  }

  /** Repeated digits are counted and each digit appears once. */
  @Test
  public void buildList_repeatedDigits_countsOccurrences() {
    assertEquals("2:2 1:1 0:1", toText(Q01a.buildList(1220)));
  }

  /** The same digit repeated throughout yields a single node. */
  @Test
  public void buildList_sameDigitRepeated_returnsSingleNode() {
    assertEquals("9:4", toText(Q01a.buildList(9999)));
  }

  /** Digits absent from the number are excluded from the list. */
  @Test
  public void buildList_missingDigits_excludesThem() {
    assertEquals("1:2 0:2", toText(Q01a.buildList(1010)));
  }

  /** Every digit present is listed in descending order. */
  @Test
  public void buildList_allDigits_sortedDescending() {
    assertEquals("9:1 8:1 7:1 6:1 5:1 4:1 3:1 2:1 1:1 0:1",
        toText(Q01a.buildList(1234567890)));
  }

  /** Digits are sorted descending regardless of their order in the input. */
  @Test
  public void buildList_unorderedInput_sortedDescending() {
    assertEquals("8:1 5:1 3:1 1:2", toText(Q01a.buildList(13581)));
  }

  /** A list node holds a DigitCount whose fields match the digit and count. */
  @Test
  public void buildList_nodeValue_isDigitCount() {
    Node<DigitCount> head = Q01a.buildList(5);
    assertEquals(5, head.getValue().getDigit());
    assertEquals(1, head.getValue().getCount());
    assertNull(head.getNext());
  }
}
