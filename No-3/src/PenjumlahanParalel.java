import java.util.Scanner;

class ParallelSumWorker extends Thread {
    private int startNum;
    private int endNum;
    private long partialSum; // Menyimpan hasil parsial masing-masing thread

    public ParallelSumWorker(int startNum, int endNum, String name) {
        super(name);
        this.startNum = startNum;
        this.endNum = endNum;
        this.partialSum = 0;
    }

    @Override
    public void run() {
        for (int i = startNum; i <= endNum; i++) {
            partialSum += i;
        }
        System.out.println(Thread.currentThread().getName() + ": Menjumlahkan " + startNum + " - " + endNum);
    }

    public long getPartialSum() {
        return partialSum;
    }
}

public class PenjumlahanParalel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Menerima Input
        System.out.print("Masukkan Jumlah Thread: ");
        int numThreads = scanner.nextInt();

        System.out.print("Masukkan Angka Akhir: ");
        int maxNum = scanner.nextInt();
        scanner.close();

        // Array untuk menyimpan thread
        ParallelSumWorker[] workers = new ParallelSumWorker[numThreads];

        // Pembagian Tugas (Divide and Conquer)
        int range = maxNum / numThreads;
        int remainder = maxNum % numThreads;
        int currentStart = 1;

        for (int i = 0; i < numThreads; i++) {
            int currentEnd = currentStart + range - 1;

            // Tambahkan sisa bagi (remainder) ke thread terakhir agar presisi
            if (i == numThreads - 1) {
                currentEnd += remainder;
            }

            workers[i] = new ParallelSumWorker(currentStart, currentEnd, "Thread " + (i + 1));
            workers[i].start();
            currentStart = currentEnd + 1;
        }

        long totalSum = 0;

        try {
            // Synchronization untuk menunggu semua thread selesai dan mengumpulkan hasil
            for (int i = 0; i < numThreads; i++) {
                workers[i].join();
                long pSum = workers[i].getPartialSum();
                System.out.println("Hasil parsial dari " + workers[i].getName() + ": " + pSum);
                totalSum += pSum;
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Output akhir
        System.out.println("=========================================");
        System.out.println("Hasil akhir dari semua penjumlahan: " + totalSum);
    }
}