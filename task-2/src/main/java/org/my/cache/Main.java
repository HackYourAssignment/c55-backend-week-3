package org.my.cache;

public class Main {
    public static void main(String[] args) {


        System.out.println("  Hello Cache!");

        Cache<String> stringCache = new Cache<String>();

        stringCache.put("name", "Daniel");
        System.out.println(stringCache.get("name"));
        System.out.println(stringCache.get("city"));

        System.out.println();


        Cache<Integer> numberCache = new Cache<Integer>();
        numberCache.put("Tata", 6757575);
        numberCache.put("Paul", 7878787);

        System.out.println(numberCache.size());
        numberCache.remove("Tata");
        System.out.println(numberCache.get("Tata"));



    }
}