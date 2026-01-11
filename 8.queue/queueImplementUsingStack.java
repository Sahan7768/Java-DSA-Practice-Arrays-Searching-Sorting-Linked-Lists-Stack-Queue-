import java.util.Stack;

public class queueImplementUsingStack{
	Stack<Integer> stack1;
	Stack<Integer> stack2;
	
	queueImplementUsingStack(){
		stack1 = new Stack<>();
		stack2 = new Stack<>();
	}
	
	//Enqueue push
	void enqueue(int data){
		stack1.push(data);
		System.out.println("Enqueued : " + data);
	}
	
	//Dequeue pop
	int dequeue(){
		if(stack1.isEmpty() && stack2.isEmpty()){
			System.out.println("Queue is Empty");
			return -1;
		}
		
		if(stack2.isEmpty()){
			while(!stack1.isEmpty()){
				stack2.push(stack1.pop());
			}
		}
		
		int item =stack2.pop();
		System.out.println("\nDequeued : " + item);
		return item;
	}
	
	boolean isEmpty(){
		if(stack1.isEmpty() && stack2.isEmpty()){
			return true;
		}else{
			return false;
		}
	}
	
	void printQueue(){
		if(stack1.isEmpty() && stack2.isEmpty()){
			System.out.println("Queue is Empty");
			return;
		}
		
		System.out.print("Queue is : ");
		
		Stack<Integer> temp = new Stack<>();
		
		while(!stack2.isEmpty()){
			int value = stack2.pop();
			System.out.print(value + " ");
			temp.push(value);
		}
		
		while(!temp.isEmpty()){
			stack2.push(temp.pop());
		}
		
		while(!stack1.isEmpty()){
			temp.push(stack1.pop());
		}
		
		while(!temp.isEmpty()){
			int value = temp.pop();
			System.out.print(value + " ");
			stack1.push(value);
			
		}
		System.out.println();
	}
	
	int peek(){
		int value = 0;
		return value;
	}
	
	public static void main(String[] args){
		queueImplementUsingStack queue = new queueImplementUsingStack();
        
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