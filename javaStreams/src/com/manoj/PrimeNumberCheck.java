package com.manoj;

import java.util.Arrays;
import java.util.List;

public class PrimeNumberCheck {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 10, 11, 12, 13, 14, 15);
        boolean containsPrime = numbers.stream()
                .anyMatch(PrimeNumberCheck::isPrime);
        System.out.println("List contains a prime number: " + containsPrime);



    }

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }




}
