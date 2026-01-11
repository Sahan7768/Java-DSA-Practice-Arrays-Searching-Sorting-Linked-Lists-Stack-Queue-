public class queue_new{
    int front;
    int rear;
    int capacity;
    int noItem;

    int queueArr[];

    queue_new(int size){
        capacity = size;
        front = 0;
        rear =-1;

        queueArr = new int[size];

    }

    Boolean isFull(){   //Check the Queue is full or no
        return  rear + 1 == capacity;
    }

    void enQueue(int x){   //Insert data for the queue
        if(isFull()){
            System.out.println("The Queue is Full");
        }else{
            rear++;
            queueArr[rear] = x;
            System.out.println("Inserting : " + x);
            
        }
    }

    public static void main(String[] args) {
        
        queue_new myQueue = new queue_new(5);
        
        myQueue.enQueue(20);
        myQueue.enQueue(30);
        myQueue.enQueue(40);
        myQueue.enQueue(50);
        myQueue.enQueue(60);
        myQueue.enQueue(70);
    }
}
