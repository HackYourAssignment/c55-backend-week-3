package org.my.cache;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CacheTests {

  @Test
  void simpleTest() {
    assertEquals(2, 1 + 1);
  }

  @Test
  void putAndGetReturnsValue() {
    Cache<String> stringCache = new Cache<>();
    stringCache.put("name", "Daniel");
    assertEquals("Daniel", stringCache.get("name"));
  }

  @Test
  void getMissingReturnsNull() {
    Cache<String> stringCache = new Cache<>();
    assertNull(stringCache.get("city"));
  }

  @Test
  void removeReturnValueAndRemoves() {
    Cache<Integer> numberCache = new Cache<>();
    numberCache.put("Tata", 6757575);

    assertEquals(6757575, numberCache.remove("Tata"));
    assertNull(numberCache.get("Tata"));
  }

  @Test
  void sizeCountsEntries() {
    Cache<Integer> numberCache = new Cache<>();
    numberCache.put("Tata", 6757575);
    numberCache.put("Paul", 7878787);

    assertEquals(2, numberCache.size());
  }

  @Test
  void clearEmptiesCache() {
    Cache<String> cache = new Cache<>();
    cache.put("name", "Daniel");

    assertEquals(1, cache.size());
    cache.clear();
    assertEquals(0, cache.size());
  }
}