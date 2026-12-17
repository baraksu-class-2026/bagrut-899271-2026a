public class DigitCount {
  private int digit;
  private int count;

  /**
   * Creates a DigitCount with the given digit and count.
   *
   * @param digit the digit value
   * @param count the number of occurrences of the digit
   */
  public DigitCount(int digit, int count) {
    this.digit = digit;
    this.count = count;
  }

  /**
   * Returns the digit.
   *
   * @return the digit
   */
  public int getDigit() {
    return digit;
  }

  /**
   * Sets the digit.
   *
   * @param digit the new digit value
   */
  public void setDigit(int digit) {
    this.digit = digit;
  }

  /**
   * Returns the count.
   *
   * @return the count
   */
  public int getCount() {
    return count;
  }

  /**
   * Sets the count.
   *
   * @param count the new count value
   */
  public void setCount(int count) {
    this.count = count;
  }
}
