public class Q01a {

  /**
   * Builds a list of DigitCount objects, one per digit that appears in num,
   * sorted by digit in descending order.
   *
   * @param num a positive integer
   * @return the head of the linked list
   */
  public static Node<DigitCount> buildList(int num) {
    int[] counts = new int[10];
    int rest = num;
    while (rest > 0) {
      counts[rest % 10]++;
      rest /= 10;
    }

    Node<DigitCount> head = null;
    for (int digit = 0; digit <= 9; digit++) {
      if (counts[digit] > 0) {
        head = new Node<>(new DigitCount(digit, counts[digit]), head);
      }
    }
    return head;
  }
}
