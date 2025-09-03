import java.util.Random;

class MaxFinderThread extends Thread {
    private int[][] matrix;
    private int startRow, endRow;
    private int max;

    public MaxFinderThread(int[][] matrix, int startRow, int endRow) {
        this.matrix = matrix;
        this.startRow = startRow;
        this.endRow = endRow;
        this.max = Integer.MIN_VALUE;
    }

    public void run() {
        for (int i = startRow; i < endRow; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }
        }
    }

    public int getMax() {
        return max;
    }
}

public class MatrixMaxThreads {
    public static void main(String[] args) {
        int rows = 1000;
        int cols = 1000;
        int[][] matrix = new int[rows][cols];
        Random rand = new Random();

        // Fill matrix with random values
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                matrix[i][j] = rand.nextInt(100000);

        int numThreads = 10;
        MaxFinderThread[] threads = new MaxFinderThread[numThreads];
        int rowsPerThread = rows / numThreads;

        // Create and start threads
        for (int i = 0; i < numThreads; i++) {
            int startRow = i * rowsPerThread;
            int endRow = (i == numThreads - 1) ? rows : startRow + rowsPerThread;
            threads[i] = new MaxFinderThread(matrix, startRow, endRow);
            threads[i].start();
        }

        // Wait for all threads to finish
        int globalMax = Integer.MIN_VALUE;
        try {
            for (int i = 0; i < numThreads; i++) {
                threads[i].join();
                if (threads[i].getMax() > globalMax) {
                    globalMax = threads[i].getMax();
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e.getMessage());
        }

        System.out.println("Maximum value in the matrix: " + globalMax);
    }
}
