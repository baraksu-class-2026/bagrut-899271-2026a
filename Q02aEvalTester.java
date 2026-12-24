import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** JUnit 4 tests for Q02a.eval. */
public class Q02aEvalTester {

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
}
