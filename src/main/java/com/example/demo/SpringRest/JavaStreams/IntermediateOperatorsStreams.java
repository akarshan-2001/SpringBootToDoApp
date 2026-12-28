package com.example.demo.SpringRest.JavaStreams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class IntermediateOperatorsStreams {
    public static void main(String[] args) {

        // FILTER => it filters the condition from the stream items
        List<String> NameList = Arrays.asList("Akarshan", "Adityan", "Hariprasath");
        List<String> NamesStratingWithA = NameList.stream().filter(name -> name.startsWith("A")).collect(Collectors.toList());
        System.out.println(NamesStratingWithA);


        // MAP => It transforms the stream items
        List<String> namesList = Arrays.asList("Akarshan", "Adityan", "Hariprasath");
        List<String> capitalNamesList1 = namesList.stream().map(name -> name.toUpperCase()).collect(Collectors.toList());
        List<String> capitalNamesList = namesList.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(capitalNamesList);
        System.out.println(capitalNamesList1);

        // SORTED => Sorts in natural / needed order using Comparator
        List<Integer> unsortedNumber = Arrays.asList(11, 2, 32, 14, 05);
        List<Integer> sortedNumber = unsortedNumber.stream().sorted().collect(Collectors.toList());
        List<Integer> reverseSortedNumber = unsortedNumber.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(sortedNumber);
        System.out.println(reverseSortedNumber);

        // DISTINCT => to get the distinct elements from the stream elements
        List<Integer> num = Arrays.asList(1, 2, 1, 4, 5, 6, 1);
        List<Integer> uniqueNum = num.stream().distinct().collect(Collectors.toList());
        System.out.println(uniqueNum);

    }
}
