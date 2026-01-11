import java.util.Scanner;

class SingleLinkedList
{
	Node head;
	Scanner s = new Scanner(System.in);
	
	//insert a element into the linked list
	public void insert(int position){
		System.out.print("Enter element " + position + " : ");
		int data = s.nextInt();
		
		Node newNode = new Node(data);
		if(head == null){
			head = newNode;
		}else{
			Node current = head;
			// Traverse to the end of the list
			while (current.next != null) {
            current = current.next;
			}
			current.next = newNode;
		}
	}
	
	
	//print the list
	public void printList()
	{
		System.out.print("Linked List is : [");
		Node current = head;
		while(current != null)
		{
			System.out.print(current.data + ", ");
			current = current.next;
		}
		System.out.print("\b\b]");
	}
	
	//insert a node in the beginning
	public void insertBegin()
	{
		System.out.print("What element you want to insert at Beginning : ");
		int data = s.nextInt();
		
		Node newNode = new Node(data);
		newNode.next = head;
		head = newNode;
	}
	
	
	//implement the methods for the following operations
	
	//insert a node at the end
	public void insertEnd(){
		System.out.print("What element you want to insert at end : ");
		int data = s.nextInt();
		
		
		Node current = head;
		Node newNode = new Node(data);
		
		while(current.next != null){
			current = current.next.next;
		}
		current.next = newNode;
	}
	
	//insert after a specific node
	public void insertSpecifiNode(){
		System.out.print("\nWhat element you want to insert at Spesific node : ");
		int data = s.nextInt();
		Node newNode = new Node(data);
		
		System.out.print("What is previous element : ");
		int element = s.nextInt();
		
		Node current = head;
		while(current.data != element){
			current = current.next;
		}
		newNode.next = current.next;
		current.next = newNode;
		
	}
	
	//delete the first node
	public void deleteFirst(){
		head = head.next;
	}
	
	//delete the last node
	public void deleteLast(){
		Node current = head;
		
		while(current.next.next != null){
			current = current.next;
		}
		current.next = null;
	}
	
	//delete a specific node
	public void deleteSpesific(){
		System.out.print("\nWhat element you want to delete : ");
		int target = s.nextInt();
		
		Node current = head;
		while(current.next.data != target){
			current = current.next;
		}
		current.next = current.next.next;
	}
}