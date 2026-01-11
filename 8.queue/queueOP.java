import java.util.Scanner;

class queueOP{
	
	Scanner s = new Scanner(System.in);
	
	int size =5;
	int front= -1;
	int rear= -1;
	int myQueue[] = new int[size];
	
	//insert the element into the queue
	public void enQueue(int i){
		if(!isFull()){
			System.out.print("Enter " + i + " Element : ");
			int data = s.nextInt();
			rear++;
			if(front == -1){
				front = rear;
			}
			myQueue[rear] = data;
		}else{
			System.out.println("Queue is full");
		}
	}
	
	//remove the element from te Queue
	public void deQueue(){
		if(!isEmpty()){
			System.out.println(myQueue[front++] + " Is removed");
			if(front>=rear){
				
				rear = 0;
				System.out.println("front : " + front + "\nRear : " + rear);
			}
		}else{
			System.out.println("Queue is empty");
		}
	}
	
	
	//print the Queue
	public void printQueue(){
		System.out.print("\nYour Queue is : ");
		for(int i=front; i<=rear; i++){
			System.out.print(myQueue[i] + " ");
		}
		System.out.print(" \n");
	}
	
	//check the Queueis empty or not
	public boolean isEmpty(){
		return (front == -1 && rear == -1)  || (front > rear) ;
	}
	
	//check te Queue is full or not
	public boolean isFull(){
		if(rear == (size-1)){
			return true;
		}else{
			return false;
		}
	}
}