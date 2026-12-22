package com.collectionDemo;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args) {
        Map<Integer,String> k = new HashMap<>();
        k.put(101,"Suseendar");
        k.put(102,"Jeeva");
        k.put(104,"Kalai");
        k.put(103,"Vishwa");
        k.putIfAbsent(105,"Bala");

        System.out.println("Map : " + k);
        System.out.println("remove using key : " + k.remove(105));
        System.out.println("Remove using key/value : " + k.remove(104,"vishwa"));
        System.out.println("KeySet : " + k.keySet());
        System.out.println("Values : " + k.values());
        System.out.println("EntrySet : " + k.entrySet());
        System.out.println("ContainsValue : " + k.containsValue("Jeeva"));
        System.out.println("ContainsKey : " + k.containsKey(102));
        System.out.println("Get : " + k.get(150));
        System.out.println("GetorDefault : " + k.getOrDefault(102,"Not Found"));
        System.out.println("Replace using key : " + k.replace(104,"Bala"));
        System.out.println("Replace using key/value : " + k.replace(103,"Vishwa","Dhinesh"));
        System.out.println("Map : " + k);
        System.out.println("Size : " + k.size());
    }
}

class MapIteration {
    public static void main(String[] args) {
        Map<Integer,String> k = new HashMap<>();
        k.put(101,"Suseendar");
        k.put(102,"Jeeva");
        k.put(104,"Kalai");
        k.put(103,"Vishwa");
        k.putIfAbsent(105,"Bala");

        for(Map.Entry m : k.entrySet()){ // m -> 102=Jeeva
            System.out.println(m.getKey() + " ->  " + m.getValue());
        }
    }
}