package org.my.cache;

import java.util.HashMap;
import java.util.Map;

class Cache<T> {
  private final Map<String, T> storage = new HashMap<>();

  public void put(String key, T value) {
    storage.put(key, value);
  }

  public T get(String key) {
    return storage.get(key);
  }

  public T remove(String key) {
    return storage.remove(key);
  }

  public int size() {
    return storage.size();
  }

  public void clear() {
    storage.clear();
  }
}