package org.my.cache;
import java.util.HashMap;

class Cache<T> {
  private HashMap<String, T> cashe = new HashMap<>();

  // Methods
  public void put(String key, T value) {cashe.put(key, value);}
  public T get(String key) {return cashe.get(key);}
  public T remove(String key) {return cashe.remove(key);}
  public int size() {return cashe.size();}
  public void clear() {cashe.clear();}
}
