package org.my.cache;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CacheTests {

  @Test
  void testPutAndGet() {
    Cache<String> stringCache = new Cache<>();
    // Test putting an item into the cache
    stringCache.put("0056", "Sun & Moon");
    // verify that getting the item returns the correct value
    assertEquals("Sun & Moon", stringCache.get("0056"));
  }

  @Test
  void testGetNonExistentKeyReturnsNull() {
    Cache<Integer> numberCache = new Cache<>();
    // Verify looking up a key that doesn't exist safely returns null
    assertNull(numberCache.get("missingKey"));
  }

  @Test
  void testSizeAndClear() {
    Cache<Double> doubleCache = new Cache<>();
    // Size should be 0 initially
    assertEquals(0, doubleCache.size());
    doubleCache.put("PS1", 1.1);
    doubleCache.put("PS2", 2.2);

    assertEquals(2, doubleCache.size()); // Size should now be 2

    // clean the cache
    doubleCache.clear();

    assertEquals(0, doubleCache.size());// Size should be back to 0
  }

  @Test
  void testRemove() {
    Cache<String> stringCache = new Cache<>();
    stringCache.put("GBA", "Mariokart");

    // Verify that remove() deletes the item & returns its old value
    String removedValue = stringCache.remove("GBA");
    assertEquals("Mariokart", removedValue);

    // Verify the item is truly gone from the cache
    assertNull(stringCache.get("GBA"));
    assertEquals(0, stringCache.size());
  }

}

