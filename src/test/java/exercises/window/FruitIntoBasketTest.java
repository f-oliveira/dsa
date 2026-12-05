package exercises.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FruitIntoBasketTest {

  @Test
  void exemploDoEnunciado() {
    assertEquals(4, FruitIntoBasket.fruitIntoBasket(new int[] {1, 2, 1, 2, 3}));
  }

  @Test
  void duasFrutasNoFimDoPercurso() {
    assertEquals(4, FruitIntoBasket.fruitIntoBasket(new int[] {1, 2, 3, 2, 2}));
  }

  @Test
  void umUnicoTipo() {
    assertEquals(3, FruitIntoBasket.fruitIntoBasket(new int[] {1, 1, 1}));
  }
}
