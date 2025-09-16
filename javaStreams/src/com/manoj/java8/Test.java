package com.manoj.java8;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {
    public static void main(String[] args) {
        List<Employee> allEmployees = EmployeeDataBase.getAllEmployees();

        //Capture how many employee working project wise
        Map<String, List<Project>> empMap = allEmployees.stream()
                .collect(Collectors.toMap(Employee::getName, Employee::getProjects));

        empMap.forEach((emp, projects) -> System.out.println("EmpName = " + emp+ " :: Projects ="+projects.stream().map(p ->p.getName()).collect(Collectors.joining(","))));


        allEmployees.forEach(emp -> {
            String projectNames = emp.getProjects().stream()
                    .map(p ->p.getName())
                    .collect(Collectors.joining(", "));
            System.out.println(emp.getName() + " -> " + projectNames);
        });

        //Get max salary
        Optional<Employee> max = allEmployees.stream().max(Comparator.comparing(e -> e.getSalary()));
        System.out.println("max.get().getName() = " + max.get().getSalary());

        //Arrange the employee name in assending order
        List<Employee> orderedEmp = allEmployees.stream()
                .sorted(Collections.reverseOrder(Comparator.comparing(e -> e.getName())))
                .collect(Collectors.toList());
        System.out.println("orderedEmp = " + orderedEmp.stream().map(e ->e.getName()).collect(Collectors.joining(",")));
        
        //Gender count
        Map<String, Long> genders = allEmployees.stream().collect(Collectors.groupingBy(e -> e.getGender(), Collectors.counting()));

        System.out.println("genders = " + genders);
        genders.forEach((gender,count) -> System.out.println("Gender:"+gender+", count :"+count));
        genders.entrySet().stream()
                .forEach(entry -> System.out.println("Gender::"+entry.getKey()+"::Count::"+entry.getValue()));

        genders.keySet().stream()
                .forEach(key -> System.out.println("Gender:::"+key+ ":::count:::"+genders.get(key)));

        
        
        //Get highest , second highest and third highest salary
        //highest
        Optional<Employee> highest = allEmployees.stream().max(Comparator.comparing(e -> e.getSalary()));
        System.out.println("highest salary = " + highest.get().getSalary());

        //Second highest
        Optional<Employee> second = allEmployees.stream()
                .distinct()
                .sorted(Collections.reverseOrder(Comparator.comparing(e -> e.getSalary())))
                .skip(1)
                .findFirst();
        System.out.println("second = " + second.get().getSalary());



        //third highest
        Optional<Employee> third = allEmployees.stream()
                .distinct()
                .sorted(Collections.reverseOrder(Comparator.comparing(e -> e.getSalary())))
                .skip(3)
                .findFirst();
        System.out.println("third = " + third.get().getSalary());

        Map<String, List<String>> employeeGroupNames = allEmployees.stream()
                .collect(Collectors.groupingBy(Employee::getGender,
                        Collectors.mapping(Employee::getName, Collectors.toList())
                ));

        System.out.println("employeeGroupNames ::"+employeeGroupNames);



    }
}
