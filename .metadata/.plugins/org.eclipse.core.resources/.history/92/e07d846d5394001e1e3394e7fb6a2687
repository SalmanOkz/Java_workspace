import java.util.Arrays;
import java.util.Scanner;

public class MyQueue {

    private static int element;
	int[] queue;
    int rare;
    int front;
    int size;

    public MyQueue(int sizeOfArray) {
        queue = new int[sizeOfArray];
        rare = -1;
        front = -1;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean enQueue(int element) {
        boolean response = true;
        if (rare != queue.length - 1) {
            rare++;
            queue[rare] = element;
            size++;
        } else {
            System.out.println("Queue is full. Cannot enqueue.");
            response = false;
        }
        return response;
    }

    public int deQueue() {
        int response = 0;
        if (size != 0) {
            front++;
            response = queue[front];
            size--;
        } else {
            System.out.println("Queue is empty. Cannot dequeue.");
        }
        return response;
    }

    public int peek() {
        int response = 0;
        if (!isEmpty()) {
            response = queue[front + 1];
        } else {
            System.out.println("Queue is empty. Cannot peek.");
        }
        return response;
    }

    public int getSize() {
        return size;
    }

    public static void main(String[] args) {
        MyQueue queue = new MyQueue(20);
        Scanner sc = new Scanner(System.in);
        int n= 20;
        
     for (int i =0; i <=n; i++){
    	 
    	 queue.enQueue(i);
     }
      

        // Print the current state of the queue
        System.out.println("Current state of the queue: " + Arrays.toString(queue.queue));

        // Dequeue values
        int dequeuedValue = queue.deQueue();
        System.out.println("Dequeued value: " + dequeuedValue);

        // Print the current state of the queue after dequeue operation
        System.out.println("Current state of the queue: " + Arrays.toString(queue.queue));
        
        int dequeuedValue1 = queue.deQueue();
        System.out.println("Dequeued value: " + dequeuedValue1);
        System.out.println("Current state of the queue: " + Arrays.toString(queue.queue));
        queue.enQueue(200);
        

        // Peek at the front of the queue
        int frontValue = queue.peek();
        System.out.println("Front value of the queue: " + frontValue);

        // Print the size of the queue
        System.out.println("Size of the queue: " + queue.getSize());
    }
}
