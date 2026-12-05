package exercises.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MaxConsecutiveOnesTest {

  @Test
  void exemploDoEnunciado() {
    int[] nums = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};

    assertEquals(6, MaxConsecutiveOnes.maxConsecutiveOne(nums, 2));
  }

  @Test
  void semInversoesUsaAMaiorSequenciaDeUns() {
    int[] nums = {1, 0, 1, 1, 0, 1};

    assertEquals(2, MaxConsecutiveOnes.maxConsecutiveOne(nums, 0));
  }

  @Test
  void arrayVazio() {
    assertEquals(0, MaxConsecutiveOnes.maxConsecutiveOne(new int[] {}, 2));
  }
}
