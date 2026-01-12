package com.java.demo.twentyfive.service;

import com.java.demo.twentyfive.model.FeatureResponse;
import com.java.demo.twentyfive.model.Features;
import com.java.demo.twentyfive.model.StreamGatherers;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Gatherers;
import java.util.stream.IntStream;

@Service
public class StreamGathererService {

    public FeatureResponse generateDemoResponse() {
        return new FeatureResponse(
                "25",
                new Features(
                        demonstrateStreamGatherers()
                )
        );
    }

    private StreamGatherers demonstrateStreamGatherers() {
        // 1. Sliding Window Example (moving pairs)
        List<List<Integer>> slidingWindow = IntStream.rangeClosed(1, 5)
                .boxed()
                .gather(Gatherers.windowSliding(2))
                .toList();

        // 2. Cumulative Sum (running total)
        List<Integer> cumulativeSum = IntStream.rangeClosed(1, 5)
                .boxed()
                .gather(Gatherers.scan(() -> 0, Integer::sum))
                .skip(1)
                .toList();

        // 3. Fixed Window (batches of 3)
        List<List<Integer>> fixedWindow = IntStream.rangeClosed(1, 9)
                .boxed()
                .gather(Gatherers.windowFixed(3))
                .toList();

        String comparison = """
            Java 21 required custom Collectors or third-party libraries
            for sliding windows and stateful operations.
            Java 25's Stream Gatherers provide built-in, efficient solutions.
            """;

        return new StreamGatherers(slidingWindow, cumulativeSum, fixedWindow, comparison);
    }


// TODO it looks like java 25 do not support StringTemplate anymore

//    private StringTemplates demonstrateStringTemplates() {
//        String userName = "Alice";
//        double price = 19.99;
//        int quantity = 3;
//
//        // 1. Simple variable interpolation
//        String simpleExample = STR."Welcome, \{userName}!";
//
//        // 2. Expression with method call
//        String expressionExample = STR."Total: $\{price * quantity}";
//
//        // 3. Multi-line with formatting
//        String multiLine = STR."""
//            Invoice Summary:
//            =================
//            Item: Java 25 Book
//            Price: $\{price}
//            Quantity: \{quantity}
//            Total: $\{String.format("%.2f", price * quantity)}
//            =================
//            """;
//
//        return new StringTemplates(simpleExample, expressionExample, multiLine);
//    }
}
