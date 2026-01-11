class node{
    int data;
    node next;

    node(int data){
        this.data = data;
        this.next = null;
    }
}

class  simpleStack{
    node top;
    int size;

    simpleStack(){
        top = null;
        size = 0;
    }

    //enter data to the stack
    public void push(int data){

        if(isEmpty()){
            top = new node(data);
        }else{
            node newNode = new node(data);
            newNode.next = top;
            top = newNode;
        }
        size++;

        
    }

    //print  stack list
    public void printStack(){
        if(isEmpty()){
            System.out.println("Stack is empty");
        }else{
            node current = top;
            System.out.print("Your stack list is : [");
            while(current != null){
                System.out.print(current.data);
                if(current.next != null){
                    System.out.print(",");
                }
                current = current.next;
            }
            System.out.println("]");
        }
    }
    //check stack is full or not
    public boolean isEmpty(){
            return top == null;
        }
}

public class practice {
    
    public static void main(String[] args) {
        simpleStack stack = new simpleStack();

        stack.push(5);
        stack.push(10);
        stack.push(15);
        stack.push(20);
        stack.push(25);
        stack.printStack();
    }
}
