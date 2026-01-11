import java.util.Scanner;
class mainSLL
{
	public static void main(String args[])
	{
		Scanner s = new Scanner(System.in);
		
		SingleLinkedList SLL = new SingleLinkedList();
		
		System.out.print("\nHow many element you want to add the linked list : ");
		int size = s.nextInt();
		
		for(int i=0; i<size; i++){
			SLL.insert(i+1);
		}
		SLL.printList();
		
		
		System.out.print("\n\n1.insert a node in the beginning\n2.insert a node at the end\n3.insert after a specific node\n4.delete the first node\n5.delete the last node\n6.delete a specific node\n ");
		
		
			System.out.print("\nWhat you want to do : ");
			int selection = s.nextInt();
			
			switch(selection){
				case 1:
					SLL.insertBegin();
					break;
				case 2:
					SLL.insertEnd();
					break;
				case 3:
					SLL.printList();
					SLL.insertSpecifiNode();
					break;
				case 4:
					SLL.deleteFirst();
					break;
				case 5:
					SLL.deleteLast();
					break;
				case 6:
					SLL.printList();
					SLL.deleteSpesific();
					break;
					
				default:
					System.out.print("Invalid input");
					
			}
			SLL.printList();
			
		
	}
}