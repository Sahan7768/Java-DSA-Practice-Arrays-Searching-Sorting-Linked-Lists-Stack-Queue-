import java.util.Scanner;

class stackOperation{
	
	Scanner sc = new Scanner(System.in);
	
	int size = 3;
	int myStack[] = new int[size];
	int top = -1;
	
	//push the element in the stack
	public void push(int i){
		if(!isFull()){
			System.out.print("Enter " + i + " Element : ");
			int data = sc.nextInt();

			top++;
			myStack[top] = data;
			//System.out.println(data + " will be inserted ");
		}else{
			System.out.print("\nYour stack full,then didn't insert the more element");
		}
	}
	
	//pop the element from the stack
	public void pop(){
		if(!isEmpty()){
			int popped_element = myStack[top];
			System.out.println("\n" + popped_element + " will be removed");

			top--;
			printStack();
		}else{
			System.out.println("Empty,Then no more element for remove");
		}
	}
	
	//print the stack
	public void printStack(){
		System.out.print("\nYour stack is : ");
		for(int i=0; i<=top; i++){
			System.out.print(myStack[i] + " ");
		}
		System.out.print(" \n");
	}
	
	//check the stack is empty or not
	public boolean isEmpty(){
		return top == -1;
	}
	
	//check te stack is full or not
	public boolean isFull(){
		if(top == (size-1)){
			return true;
		}else{
			return false;
		}
	}
}