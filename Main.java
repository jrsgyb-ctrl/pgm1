import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;

class Main {

    public static ArrayList<SortStats> sortData = new ArrayList<>();

    public static void main(String[] args) {

        String input1 = "data1.txt";
        String input2 = "data2.txt";
        String input3 = "data3.txt";
        String reportFile = "report.txt";

        ArrayList<Integer> list1 = new ArrayList<>();
        int currentFile = 1;
        String fileName = "";

        while (currentFile <= 3) {
            list1.clear();

            String inputFile;
            switch (currentFile) {
                case 1:
                    inputFile = input1;
                    fileName = "1 (random)";
                    break;
                case 2:
                    inputFile = input2;
                    fileName = "2 (ascending)";
                    break;
                default:
                    inputFile = input3;
                    fileName = "3 (descending)";
                    break;
            }

            try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] tokens = line.split(",");
                    loadArrayList(list1, tokens);
                }

                Sorts.InsertionSort(list1, fileName);
                Sorts.MergeSortWrapper(list1, fileName);
                Sorts.RadixSort(list1, fileName, 9999);

                currentFile++;

            } catch (IOException e) {
                System.err.println("File Read Error: " + e.getMessage());
                return;
            }
        }

        try (PrintWriter reportWriter = new PrintWriter(new FileWriter(reportFile))) {

            Collections.sort(sortData);

            reportWriter.printf(
                "%-20s %-15s %20s %20s %20s %20s%n",
                "Sort Name", "File", "Swaps", "Comparisons", "Loops", "NanoSeconds"
            );

            for (SortStats s : sortData) {
                reportWriter.printf(
                    "%-20s %-15s %,20d %,20d %,20d %,20d ns%n",
                    s.sortName, s.fileName,
                    s.swaps, s.comparisons, s.loops, s.timeNano
                );
            }

        } catch (IOException e) {
            System.err.println("File Error: " + e.getMessage());
        }
    }

    public static void loadArrayList(ArrayList<Integer> list, String[] tokens) {
        for (String token : tokens) {
            try {
                list.add(Integer.parseInt(token));
            } catch (Exception e) {
                System.err.println("Parse Error: " + e.getMessage());
            }
        }
    }
}
