public class Main {
    public static void main(String[] args) {
        testArrayList();
        testLinkedList();
        testLogicalStructures();
    }

    private static void testArrayList() {
        System.out.println("=== Testing MyArrayList ===");
        MyArrayList<Integer> arrList = new MyArrayList<>();

        arrList.add(10);
        arrList.add(30);
        arrList.add(20);
        arrList.addFirst(5);
        arrList.addLast(40);
        arrList.add(2, 15); // Insert 15 at index 2

        System.out.print("Elements before sort: ");
        printList(arrList);

        arrList.sort();
        System.out.print("Elements after sort: ");
        printList(arrList);

        System.out.println("Element at index 3: " + arrList.get(3));
        System.out.println("Index of 20: " + arrList.indexOf(20));

        arrList.remove(2); // removes 15
        arrList.removeFirst(); // removes 5
        arrList.removeLast(); // removes 40

        System.out.print("Elements after removals: ");
        printList(arrList);
        System.out.println();
    }

    private static void testLinkedList() {
        System.out.println("=== Testing MyLinkedList ===");
        MyLinkedList<String> linkedList = new MyLinkedList<>();

        linkedList.add("Banana");
        linkedList.add("Apple");
        linkedList.add("Cherry");
        linkedList.addFirst("Date");

        System.out.print("Elements before sort: ");
        printList(linkedList);

        linkedList.sort();
        System.out.print("Elements after sort: ");
        printList(linkedList);

        linkedList.removeFirst(); // removes Apple
        linkedList.removeLast(); // removes Date

        System.out.print("Elements after removals: ");
        printList(linkedList);
        System.out.println();
    }

    private static void testLogicalStructures() {
        System.out.println("=== Testing MyStack (LIFO) ===");
        MyStack<Integer> stack = new MyStack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Popped from stack: " + stack.pop()); // Should be 3
        System.out.println("Peek stack: " + stack.peek()); // Should be 2
        System.out.println();

        System.out.println("=== Testing MyQueue (FIFO) ===");
        MyQueue<String> queue = new MyQueue<>();
        queue.enqueue("First");
        queue.enqueue("Second");
        queue.enqueue("Third");
        System.out.println("Dequeued from queue: " + queue.dequeue()); // Should be First
        System.out.println("Peek queue: " + queue.peek()); // Should be Second
        System.out.println();

        System.out.println("=== Testing MyMinHeap ===");
        MyMinHeap<Integer> minHeap = new MyMinHeap<>();
        minHeap.insert(50);
        minHeap.insert(20);
        minHeap.insert(80);
        minHeap.insert(10);
        minHeap.insert(30);

        System.out.println("Extracted Min: " + minHeap.extractMin()); // Should be 10
        System.out.println("Extracted Min: " + minHeap.extractMin()); // Should be 20
        System.out.println("New Min peek: " + minHeap.peek()); // Should be 30
    }

    // Helper method to print any MyList using the Iterator we implemented
    private static <T extends Comparable<T>> void printList(MyList<T> list) {
        System.out.print("[ ");
        for (T item : list) {
            System.out.print(item + " ");
        }
        System.out.println("]");
    }
}