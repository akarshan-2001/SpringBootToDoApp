package com.example.demo.SpringRest.JavaStreams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TerminalOperationsStreams {
    public static void main(String[] args) {

        // forEach() => Iterates and performs needed action
        List<Integer> num = Arrays.asList(1, 2, 1, 4, 5, 6, 1);
        num.stream().forEach(System.out::println);

        // collect() => collects the stream output in needed list or set like that
        List<Integer> num1List = Arrays.asList(1, 2, 1, 4, 5, 6, 1);
        List<Integer> numListLessThan2 = num1List.stream().filter(n -> n<=2).collect(Collectors.toList());
        System.out.println(numListLessThan2);

        // count() => to count the stream output
        List<Integer> num1Listt = Arrays.asList(1, 2, 1, 4, 5, 6, 1);
        long countOfItemsLessThan2 = num1Listt.stream().filter(n -> n<=2).count();
        System.out.println(countOfItemsLessThan2);

        // reduce() => Combines values to a single value
        List<Integer> ListToBeAdded = Arrays.asList(1, 2, 1, 4, 5, 6, 1);
        int sumOfNumbers = ListToBeAdded.stream().reduce(0, Integer::sum);
        System.out.println(sumOfNumbers);
    }
}
