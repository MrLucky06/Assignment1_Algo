# Divide-and-Conquer Algorithms: Experimental Report

## Description
This project implements and analyzes classic divide-and-conquer algorithms:
- **MergeSort** (Master Theorem Case 2)
- **QuickSort** (robust version with randomized pivot)
- **Deterministic Select** (Median-of-Medians)
- **Closest Pair of Points** (2D)

Metrics collected: execution time, number of comparisons, memory allocations, and recursion depth.

## Table of Results

| Algorithm   | n     | Time (ns) | Comparisons | Allocations | Max Depth |
|------------|-------|-----------|------------|------------|-----------|
| mergesort  | 1000  | 10,385,600 | 10,279     | 1          | 6         |
| select     | 1000  | 2,651,900  | 3,577      | 19         | 5         |
| closest    | 1000  | 10,429,000 | 19,332     | 2,437      | 10        |
| mergesort  | 5000  | 2,431,300  | 58,568     | 1          | 9         |
| mergesort  | 10000 | 2,993,100  | 127,041    | 1          | 10        |
| quicksort  | 5000  | 2,997,800  | 75,954     | 0          | 6         |
| quicksort  | 10000 | 3,324,300  | 163,541    | 0          | 6         |
| select     | 5000  | 3,366,100  | 15,838     | 31         | 6         |
| select     | 10000 | 3,433,000  | 29,250     | 33         | 6         |
| closest    | 5000  | 24,761,700 | 117,680    | 10,237     | 12        |
| closest    | 10000 | 38,989,800 | 255,793    | 20,477     | 13        |

## Experimental Results

### Time vs n
![Time vs n](plots/time_vs_n.png)  
**Observation:** Select is fastest, MergeSort and QuickSort scale roughly as O(n log n), Closest Pair is slowest due to complex 2D computations.

### Recursion Depth vs n
![Recursion depth vs n](plots/depth_vs_n.png)  
**Observation:** QuickSort and Select maintain small recursion depth. MergeSort depth grows slowly with n. Closest Pair has the highest depth due to divide-and-conquer splits.

### Comparisons vs n
![Comparisons vs n](plots/comparisons_vs_n.png)  
**Observation:** Closest Pair performs the most comparisons. Select has fewer comparisons than full sorting algorithms. MergeSort and QuickSort have comparable counts for large n.

## Analysis

- **MergeSort:** Behavior aligns with O(n log n) prediction. Cutoff for small arrays reduces recursion depth.
- **QuickSort:** Randomized pivot avoids worst-case; depth remains bounded.
- **Deterministic Select:** O(n) behavior confirmed; very low recursion depth and comparisons.
- **Closest Pair:** O(n log n) confirmed; high allocations and recursion depth due to strip processing.

## Summary
Measured performance closely matches theoretical expectations. Constant factors (cache, memory management) explain minor differences. MergeSort and QuickSort scale similarly, Select is very fast, and Closest Pair is most resource-intensive but asymptotically optimal.

