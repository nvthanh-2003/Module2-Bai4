import java.util.Random;

public class ThoiGian {
    public static void main(String[] args) {
        int n = 100000;
        double[] array = new double[n];
        Random random = new Random();
        for (int i = 0; i < n; i++) {
            array[i] = random.nextDouble() * 100000;
        }

        StopWatch sw = new StopWatch();
        sw.start();

        selectionSort(array);

        sw.stop();
        System.out.println("Thoi gian thuc thi Selection Sort cho 100,000 so: "
                + sw.getElapsedTime() + " milliseconds.");
    }

    public static void selectionSort(double[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }

            double temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }
}
