package org.example;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class App {
    public static void main(String[] args) throws IOException {
        if (args.length < 3) {
            System.out.println("Usage: java -cp <classes> org.example.App <algo> <n> <csvfile>");
            return;
        }

        String algo = args[0];
        int n = Integer.parseInt(args[1]);
        String csv = args[2];

        Metrics.reset();
        Metrics.start();

        if (algo.equals("mergesort")) {
            int[] arr = generateArray(n);
            MergeSort.sort(arr);
        } else if (algo.equals("quicksort")) {
            int[] arr = generateArray(n);
            QuickSort.sort(arr);
        } else if (algo.equals("select")) {
            int[] arr = generateArray(n);
            int k = n / 2;
            DeterministicSelect.select(arr.clone(), k);
        } else if (algo.equals("closest")) {
            ClosestPair.Point[] pts = generatePoints(n);
            ClosestPair.findClosest(pts);
        } else {
            System.out.println("Unknown algo: " + algo);
            return;
        }

        Metrics.stop();
        writeCSV(csv, Metrics.toCSV(algo, n));
    }

    private static int[] generateArray(int n) {
        Random rand = new Random();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = rand.nextInt();
        return arr;
    }

    private static ClosestPair.Point[] generatePoints(int n) {
        Random rand = new Random();
        ClosestPair.Point[] pts = new ClosestPair.Point[n];
        for (int i = 0; i < n; i++) pts[i] = new ClosestPair.Point(rand.nextDouble(), rand.nextDouble());
        return pts;
    }

    private static void writeCSV(String file, String line) throws IOException {
        File f = new File(file);
        boolean headerNeeded = !f.exists();
        try (FileWriter fw = new FileWriter(f, true)) {
            if (headerNeeded) fw.write("algo,n,timeNanos,comparisons,allocations,maxDepth\n");
            fw.write(line + "\n");
        }
    }
}



