package exercises.arrays_strings;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class IsUniqueTest {

  private final IsUnique isUnique = new IsUnique();

  @Test
  void caracteresUnicosComBitmask() {
    assertTrue(isUnique.isUniqueChars("abcdef"));
    assertFalse(isUnique.isUniqueChars("abcda"));
  }

  @Test
  void caracteresUnicosComHashtable() {
    assertTrue(isUnique.isUniqueChars3("abcdef"));
    assertFalse(isUnique.isUniqueChars3("abcda"));
    assertFalse(isUnique.isUniqueChars3("Aa"));
  }
}
