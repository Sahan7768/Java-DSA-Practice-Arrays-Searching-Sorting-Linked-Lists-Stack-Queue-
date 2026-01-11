public class Queue_deQueue {
    int front;
    int rear;
    int capacity;
    int noItem;

    int qarr[];

    Queue_deQueue(int size) {
        capacity = size;
        front = 0;
        rear = -1;

        qarr = new int[size];
    }

    Boolean isEmpty(){
        return front > rear;
    }

    Boolean isFull(){
        return rear + 1 == capacity;
    }

    void enQueue(int x){  //Enter data to the Queue
        if(isFull()){
            System.out.println("Queue is full");
        }else{
            rear++;
            qarr[rear] = x;
            System.out.println("Inserting : " + x);
        }
    }

    void deQueue(){  //Removing data
        if(isEmpty()){
            System.out.println("Queue is Empty");
        }else{
            System.out.println("Removing : "  + qarr[front]);
            front++;
            // for(int i=0;i<size;i++){
            //     qarr[i] = qarr[i+1];
            // }
        }
    }

    void printQueue(){
        for(int i=front; i<=rear; i++){
            System.out.print(qarr[i] + " ");
        }
    }

    public static void main(String[] args) {
        
        Queue_deQueue myQueue = new Queue_deQueue(5);

        myQueue.enQueue(20);
        myQueue.enQueue(30);
        myQueue.enQueue(40);
        myQueue.enQueue(50);
        myQueue.enQueue(60);
        myQueue.deQueue();

        System.out.print("Your Queue is : ");
        myQueue.printQueue();
    }
}
