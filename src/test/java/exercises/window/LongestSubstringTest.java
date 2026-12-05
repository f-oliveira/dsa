package exercises.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LongestSubstringTest {

  @Test
  void exemploClassico() {
    assertEquals(3, LongestSubstring.lengthOfLongestSubstring("abcabcbb"));
  }

  @Test
  void todosOsCaracteresRepetidos() {
    assertEquals(1, LongestSubstring.lengthOfLongestSubstring("bbbbb"));
  }

  @Test
  void stringVazia() {
    assertEquals(0, LongestSubstring.lengthOfLongestSubstring(""));
  }
}
