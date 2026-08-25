package lk.nibm.idss.ds.heap;

public class MinMaxHeapCore {
    private int[] heap;
    private int size;

    public MinMaxHeapCore(int capacity) {
        this.size = 0;
        this.heap = new int[capacity + 1];
    }

    public void insertMax(int element) {
        heap[++size] = element;
        int current = size;
        while (current > 1 && heap[current] > heap[current / 2]) {
            int temp = heap[current];
            heap[current] = heap[current / 2];
            heap[current / 2] = temp;
            current = current / 2;
        }
    }

    public int extractMax() {
        int max = heap[1];
        heap[1] = heap[size--];
        maxHeapify(1);
        return max;
    }

    private void maxHeapify(int pos) {
        if (pos >= (size / 2) && pos <= size) return;
        int left = 2 * pos;
        int right = (2 * pos) + 1;
        if (pos <= size && (left <= size && heap[pos] < heap[left]) || (right <= size && heap[pos] < heap[right])) {
            if (right > size || heap[left] > heap[right]) {
                int temp = heap[pos];
                heap[pos] = heap[left];
                heap[left] = temp;
                maxHeapify(left);
            } else {
                int temp = heap[pos];
                heap[pos] = heap[right];
                heap[right] = temp;
                maxHeapify(right);
            }
        }
    }
}