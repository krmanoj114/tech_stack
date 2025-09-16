package com.manoj;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class CollectionDemo {

        //Hashset
        public static void main(String[] args) {
            HashSet<String> set = new HashSet<>();
            set.add("Banana");
            set.add("Apple");

            set.add(null); // Duplicate, won't be added

            System.out.println(set); // Output: [Apple, Banana]

            //LinkedHashSet

            LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
            linkedHashSet.add(null);
            linkedHashSet.add("Cherry");
            linkedHashSet.add("Banana");
            linkedHashSet.add("Apple");

            System.out.println(linkedHashSet);

            //Tree set
            TreeSet<String> treeSet = new TreeSet<>();
            treeSet.add("Banana");
            treeSet.add("Apple");
            treeSet.add("Cherry");

            System.out.println(treeSet);





        }
    }


