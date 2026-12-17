public class Q02a {
    public static int eval(Node<Integer> numHead, Node<Character> charHead, int len) {
        Node<Integer> numCurrent = numHead;
        Node<Character> charCurrent = charHead;
        int result = numCurrent.getValue();
        numCurrent = numCurrent.getNext();
        for (int i = 1; i < len && numCurrent != null && charCurrent != null; i++) {
            char op = charCurrent.getValue();
            int num = numCurrent.getValue();
            if (op == '+') {
                result += num;
            } else if (op == '-') {
                result -= num;
            }
            numCurrent = numCurrent.getNext();
            charCurrent = charCurrent.getNext();
        }
        return result;
    }

    public static boolean match(Node<Integer> numHead, Node<Character> charHead, int len,
            int value) {

        Node<Integer> numCurrent = numHead;
        Node<Character> charCurrent = charHead;

        while (numCurrent != null) {
            int result = eval(numCurrent, charCurrent, len);
            if (result == value) {
                return true;
            }

            numCurrent = numCurrent.getNext();
            if (charCurrent == null) {
                charCurrent = charCurrent.getNext();
            }

        }
        return false;
    }
}
