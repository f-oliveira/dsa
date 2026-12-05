package exercises.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FindMaxSumTest {

  @Test
  void exemploDoEnunciado() {
    assertEquals(9, FindMaxSum.findMaxSum(new int[] {2, 1, 5, 1, 3, 2}, 3));
  }

  @Test
  void janelaDoTamanhoDoArray() {
    assertEquals(6, FindMaxSum.findMaxSum(new int[] {1, 2, 3}, 3));
  }
}
