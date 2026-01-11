class StackOP{
	int size;
	int myStack[];
	int top = -1;
	
	StackOP(int size){
		this.size = size;
		this.myStack = new int[size];
	}
	
	public void push(int elt){
		if(isFull()){
			System.out.println("Stack overflow. Element " + elt + " can not be inserted");
			return;
		}
		top++;
		myStack[top] = elt;
		System.out.println(elt + " pushed");
	}
	
	public void pop(){
		if(isEmpty()){
			System.out.println("Stack underflow. Stack is empty");
			return;
		}
		System.out.println(myStack[top] + " poped");
		top--;
	}
	
	public void peek(){
		if(isEmpty()){
			System.out.println("Stack underflow. Stack is empty");
			return;
		}
		
		System.out.println("Top element: " + myStack[top]);
	}
	
	public boolean isEmpty(){
		if(top == -1)
			return true;
		else
			return false;
	}
	
	public boolean isFull(){
		if(top == (size - 1))
			return true;
		else
			return false;
	}
	
	public void print(){
		for(int i = top; i >= 0; i--){
			System.out.print(myStack[i]);
			if(i > 0){
				System.out.print(" -> ");
			}
		}
	}
}

public class Stack1{
	public static void main(String[] args){
		StackOP op = new StackOP(5);
		op.pop();
		op.push(10);
		op.push(20);
		op.pop();
		op.push(30);
		op.push(40);
		op.push(50);
		op.peek();
		op.push(60);
		op.push(70);
		op.print();
	}
}