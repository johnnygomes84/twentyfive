# Java 25 Feature Investigation - Stream Gatherers

## Overview
Java 25 finalizes Stream Gatherers (JEP 473), a powerful new API for transforming streams with stateful, windowing, and complex operations that were previously difficult or impossible with standard stream operations.

## Stream Gatherers (JEP 473)

### What Are Stream Gatherers?
Stream Gatherers are a new kind of intermediate operation that can transform stream elements as they flow through the pipeline. They fill the gap between simple map/filter operations and terminal collectors.

### Why Were They Introduced?
1. **Missing Operations**: Common patterns like sliding windows, running totals, and batching weren't natively supported
2. **Performance**: Custom Collectors for these operations were often inefficient
3. **Complexity**: Workarounds using `collect()` with custom collectors were hard to read and maintain

### Key Differences vs Existing Collectors

| Aspect | Stream Collectors | Stream Gatherers |
|--------|------------------|------------------|
| **Purpose** | Terminal reduction to single result | Intermediate transformation of stream |
| **State** | Mutable container | Can be stateful or stateless |
| **Output** | Single value (List, Map, etc.) | Transformed stream of elements |
| **Usage** | `.collect(Collectors.toList())` | `.gather(Gatherers.windowSliding(2))` |

### Built-in Gatherers in Java 25
1. **`windowSliding(size)`** - Overlapping windows (sliding window)
2. **`windowFixed(size)`** - Non-overlapping batches (tumbling window)
3. **`scan(initial, combiner)`** - Running reductions (cumulative operations)
4. **`fold()`** - Stateful transformations with custom logic

### Practical Examples

#### 1. Sliding Window (Moving Analysis)
```java
// Moving pairs for analysis
List<List<Integer>> movingPairs = stream.gather(Gatherers.windowSliding(2));
// Input: [1,2,3,4,5] → Output: [[1,2], [2,3], [3,4], [4,5]]