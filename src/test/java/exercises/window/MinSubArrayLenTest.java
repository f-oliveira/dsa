package exercises.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MinSubArrayLenTest {

  @Test
  void exemploDoEnunciado() {
    assertEquals(2, MinSubArrayLen.minSubArrayLen(7, new int[] {2, 3, 1, 2, 4, 3}));
  }

  @Test
  void umElementoJaAtingeOAlvo() {
    assertEquals(1, MinSubArrayLen.minSubArrayLen(4, new int[] {1, 4, 4}));
  }

  @Test
  void nenhumSubArrayAtingeOAlvo() {
    assertEquals(0, MinSubArrayLen.minSubArrayLen(11, new int[] {1, 1, 1, 1}));
  }
}
