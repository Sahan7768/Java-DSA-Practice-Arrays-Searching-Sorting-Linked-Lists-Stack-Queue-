
public class circular_Queue {
    int front;
    int rear;
    int capacity;

    int CQarr[];

    circular_Queue(int size){
        front = -1;
        rear = -1;
        capacity = size;

        CQarr = new int[size];
    }

    Boolean isEmpty(){
        if(front = -1){
            return true;
        }else{
            return false;
        }
    }

    Boolean isFull(){
        if(front == 0 && rear = capacity-1 || front == rear+1){
            return true;
        }else{
            return false;
        }
    }

    void enQueue(int element){
        if(isFull()){
            System.out.println("Circular Queue is Full");
        }else if(){

        }
    }

}
