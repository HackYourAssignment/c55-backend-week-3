package org.my.cache;

public class Main {
    public static void main(String[] args) {
        Cache<String> cache = new Cache<>();
        cache.put("name", "HackYourFuture");
        System.out.println(cache.get("name"));
        System.out.println(cache.get("city"));

        Cache<Double> numberCache = new Cache<>();
        numberCache.put("c1", 12345.0);
        numberCache.put("c2", 54321.0);
        System.out.println(numberCache.size());
        numberCache.remove("c1");
        System.out.println(numberCache.get("c1"));
    }
}