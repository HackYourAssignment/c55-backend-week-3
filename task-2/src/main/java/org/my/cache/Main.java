package org.my.cache;

public class Main {
    public static void main(String[] args) {
        System.out.println("✦✦ Hello Cache ✦✦");
        System.out.println("this is a generic cache\n");

        // String Cache
        Cache<String> stringCache = new Cache<>();
        System.out.println("-✦- String Cache -✦-");
        stringCache.put("name", "HackYourFuture");
        stringCache.put("city", "Amsterdam");

        System.out.println("◈ "+"Cache size: " + stringCache.size()); // Should print --> 2
        System.out.println("◈ "+"Get 'name': " + stringCache.get("name")); // Should print --> HackYourFuture

        stringCache.remove("city");
        System.out.println("◈ "+"Get 'city' after removal: " + stringCache.get("city")); // Should print --> null

        // Double numbers (decemal) Cache
        Cache<Double> doubleCache = new Cache<>();

        System.out.println("\n-✦- Double Cache -✦-");
        doubleCache.put("pi", 3.14159);
        doubleCache.put("version", 1.0);

        System.out.println("◈ "+"Cache size: " + doubleCache.size()); // Should print --> 2
        System.out.println("◈ "+"Get 'pi': " + doubleCache.get("pi")); // Should print --> 3.14159

        doubleCache.clear();
        System.out.println("◈ "+"Size after clear: " + doubleCache.size());
    }

}