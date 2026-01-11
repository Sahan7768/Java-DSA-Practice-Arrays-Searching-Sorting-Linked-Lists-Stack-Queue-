import java.util.Scanner;

class node{
    int data;
    int top;

    node(int data){
        this.data = data;
        this.top = -1;
    }
}
class stackList{
    Scanner s = new Scanner(System.in);
    int top;
    int size;

    stackList(int size){
        this.size = size;
    }

    //Print the stack
    public void printStack(){
        System.out.println("Stack is : [");
        for(int i=0; i<size; i++){
            System.out.println();
        }
    }

    //Enter the Eleemnt in the stack
    public void enterElement(int i){

        System.out.println("Enter element " + i + " ");
        int data = s.nextInt();

        if(top == -1){
            node newNode = new node(data);
            top++;
        }else if(top < size){
            node newNode = new node(data);
            top++;
        }else{
            System.out.println("Stack is Full");
        }
    }

    //Check the stack is full or note
    Boolean isEmpty(){
        return top == -1;
    }

    //Check the stack ia Empty or not
    Boolean isFull(){
        return top + 1 == size;
    }

}


public class stack {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        System.out.println("How many element you want to add the Stack : ");
        int size = s.nextInt();
        stackList stack = new stackList(size);

        for(int i=0; i<size; i++){
            stack.enterElement(i);
        }
    }
}
