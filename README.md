# Assignment 3: Sorting and Searching Algorithm Analysis

## Project Overview

This project implements and compares fundamental sorting and searching algorithms in Java. The goal is to analyze their performance using execution time and understand how algorithm efficiency changes depending on input size and structure.

---

<img width="701" height="463" alt="image" src="https://github.com/user-attachments/assets/a31a6e7e-197c-4c8b-8a8c-7abab92296e6" />


## Algorithms Used

### 1. Bubble Sort

Bubble Sort repeatedly compares adjacent elements and swaps them if they are in the wrong order.
Time Complexity:

* Worst: O(n²)
* Average: O(n²)
* Best: O(n)

<img width="765" height="648" alt="image" src="https://github.com/user-attachments/assets/0c74ee75-6aeb-4be2-8871-89053ec0b210" />

---

### 2. Quick Sort

Quick Sort uses a divide-and-conquer approach by selecting a pivot and partitioning the array into smaller subarrays.
Time Complexity:

* Worst: O(n²)
* Average: O(n log n)
* Best: O(n log n)

<img width="684" height="520" alt="image" src="https://github.com/user-attachments/assets/b62bbd41-e4bb-4186-87df-34d7ad70dd41" />

---

### 3. Binary Search

Binary Search finds an element by repeatedly dividing the sorted array in half.
Time Complexity:

* O(log n)

<img width="688" height="579" alt="image" src="https://github.com/user-attachments/assets/22bf4d78-e1c1-4d11-9d23-8270bf55ebfb" />

---

## Program Features

* Generates an array of 10 random numbers (1–100)
* Displays the array
* Sorts using:

  * Bubble Sort
  * Quick Sort
* Performs Binary Search on sorted data
* Measures execution time using `System.nanoTime()`
* Interactive menu for user input

---

## Experimental Results

The experiments show that:

* Quick Sort is significantly faster than Bubble Sort
* The performance gap increases as the array size grows
* Bubble Sort becomes inefficient for large datasets
* Binary Search is extremely fast but requires a sorted array

---

## Analysis

* Sorting performance depends heavily on algorithm complexity
* Bubble Sort performs poorly due to nested loops (O(n²))
* Quick Sort performs better due to divide-and-conquer strategy
* Binary Search requires sorted data because it relies on ordered structure to divide the search space efficiently

---

## Reflection

This project helped to understand the difference between theoretical and practical performance of algorithms. While both sorting algorithms work correctly, their efficiency differs greatly in practice. Quick Sort proved to be much more scalable than Bubble Sort. Binary Search demonstrated how powerful logarithmic complexity can be when working with large datasets.

---

## Project Structure

assignment3ADS/
├── src/
│   ├── Sorter.java
│   ├── Searcher.java
│   ├── Experiment.java
│   └── Main.java

---

## Conclusion

Efficient algorithms are essential for handling large data. Choosing the right algorithm significantly improves performance and scalability.
