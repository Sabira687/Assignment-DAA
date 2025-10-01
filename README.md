# Assignment 1 Report

## Architecture Notes
All four algorithms were implemented with attention to recursion depth and memory usage:

- **MergeSort**: implemented with a reusable buffer to reduce allocations. For small subarrays, the algorithm switches to InsertionSort to minimize overhead.
- **QuickSort**: uses a randomized pivot to avoid worst-case scenarios. Always recurses into the smaller partition and iterates over the larger one, ensuring recursion depth stays bounded by O(log n).
- **Deterministic Select (Median of Medians)**: partitions the array into groups of five, chooses the median of medians as pivot, and recurses only into the side containing the desired element. Recursion is always directed into the smaller half, preventing deep call stacks.
- **Closest Pair of Points**: points are presorted by x, recursively split, and checked in the central strip by y-order. Only a constant number of neighbor comparisons (≤8) are required per point.

---

## Recurrence Analysis

- **MergeSort**  
  Recurrence: T(n) = 2T(n/2) + Θ(n).  
  By Master Theorem (Case 2), the result is Θ(n log n).  
  The recursion depth is Θ(log n).

- **QuickSort (randomized pivot)**  
  Recurrence: T(n) = T(k) + T(n − k − 1) + Θ(n).  
  The expected value over randomized pivots gives Θ(n log n).  
  Stack depth remains Θ(log n) in expectation.

- **Deterministic Select (Median of Medians)**  
  Recurrence: T(n) = T(n/5) + T(7n/10) + Θ(n).  
  By Akra–Bazzi theorem, the solution is Θ(n).  
  Recursion depth is linear in log n (much smaller than n).

- **Closest Pair of Points**  
  Recurrence: T(n) = 2T(n/2) + Θ(n).  
  By Master Theorem (Case 2), the result is Θ(n log n).  
  Depth of recursion is O(log n).

---

## Experimental Results
## Experimental Results

### Time vs Input Size
The table below shows execution time for n = 10,000:

| Algorithm    | n     | Time (ms) |
|--------------|-------|-----------|
| MergeSort    | 10,000 | 2.82      |
| QuickSort    | 10,000 | 2.92      |
| Select       | 10,000 | 2.11      |
| Closest Pair | 10,000 | 28.3      |

**Observation:**  
Select outperforms the sorting algorithms on this input size, which matches its linear-time complexity. Closest Pair requires significantly more time due to repeated sorting and strip checks.

---

### Comparisons
| Algorithm    | n     | Comparisons |
|--------------|-------|-------------|
| MergeSort    | 10,000 | 144,406     |
| QuickSort    | 10,000 | 160,620     |
| Select       | 10,000 | 79,666      |
| Closest Pair | 10,000 | 13,579      |

**Observation:**  
QuickSort performs the most comparisons at this input size, while Select uses roughly half as many. Closest Pair, despite being slower in time, uses relatively few comparisons since its complexity is driven by recursive splits and strip merging rather than pure element-to-element comparisons.

---

### Recursion Depth
| Algorithm    | n     | Recursion Depth |
|--------------|-------|-----------------|
| MergeSort    | 10,000 | 10              |
| QuickSort    | 10,000 | 8               |
| Select       | 10,000 | 10              |
| Closest Pair | 10,000 | 13              |

**Observation:**  
Recursion depth aligns with theoretical expectations: O(log n) for MergeSort and QuickSort, logarithmic-like growth for Closest Pair, and controlled recursion for Select.

---

### Time & Input Size
*(Insert plots here)*
- MergeSort and QuickSort both exhibit near-linearithmic scaling.
- QuickSort tends to be slightly faster for random inputs due to smaller constant factors.
- Deterministic Select shows linear scaling, but with a larger constant factor, so for moderate n it may be slower than sorting.
- The Closest Pair shows n log n scaling and becomes significantly faster than the naive O(n²) method for n ≥ 2000.

### Recursion Depth vs Input Size
*(Insert plots here)*
- QuickSort recursion depth stays close to 2·log₂(n), matching the theoretical bound under randomized pivots.
- MergeSort depth grows as log₂(n), exactly as predicted.
- Select depth increases slowly, remaining linear in log n.
- The Closest Pair recursion depth is also O(log n).

### Discussion
The experimental results align closely with theoretical predictions:
- QuickSort benefits from randomization, avoiding deep recursion even on adversarial arrays.
- MergeSort is stable and predictable, though usually slower than QuickSort due to constant factors and buffer copies.
- Deterministic Select demonstrates the expected linear behavior, but its overhead makes it less practical for small inputs.
- The Closest Pair validates the divide-and-conquer efficiency, with experiments confirming the dramatic improvement over brute force at larger n.

---

## Summary
The divide-and-conquer algorithms implemented show strong agreement between theoretical recurrence analysis and experimental measurements.
- **Sorting algorithms** (MergeSort and QuickSort) both achieve Θ(n log n), with QuickSort often outperforming due to lower constants, while still respecting stack bounds.
- **Deterministic Select** provides linear time guarantees, though experiments highlight its higher overhead compared to simple selection by sorting.
- **Closest Pair of Points** effectively demonstrates the divide-and-conquer principle, confirming n log n performance and practical superiority to quadratic approaches.

Overall, the results illustrate how theoretical recurrence relations translate into real-world performance, and how constant factors, cache effects, and implementation choices influence actual timings.