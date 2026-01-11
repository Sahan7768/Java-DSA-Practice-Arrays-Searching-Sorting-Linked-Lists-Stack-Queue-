class Node{
    int data;
    Node next;
    
    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class Stack{
    Node top;
    int size;

    public Stack(){
        top = null;
        size = 0;
    }

    public void push(int data){
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        size++;
    }

    public int pop(){
        if(isEmpty()){
            System.out.println("Stack underflow");
            return -1;
        }
        int popped = top.data;
        top = top.next;
        size--;
        return popped;
    }

    public int peek(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }else{
            return top.data;
        }
    }

    public boolean isEmpty(){
        return top == null;
    }

    public void display(){
        if(top == null){
            System.out.println("Stack is empty");
        }else{
            Node current = top;
            System.out.print("[");
            while(current != null){
                System.out.print(current.data);
                if(current.next != null){
                    System.out.print(", ");
                }
                current = current.next;
            }
            System.out.println("]");
        }
    }

    public int size(){
        return size;
    }
}

public class Main{
    public static void main(String[] args){
        Stack st = new Stack();

        st.push(10);
        st.push(20);
        st.push(30);
        
        System.out.println("Top element: " + st.peek());
        st.push(40);
        st.push(50);
        System.out.println("Popped: " + st.pop());
        st.display();
        System.out.println("Size of the stack: " + st.size());
    }
}