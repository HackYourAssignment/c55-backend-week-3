package org.my.cache;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CacheTests {

  @Test
  void putAndGetRetunsValue(){
    Cache<String> cache = new Cache<>();
    cache.put("name", "HackYourFuture");
    assertEquals("HackYourFuture", cache.get("name"));
  }

  @Test
  void getMIssingReturnsNull(){
    Cache<String> cache = new Cache<>();
    assertNull(cache.get("missing"));
  }

  @Test
  void removeReturnValueAndRemoves(){
    Cache<String> cache = new Cache<>();
    cache.put("name", "HackYourFuture");
    assertEquals("HackYourFuture", cache.remove("name"));
    assertNull(cache.get("name"));
  }

  @Test
  void sizeCountsEntries(){
    Cache<String> cache = new Cache<>();
    cache.put("c1", "1");
    cache.put("c2", "2");
    assertEquals(2, cache.size());

  }

  @Test
  void clearEmptiesCache(){
    Cache<String> cache = new Cache<>();
    cache.put("c1", "1.0");
    cache.put("c2", "2.0");
    cache.clear();
    assertEquals(0, cache.size());
  }
}
