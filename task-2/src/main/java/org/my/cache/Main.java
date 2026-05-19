package org.my.cache;

public class Main {
    public static void main(String[] args) {
        Cache<String> stringCache = new Cache<>();
        stringCache.put("name", "HackYourFuture");
        System.out.println(stringCache.get("name"));
        System.out.println(stringCache.get("city"));

        Cache<Integer> numberCache = new Cache<>();
        numberCache.put("c1", 12345);
        numberCache.put("c2", 54321);
        System.out.println(numberCache.size());
        System.out.println(numberCache.remove("c1"));
        System.out.println(numberCache.get("c1"));

        Cache<Double> doubleCache = new Cache<>();
        doubleCache.put("d1", 123.45);
        doubleCache.put("d2", 543.21);
        doubleCache.put("d3", 123.45);
        System.out.println(doubleCache.size());
        doubleCache.clear();
        System.out.println(doubleCache.size());

    }
}