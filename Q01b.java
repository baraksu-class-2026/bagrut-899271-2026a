public class Q01b {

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

  public static int buildMaxNum(int num) {
    Node<DigitCount> lst = buildList(num);
    int newNum = 0;

    while (lst != null) {
      DigitCount dc = lst.getValue();
      for (int i = 0; i < dc.getCount(); i++) {
        newNum = newNum * 10 + dc.getDigit();
      }
      lst = lst.getNext();
    }

    return newNum;
  }

  
}