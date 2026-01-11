public class stack_push_pop_Elemenn {
    int arr[];
    int top;
    int capacity ;

    stack_push_pop_Elemenn(int size){
        System.out.println("Calling the constructor 2");
        arr = new int[size];
        capacity = size;
        top = -1;
    }

    Boolean isFull(){
        return top + 1 == capacity;  //is stack full
    }

    Boolean isEmpty(){
        return top == -1;    //is stack emplty
    }

    void push(int x){     //insert data in to stack method
        if(isFull()){
            System.out.println("Stack is full");
        }else{
            top++;
            arr[top] = x;
            System.out.println("Inserting : " + x);  //insert the data for the stack
        }
    }

    void size(){        //get stack size
        System.out.println(top+1);
    }

    void pop(){        //remove data in stack method
        if(isEmpty()){
            System.out.println("Stak is Empty");
        }else{
            System.out.println("Removing : " + arr[top] );  //removing the data in stack
            top--;
        }
    }

    void printStack(){      //print satack
        for (int i = 0; i <= top; i++) {
            System.out.print(arr[i] + " ");
        }
    }


    public static void main(String[] args) {            //main method
        stack_push_pop_Elemenn myStack = new stack_push_pop_Elemenn(5);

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
        myStack.printStack();  //call the printStack method
        myStack.size();  //call the size method

        System.out.println("----------------------------------------------");
        
        stack_push_pop_Elemenn myStack1 = new stack_push_pop_Elemenn(2);
        myStack1.push(10);
        myStack1.push(20);
        myStack1.push(30);
        
        myStack1.push(40);
        myStack1.printStack();

    }
    
}
