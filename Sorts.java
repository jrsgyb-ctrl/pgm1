import java.util.ArrayList;

public class Sorts {

    public static void InsertionSort(ArrayList<Integer> inputList, String fileName) {

        SortStats ss = new SortStats("Insertion", fileName);
        long start = System.nanoTime();
        ArrayList<Integer> numbers = new ArrayList<>(inputList);

        for (int i = 1; i < numbers.size(); i++) {
            int j = i;
            ss.loops++;

            while (j > 0 && numbers.get(j) < numbers.get(j - 1)) {
                ss.comparisons++;
                ss.swaps++;
                ss.loops++;

                int temp = numbers.get(j);
                numbers.set(j, numbers.get(j - 1));
                numbers.set(j - 1, temp);
                j--;
            }
        }

        ss.timeNano = System.nanoTime() - start;
        Main.sortData.add(ss);
    }

    public static void MergeSortWrapper(ArrayList<Integer> inputList, String fileName) {

        SortStats ss = new SortStats("MergeSort", fileName);
        long start = System.nanoTime();
        ArrayList<Integer> numbers = new ArrayList<>(inputList);

        MergeSort(numbers, ss);

        ss.timeNano = System.nanoTime() - start;
        Main.sortData.add(ss);
    }

    private static ArrayList<Integer> MergeSort(ArrayList<Integer> numbers, SortStats ss) {

        ss.comparisons++;
        if (numbers.size() <= 1)
            return numbers;

        int mid = numbers.size() / 2;
        ArrayList<Integer> left = new ArrayList<>(numbers.subList(0, mid));
        ArrayList<Integer> right = new ArrayList<>(numbers.subList(mid, numbers.size()));

        left = MergeSort(left, ss);
        right = MergeSort(right, ss);

        return merge(left, right, ss);
    }

    private static ArrayList<Integer> merge(
            ArrayList<Integer> left,
            ArrayList<Integer> right,
            SortStats ss) {

        ArrayList<Integer> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            ss.loops++;
            ss.comparisons++;

            if (left.get(i) <= right.get(j)) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }

        while (i < left.size()) {
            ss.loops++;
            result.add(left.get(i++));
        }

        while (j < right.size()) {
            ss.loops++;
            result.add(right.get(j++));
        }

        return result;
    }

    public static void RadixSort(ArrayList<Integer> inputList, String fileName, int maxValue) {
        SortStats ss = new SortStats("RadixSort", fileName);
        long start = System.nanoTime();

        ArrayList<Integer> numbers = new ArrayList<>(inputList);

        // Loop through each digit place
        for (int exp = 1; maxValue / exp > 0; exp *= 10) {

            int n = numbers.size();
            int[] count = new int[10];
            int[] output = new int[n];

            // Count digit occurrences
            for (int i = 0; i < n; i++) {
                ss.loops++;
                int digit = (numbers.get(i) / exp) % 10;
                count[digit]++;
            }

            // Accumulate counts
            for (int i = 1; i < 10; i++) {
                ss.loops++;
                count[i] += count[i - 1];
            }

            // Build output array (stable)
            for (int i = n - 1; i >= 0; i--) {
                ss.loops++;
                int digit = (numbers.get(i) / exp) % 10;
                output[count[digit] - 1] = numbers.get(i);
                count[digit]--;
                ss.swaps++;
            }

            // Copy output back into numbers
            for (int i = 0; i < n; i++) {
                ss.loops++;
                numbers.set(i, output[i]);
            }
        }

        ss.timeNano = System.nanoTime() - start;
        Main.sortData.add(ss);
    }

}
