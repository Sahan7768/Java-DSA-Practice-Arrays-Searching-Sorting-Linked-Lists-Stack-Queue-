import java.util.Scanner;

class DoubleLinkedList{
    Scanner s = new Scanner(System.in);

	Node1 head;

	public void enterData(int i)
	{
		System.out.print("Enter the element " + i + " : ");
        int data = s.nextInt();
		
		Node1 newNode = new Node1(data);
		if (head == null)
		{
			head = newNode;
		}
		else
		{
			Node1 current = head;
			while(current.next != null)
			{
				current = current.next;
			}
			current.next = newNode;
			newNode.prev = current;
		}
	}
	
	//1.insert a node in the beginning
	public void insertBegin()
	{
        System.out.print("Enter the what Element insert at beginning : ");
        int data = s.nextInt();

		Node1 newNode = new Node1(data);
		if (head == null)
		{
			head = newNode;
		}
		else
		{
			newNode.next = head;
			head.prev = newNode;
			head = newNode;
		}
	}

	//2.insert after a specific node
	public void insertAtSpesificIndex(){
        Node1 current = head;
        System.out.print("Where you want to add the New element(What element in befor you want to add new element) : ");
        int beforeData = s.nextInt();
        System.out.print("what data you want to add this place : ");
        int data = s.nextInt();
        Node1 newNode = new Node1(data);
        while(current.data != beforeData){
            current = current.next;
        }
        newNode.next = current.next;
        current.next.prev = newNode;
        newNode.prev = current;
        current.next = newNode;
    }

	//3.insert at the end
	public void insertAtLast()
	{
		System.out.print("Enter the what enter the  last : ");
        int data = s.nextInt();
		
		Node1 newNode = new Node1(data);
		if (head == null)
		{
			head = newNode;
		}
		else
		{
			Node1 current = head;
			while(current.next != null)
			{
				current = current.next;
			}
			current.next = newNode;
			newNode.prev = current;
		}
	}
	
	//print the list
	public void printLinkedList(){
        System.out.print("\nYour DLL is : [");

		Node1 current = head;
		while(current != null)
		{
			System.out.print(current.data + ", ");
			current = current.next;
		}
        System.out.print("\b\b]\n\n");
	}
	
	//4.delete the first node
	public void deleteBiginning(){
		head = head.next;
		head.prev = null;
	}
	
	//5.delete a specific node
	public void deleteElement(){
		Node1 current = head;
		System.out.print("What element you want to delete : ");
		int target = s.nextInt();

		while(current.next.data != target){
			current = current.next;
		}
		current.next = current.next.next;
		current.next.next.prev = current;
	}

	//6.delete the last node
	public void deleteEndElement(){
		Node1 current = head;

		while(current.next != null){
			current = current.next;
		}
		current.prev.next = null;
	}
	
	
	
	//7.search a given element
	public void search(){
		System.out.print("What elment you want to search : ");
		int target = s.nextInt();

		Node1 current = head;
		while(current != null){
            if(current.data == target){
                System.out.println("Target is in the linked List ");
                return;
            }
            current = current.next;
		}
        System.out.println("Target is not ini the  linked list");
        
        
	}
}
