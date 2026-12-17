import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class Q01bTester {

  /** The largest arrangement of the digits of 3389920 is 9983320. */
  @Test
  public void buildMaxNum_exampleOne_returnsLargestArrangement() {
    assertEquals(9983320, Q01b.buildMaxNum(3389920));
  }

  /** Different numbers with the same digits produce the same maximum. */
  @Test
  public void buildMaxNum_sameDigitsDifferentOrder_returnsSameMax() {
    assertEquals(9983320, Q01b.buildMaxNum(9389302));
  }

  /** A single digit is its own maximum. */
  @Test
  public void buildMaxNum_singleDigit_returnsSameDigit() {
    assertEquals(7, Q01b.buildMaxNum(7));
  }
}
