/**
 * A Min-Heap data structure.
 * Backed by MyArrayList to efficiently perform index-based tree traversals.
 */
public class MyMinHeap<T extends Comparable<T>> {
    private MyArrayList<T> list;

    public MyMinHeap() {
        list = new MyArrayList<>();
    }

    public void insert(T item) {
        list.addLast(item);
        heapifyUp(list.size() - 1);
    }

    public T extractMin() {
        if (list.size() == 0) throw new java.util.NoSuchElementException();
        T min = list.getFirst();
        T last = list.getLast();
        list.removeLast();

        if (list.size() > 0) {
            list.set(0, last);
            heapifyDown(0);
        }
        return min;
    }

    public T peek() {
        return list.getFirst();
    }

    private void heapifyUp(int index) {
        int parentIndex = (index - 1) / 2;
        while (index > 0 && list.get(index).compareTo(list.get(parentIndex)) < 0) {
            swap(index, parentIndex);
            index = parentIndex;
            parentIndex = (index - 1) / 2;
        }
    }

    private void heapifyDown(int index) {
        int smallest = index;
        int leftChild = 2 * index + 1;
        int rightChild = 2 * index + 2;

        if (leftChild < list.size() && list.get(leftChild).compareTo(list.get(smallest)) < 0) {
            smallest = leftChild;
        }
        if (rightChild < list.size() && list.get(rightChild).compareTo(list.get(smallest)) < 0) {
            smallest = rightChild;
        }
        if (smallest != index) {
            swap(index, smallest);
            heapifyDown(smallest);
        }
    }

    private void swap(int i, int j) {
        T temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

    public boolean isEmpty() {
        return list.size() == 0;
    }

    public int size() {
        return list.size();
    }
}