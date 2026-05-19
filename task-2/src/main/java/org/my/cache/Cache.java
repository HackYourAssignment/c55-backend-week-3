package org.my.cache;

import java.util.HashMap;
import java.util.Map;

class Cache<T> {
  private final Map<String, T> cache = new HashMap<>();

  public void put(String key, T value) {
     cache.put(key, value);
  }

  public T get(String key) {
    return cache.get(key);
  }

  public T remove(String key) {

    return cache.remove(key);
  }

  public int size() {

    return cache.size();
  }

  public void clear() {

    cache.clear();
  }

}
