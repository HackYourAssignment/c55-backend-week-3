package org.my.cache;

import java.util.HashMap;
import java.util.Map;

public class Cache<T> {
  private final Map<String, T> store = new HashMap<>();

  public void put(String key, T value) {
    store.put(key, value);
  }

  public T get(String key) {
    return store.get(key);
  }

  public T remove(String key) {
    return store.remove(key);
  }

  public int size() {
    return store.size();
  }

  public void clear() {
    store.clear();
  }

}
