public class RealTimeSimulation {

    static class Task {
        String name;
        int deadline; // ms

        Task(String name, int deadline) {
            this.name = name;
            this.deadline = deadline;
        }
    }

    static void heapify(Task[] a, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && a[left].deadline > a[largest].deadline) largest = left;
        if (right < n && a[right].deadline > a[largest].deadline) largest = right;

        if (largest != i) {
            Task temp = a[i];
            a[i] = a[largest];
            a[largest] = temp;
            heapify(a, n, largest);
        }
    }

    static void heapSort(Task[] a) {
        int n = a.length;
        for (int i = n / 2 - 1; i >= 0; i--) heapify(a, n, i);
        for (int end = n - 1; end > 0; end--) {
            Task temp = a[0];
            a[0] = a[end];
            a[end] = temp;
            heapify(a, end, 0);
        }
    }

    public static void main(String[] args) {
        Task[] tasks = {
            new Task("brake_check", 5),
            new Task("log_data", 50),
            new Task("sensor_read", 10),
            new Task("send_alert", 8)
        };
        heapSort(tasks);
        for (Task t : tasks) {
            System.out.println("Run " + t.name + " (deadline: " + t.deadline + " ms)");
        }
    }
}
