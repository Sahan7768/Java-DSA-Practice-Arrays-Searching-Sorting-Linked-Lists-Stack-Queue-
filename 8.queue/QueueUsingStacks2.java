import java.util.Stack;

public class QueueUsingStacks2 {
    private Stack<Integer> stack1;
    private Stack<Integer> stack2;

    public QueueUsingStacks2() {
        stack1 = new Stack<>();
        stack2 = new Stack<>();
    }

    // Enqueue operation - O(1) time complexity
    public void enqueue(int x) {
        stack1.push(x);
        System.out.println("Enqueued: " + x);
    }

    // Dequeue operation - O(n) time complexity (amortized O(1))
    public int dequeue() {
        if (stack1.isEmpty() && stack2.isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        // If stack2 is empty, move all elements from stack1 to stack2
        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }

        int item = stack2.pop();
        System.out.println("Dequeued: " + item);
        return item;
    }

    // Peek operation - O(n) time complexity (amortized O(1))
    public int peek() {
        if (stack1.isEmpty() && stack2.isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }
        return stack2.peek();

    }

    // Check if queue is empty
    public boolean isEmpty() {
        return stack1.isEmpty() && stack2.isEmpty();
    }

    // Print queue contents
    public void printQueue() {
        if (stack1.isEmpty() && stack2.isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue: ");
        
        // First print stack2 (front elements)
        Stack<Integer> temp = new Stack<>();
        while (!stack2.isEmpty()) {
            int value = stack2.pop();
            System.out.print(value + " ");
            temp.push(value);
        }
        // Restore stack2
        while (!temp.isEmpty()) {
            stack2.push(temp.pop());
        }

        // Then print stack1 (rear elements) in order
        while (!stack1.isEmpty()) {
            temp.push(stack1.pop());
        }
        while (!temp.isEmpty()) {
            int value = temp.pop();
            System.out.print(value + " ");
            stack1.push(value);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        QueueUsingStacks2 queue = new QueueUsingStacks2();
        
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.printQueue();
        
        queue.dequeue();
        queue.printQueue();
        
        queue.enqueue(40);
        queue.dequeue();
        queue.printQueue();
        queue.printQueue();
        
        System.out.println("Front element: " + queue.peek());
    }
}