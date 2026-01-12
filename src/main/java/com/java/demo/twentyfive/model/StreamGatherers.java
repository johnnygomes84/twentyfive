package com.java.demo.twentyfive.model;

import java.util.List;

public record StreamGatherers(
        List<List<Integer>> slidingWindowExample,
        List<Integer> cumulativeSumExample,
        List<List<Integer>> fixedWindowExample,
        String comparison
) {}
