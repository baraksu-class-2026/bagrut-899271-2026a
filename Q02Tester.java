import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** JUnit 4 tests for question 2 (Q02a), including end-to-end scenarios. */
public class Q02Tester {

  private static Node<Integer> nums(int... values) {
    Node<Integer> head = null;
    for (int i = values.length - 1; i >= 0; i--) {
      head = new Node<Integer>(values[i], head);
    }
    return head;
  }

  private static Node<Character> ops(String chars) {
    Node<Character> head = null;
    for (int i = chars.length() - 1; i >= 0; i--) {
      head = new Node<Character>(chars.charAt(i), head);
    }
    return head;
  }

  private static String listToString(Node<?> head) {
    StringBuilder sb = new StringBuilder();
    for (Node<?> p = head; p != null; p = p.getNext()) {
      sb.append(p.getValue()).append(' ');
    }
    return sb.toString();
  }

  // The exam example: 3 + 5 - 2 - 3 + 7
  private Node<Integer> numHead = nums(3, 5, 2, 3, 7);
  private Node<Character> charHead = ops("+--+");

  /** eval with len 1 returns the first number. */
  @Test
  public void eval_lenOne_returnsFirstNumber() {
    assertEquals(3, Q02a.eval(numHead, charHead, 1));
  }

  /** eval with len 3 gives 3 + 5 - 2 = 6. */
  @Test
  public void eval_lenThree_returnsSixAsInExample() {
    assertEquals(6, Q02a.eval(numHead, charHead, 3));
  }

  /** eval with len 2 gives 3 + 5 = 8. */
  @Test
  public void eval_lenTwo_addsSecondNumber() {
    assertEquals(8, Q02a.eval(numHead, charHead, 2));
  }

  /** eval with len larger than the chain evaluates the whole chain. */
  @Test
  public void eval_lenLargerThanChain_evaluatesAllNumbers() {
    assertEquals(10, Q02a.eval(numHead, charHead, 8));
  }

  /** eval with len equal to the chain length evaluates the whole chain. */
  @Test
  public void eval_lenEqualsChainLength_evaluatesAllNumbers() {
    assertEquals(10, Q02a.eval(numHead, charHead, 5));
  }

  /** eval starting from the second nodes gives 5 - 2 - 3 = 0. */
  @Test
  public void eval_startFromSecondNodes_usesFirstOpOfThatPosition() {
    assertEquals(0, Q02a.eval(numHead.getNext(), charHead.getNext(), 3));
  }

  /** eval with a single number and no operators returns that number. */
  @Test
  public void eval_singleNumber_returnsIt() {
    assertEquals(-4, Q02a.eval(nums(-4), null, 5));
  }

  /** eval handles a subtraction first. */
  @Test
  public void eval_leadingMinus_subtractsSecondNumber() {
    assertEquals(-5, Q02a.eval(nums(0, 5), ops("-"), 2));
  }

  /** eval does not change the given chains. */
  @Test
  public void eval_afterCall_chainsAreUnchanged() {
    Q02a.eval(numHead, charHead, 5);
    assertEquals("3 5 2 3 7 ", listToString(numHead));
    assertEquals("+ - - + ", listToString(charHead));
  }

  /** match finds val 0 starting from the second node (5 - 2 - 3). */
  @Test
  public void match_valueInMiddle_returnsTrue() {
    assertTrue(Q02a.match(numHead, charHead, 3, 0));
  }

  /** match finds val 10 in the short tail (3 + 7). */
  @Test
  public void match_valueInShortTail_returnsTrue() {
    assertTrue(Q02a.match(numHead, charHead, 3, 10));
  }

  /** match finds the value at the very first position. */
  @Test
  public void match_valueAtStart_returnsTrue() {
    assertTrue(Q02a.match(numHead, charHead, 3, 6));
  }

  /** match returns false, without failing, when no sequence gives the value. */
  @Test
  public void match_valueNotFound_returnsFalse() {
    assertFalse(Q02a.match(numHead, charHead, 3, 1000));
  }

  /** match with len 1 finds any single number in the chain, including the last one. */
  @Test
  public void match_lenOne_findsAnyNumberIncludingLast() {
    assertTrue(Q02a.match(numHead, charHead, 1, 3));
    assertTrue(Q02a.match(numHead, charHead, 1, 7));
    assertFalse(Q02a.match(numHead, charHead, 1, 4));
  }

  /** match with len bigger than the chain still checks every start position. */
  @Test
  public void match_lenLargerThanChain_checksEveryStart() {
    assertTrue(Q02a.match(numHead, charHead, 100, 10));
    assertTrue(Q02a.match(numHead, charHead, 100, 7));
    assertFalse(Q02a.match(numHead, charHead, 100, 4));
  }

  /** match works with a single node and no operators. */
  @Test
  public void match_singleNode_comparesItsValue() {
    assertTrue(Q02a.match(nums(9), null, 3, 9));
    assertFalse(Q02a.match(nums(9), null, 3, 8));
  }

  /** match does not change the given chains. */
  @Test
  public void match_afterCall_chainsAreUnchanged() {
    Q02a.match(numHead, charHead, 3, 1000);
    assertEquals("3 5 2 3 7 ", listToString(numHead));
    assertEquals("+ - - + ", listToString(charHead));
  }

  /** End to end: match agrees with eval over every start position and length. */
  @Test
  public void endToEnd_matchAgreesWithBruteForce() {
    int[] values = {4, -3, 8, 0, 6, 2, -7};
    String operators = "+-++--";
    Node<Integer> n = nums(values);
    Node<Character> c = ops(operators);

    for (int len = 1; len <= values.length + 2; len++) {
      for (int target = -30; target <= 30; target++) {
        boolean expected = false;
        for (int start = 0; start < values.length; start++) {
          int sum = values[start];
          for (int k = 1; k < len && start + k < values.length; k++) {
            sum += operators.charAt(start + k - 1) == '+' ? values[start + k] : -values[start + k];
          }
          if (sum == target) {
            expected = true;
          }
        }
        assertEquals("len=" + len + " target=" + target, expected, Q02a.match(n, c, len, target));
      }
    }
  }
}
