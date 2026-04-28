import java.util.Scanner;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Sorter sorter = new Sorter();
        Searcher searcher = new Searcher();

        int[] array = null;

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Generate array (10 elements 1-100)");
            System.out.println("2. Show array");
            System.out.println("3. Bubble Sort");
            System.out.println("4. Quick Sort");
            System.out.println("5. Binary Search");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    array = generateFixedArray();
                    System.out.println("Array generated:");
                    sorter.printArray(array);
                    break;

                case 2:
                    if (array == null) {
                        System.out.println("Generate array first!");
                    } else {
                        System.out.println("Array:");
                        sorter.printArray(array);
                    }
                    break;

                case 3:
                    if (array == null) {
                        System.out.println("Generate array first!");
                    } else {
                        int[] copy = Arrays.copyOf(array, array.length);

                        long start = System.nanoTime();
                        sorter.basicSort(copy);
                        long end = System.nanoTime();

                        System.out.println("Sorted (Bubble):");
                        sorter.printArray(copy);
                        System.out.println("Time: " + (end - start) + " ns");
                    }
                    break;

                case 4:
                    if (array == null) {
                        System.out.println("Generate array first!");
                    } else {
                        int[] copy = Arrays.copyOf(array, array.length);

                        long start = System.nanoTime();
                        sorter.advancedSort(copy);
                        long end = System.nanoTime();

                        System.out.println("Sorted (Quick):");
                        sorter.printArray(copy);
                        System.out.println("Time: " + (end - start) + " ns");
                    }
                    break;

                case 5:
                    if (array == null) {
                        System.out.println("Generate array first!");
                    } else {
                        int[] sorted = Arrays.copyOf(array, array.length);
                        sorter.advancedSort(sorted);

                        System.out.println("Sorted array for search:");
                        sorter.printArray(sorted);

                        System.out.print("Enter number to search: ");
                        int target = scanner.nextInt();

                        long start = System.nanoTime();
                        int index = searcher.search(sorted, target);
                        long end = System.nanoTime();

                        if (index != -1) {
                            System.out.println("Found at index: " + index);
                        } else {
                            System.out.println("Not found.");
                        }

                        System.out.println("Search time: " + (end - start) + " ns");
                    }
                    break;

                case 6:
                    System.out.println("Exit.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public static int[] generateFixedArray() {
        int[] arr = new int[10];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = (int)(Math.random() * 100) + 1;
        }

        return arr;
    }
}