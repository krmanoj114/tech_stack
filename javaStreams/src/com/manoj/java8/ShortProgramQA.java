package com.manoj.java8;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ShortProgramQA {
    public static void main(String[] args) {
        String input = "ilovejavatechie";

        //Java program to count of occurrence of each character
        Map<String, Long> map = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(),  Collectors.counting()));
        System.out.println("map = " + map);

        //Java program to find all duplicate element from a given string
        List<String> duplicates = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .filter(x -> x.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        System.out.println("duplicates = " + duplicates);

        //find first non-repreat element
        String firstNonRepeatElement = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(x -> x.getValue() == 1)
                .findFirst().get().getKey();
        System.out.println("firstNonRepeatElement = " + firstNonRepeatElement);
        
        
        // find the second highest number from array
        int[] numbers = {5, 9, 11, 2, 8, 21, 1};
        Integer secondHeighest = Arrays.stream(numbers).boxed()
                .sorted(Collections.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        System.out.println("secondHeighest = " + secondHeighest);

        //Find the longest word from given array
        String[] strArray = {"java", "techie", "springBoot", "microservices", "ksjdbjsbdbsajdassdjbasdjbjsak"};
        String longestString = Arrays.stream(strArray)
                .reduce((word1, word2) -> word1.length() > word2.length() ? word1 : word2)
                .get();
        System.out.println("longestString = " + longestString);

        //Find element from Array which start from 2
        int[] numbers1 = {5, 9, 11, 2, 8, 21, 1};
        List<String> startWithTwo = Arrays.stream(numbers1).boxed()
                .map(s -> s + "")
                .filter(s -> s.startsWith("2"))
                .collect(Collectors.toList());
        System.out.println("startWithTwo = " + startWithTwo);

    
    }
}
