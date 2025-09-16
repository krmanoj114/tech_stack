package com.manoj.java8;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class DifferentWayToCreateStream {

    Stream<String> empty = Stream.empty();                   //Empty stream
    Stream<String> stream = Stream.of("a", "b", "c"); //From a list of values

    String[] array = new String[] {"a", "b", "c"};            //From an Array
    Stream<String> stream1 = Stream.of(array);

    // From something that might be null
    /*Map<String, String> address = new HashMap<>();
    address.put("fred", "France");
    address.put("henrita", "England");
    address.put("liz", null);

    address.forEach(key, value) -> {
        Stream.ofNullable(value)
                .map(v -> key + "leaves in " + v)
                .forEach(System.out.println());
    }*/
}
