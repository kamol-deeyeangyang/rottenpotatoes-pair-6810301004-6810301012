package th.ac.cdti.rottenpotatoes.kata;

import java.util.ArrayList;
import java.util.List;

/** String calculator kata: sums the numbers in a string separated by commas or newlines. */
public final class StringCalculator {

  private StringCalculator() {}

  /**
   * Adds the integers in {@code numbers}, separated by commas or newlines.
   *
   * @param numbers the numbers to add, for example {@code "1\n2,3"}; the empty string means none
   * @return the sum of the numbers, or 0 for the empty string
   * @throws IllegalArgumentException if any number is negative; the message lists every negative,
   *     for example {@code "negatives not allowed: -2, -3"}
   */
  public static int add(String numbers) {
    if (numbers.isEmpty()) {
      return 0;
    }
    int sum = 0;
    List<String> negatives = new ArrayList<>();
    for (String part : numbers.split("[,\n]")) {
      int n = Integer.parseInt(part);
      if (n < 0) {
        negatives.add(part);
      }
      sum += n;
    }
    if (!negatives.isEmpty()) {
      throw new IllegalArgumentException(
          "negatives not allowed: " + String.join(", ", negatives));
    }
    return sum;
  }
}
