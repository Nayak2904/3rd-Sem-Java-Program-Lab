//Write a java program to creates ten threads, each of which do some work (search for the maximum value of a large  matrix .Each thread searches one portion of the matrix.) It waits for them all to finish, then gathers the results.

class MaxFinderThread extends Thread {
    private int[][] matrix;
    private int startRow, endRow;
    private int localMax;

    public MaxFinderThread(int[][] matrix, int startRow, int endRow) {
        this.matrix = matrix;
        this.startRow = startRow;
        this.endRow = endRow;
        this.localMax = Integer.MIN_VALUE;
    }

    public void run() {
        for (int i = startRow; i < endRow; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] > localMax) {
                    localMax = matrix[i][j];
                }
            }
        }
        System.out.println("Thread " + this.getName() + " finished. Local Max = " + localMax);
    }

    public int getLocalMax() {
        return localMax;
    }
}

public class MatrixMaxSearch {
    public static void main(String[] args) {
        int rows = 100; // Large matrix rows
        int cols = 100; // Large matrix cols
        int[][] matrix = new int[rows][cols];

        // Fill matrix with random values
        java.util.Random rand = new java.util.Random();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = rand.nextInt(1000); // values between 0-999
            }
        }

        int numThreads = 10;
        MaxFinderThread[] threads = new MaxFinderThread[numThreads];

        // Divide rows among threads
        int rowsPerThread = rows / numThreads;

        for (int i = 0; i < numThreads; i++) {
            int startRow = i * rowsPerThread;
            int endRow = (i == numThreads - 1) ? rows : startRow + rowsPerThread; // last thread takes remaining rows
            threads[i] = new MaxFinderThread(matrix, startRow, endRow);
            threads[i].start();
        }

        // Wait for all threads to finish
        try {
            for (int i = 0; i < numThreads; i++) {
                threads[i].join();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Gather results
        int globalMax = Integer.MIN_VALUE;
        for (int i = 0; i < numThreads; i++) {
            if (threads[i].getLocalMax() > globalMax) {
                globalMax = threads[i].getLocalMax();
            }
        }

        System.out.println("\nGlobal Maximum Value in Matrix = " + globalMax);
    }
}
