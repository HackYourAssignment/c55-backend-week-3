package org.my.cache;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CacheTests {


  @Test
  void givenKeyAndValue_returnsStoredValue() {
    //Arrange
    Cache<String> stringCache = new Cache<>();
    Cache<Integer> integerCache = new Cache<>();
    //  Act
    stringCache.put("name", "Bob");
    String result = stringCache.get("name");
    integerCache.put("age", 25);
    int age = integerCache.get("age");

    //Assert
    assertEquals("Bob", result,"name should be Bob");
    assertEquals(25, age, "age should be 25");

  }

  @Test
  void givenExistingKey_returnsStoredValue() {
  //Arrange
    Cache<String> stringCache = new Cache<>();
    stringCache.put("name", "Alice");
    //  Act
    String result = stringCache.get("name");
    //Assert
    assertEquals("Alice", result,"name should be Alice");
  }

  @Test
  void givenMissingKey_returnsNull() {
  //Arrange
    Cache<String> stringCache = new Cache<>();
    //  Act
    String result = stringCache.get("name");
    //Assert
    assertNull(result,"name should be null");
  }

  @Test
  void givenExistingKey_returnsRemovedValue() {
    //Arrange
    Cache<Double> dobleCache = new Cache<>();
    dobleCache.put("amount", 123.45);
    //  Act
    Double result = dobleCache.remove("amount");
    //Assert
    assertEquals(123.45, result,"amount should be 123.45");
    assertNull(dobleCache.get("amount"),"amount should be null");
  }

  @Test
  void givenTwoItems_returnsTwo() {
    //Arrange
    Cache<String> stringCache = new Cache<>();
    stringCache.put("name", "Alice");
    stringCache.put("city", "Amsterdam");
    //  Act
    int result = stringCache.size();
    //Assert
    assertEquals(2, result,"size should be 2");

  }

  @Test
  void givenItems_returnsSizeZero(){
    //Arrange
    Cache<String> stringCache = new Cache<>();
    //  Act
    stringCache.put("name", "HackYourFuture");
    stringCache.put("city", "Amsterdam");

    stringCache.clear();
    //Assert
    assertEquals(0, stringCache.size(),"size should be 0");

  }
}
