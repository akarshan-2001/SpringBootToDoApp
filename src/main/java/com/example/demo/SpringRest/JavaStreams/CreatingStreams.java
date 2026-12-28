package com.example.demo.SpringRest.JavaStreams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class CreatingStreams {
    public static void main(String[] args) {


        /*
            1. Creating Streams from Collections API
                It has streams() method
        */
        List<String> fruits = Arrays.asList("Apple", "Banana", "Orange", "Strawberry");
        fruits.stream().forEach(System.out::println);

        // ================================================================================================================

        /*
            2. Creating streams from Array
                It has Arrays.streams() method
         */
        int [] numbers = {1,2,3,4,5};
        IntStream numberStream = Arrays.stream(numbers);
        numberStream.forEach(System.out::println);

        // ================================================================================================================

        /*
            3. Creating streams from individual elements
                using Stream.of() method
         */
        Stream<String> vegetableStream = Stream.of("tomato", "potato", "carrot");
        vegetableStream.forEach(System.out::println);

        // ================================================================================================================

        /*
            4. Generating streams using Streams.generate() method
         */
        Stream<String> generatedInfinityStream = Stream.generate(() -> "Hello World");                      //generates infinity times
        Stream<String> generatedStream = Stream.generate(() -> "Hello World").limit(5);     //generates upto limit of 5
        generatedStream.forEach(System.out::println);

        // ================================================================================================================

        /*
            5. Creating streams using Stream.iterate() method
                Example : Generate numbers starting from 5
         */
        Stream<Integer> intStream = Stream.iterate(5, n -> n + 1).limit(5);
        intStream.forEach(System.out::println);

    }
}
