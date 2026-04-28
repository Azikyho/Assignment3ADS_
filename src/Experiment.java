import java.util.Arrays;

public class Experiment {

    private Sorter sorter = new Sorter();
    private Searcher searcher = new Searcher();

    public long measureSortTime(int[] arr, String type) {
        int[] copy = Arrays.copyOf(arr, arr.length);

        long start = System.nanoTime();

        if (type.equals("basic")) {
            sorter.basicSort(copy);
        } else {
            sorter.advancedSort(copy);
        }

        long end = System.nanoTime();

        return end - start;
    }

    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();

        searcher.search(arr, target);

        long end = System.nanoTime();

        return end - start;
    }

    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000};

        for (int size : sizes) {
            System.out.println("\nArray size: " + size);

            int[] randomArray = sorter.generateRandomArray(size);
            int[] sortedArray = Arrays.copyOf(randomArray, size);
            Arrays.sort(sortedArray);

            long bubbleTime = measureSortTime(randomArray, "basic");
            long quickTime = measureSortTime(randomArray, "advanced");

            long searchTime = measureSearchTime(sortedArray, sortedArray[size / 2]);

            System.out.println("Bubble Sort: " + bubbleTime + " ns");
            System.out.println("Quick Sort: " + quickTime + " ns");
            System.out.println("Binary Search: " + searchTime + " ns");
        }
    }
}