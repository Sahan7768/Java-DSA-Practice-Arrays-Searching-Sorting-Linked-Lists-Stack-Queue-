class stack{
	int arr[];
	int top;
	int capacity;
	
	stack(int size){
		arr = new int[size];
		capacity = size;
		top =-1;
	}
	
	//check whether stack is full or not
	boolean isFull(){
		if(top == capacity-1){
			return true;
		}else{
			return false;
		}
	}
	
	//check whether stack is empty or not
	boolean isEmpty(){
		if(top == -1){
			return true;
		}else{
			return false;
		}
	}
	
	//retur peak value 
	int peak(){
		if(isEmpty()){
			System.out.println("Stack is underflow(empty)");
			return -1;
		}else{
			System.out.println("Top value is : " + arr[top]);
			return arr[top];
		}
	}
	
	//INsert the element in the stack
	void push(int data){
		if(isFull()){
			System.out.println("Stack is overflow");
			return;
		}else{
			top++;
			arr[top] = data;
			System.out.println("Inserting : " + data);
		}
	}
	
	//remove the data from the stack
	void pop(){
		if(isEmpty()){
			System.out.println("Stack is underflow(empty)");
		}else{
			System.out.println("Removing : " + arr[top]);
			top--;
			
			
		}
	}
	
	//print the stack 
	void printStack(){
		if(isEmpty()){
			System.out.println("Stack is underflow(empty)");
		}else{
			for(int i=0; i<top+1; i++){
				System.out.print(arr[i] + " ");
			}

		}
	}
	
	
}

public class stackUsingarray{
	public static void main(String[] args){
		stack myStack = new stack(5);
		
		myStack.push(10);
        myStack.push(20);
        myStack.push(30);
        myStack.push(40);
        // myStack.push(50);
        // myStack.push(60);  //stack size is 5,then 6th elemant don't add satck
        // myStack.pop();
        // myStack.pop();
        // myStack.pop();
        // myStack.pop();
        myStack.pop();
        myStack.pop();    //stack is empty

        System.out.print("My stack : " );
        myStack.printStack(); 

        System.out.println("\n----------------------------------------------");
        
        stack myStack1 = new stack(2);
        myStack1.push(10);
        myStack1.push(20);
        myStack1.push(30);
        
        myStack1.push(40);
        myStack1.printStack();
	}
}