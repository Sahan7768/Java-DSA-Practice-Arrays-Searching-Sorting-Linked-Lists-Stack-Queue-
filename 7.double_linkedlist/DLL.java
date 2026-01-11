import java.util.Scanner;

public class DLL {
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);

		DoubleLinkedList DLlist = new DoubleLinkedList();
        System.out.print("How many element you want to add the DLL : ");
		int size = s.nextInt();

        for(int i=0; i<size; i++){
            DLlist.enterData(i+1);
        }
        DLlist.printLinkedList();
        
		System.out.println("------INSERTING------\n1.Insert at beginning.\n2.insert at spesific index\n3.insert at last\n------DELETING------\n4.Delete at biginning element\n5.Delete spesific element\n6.Delete the end Element\n------SEARCHING------\n7.Search the element");
        
        while (true) {
			System.out.print("\nWhat element you want to change,Enter the number of the it : ");
			int position = s.nextInt();

			switch (position){
				case 1:
					DLlist.insertBegin();
					break;
				case 2:
					DLlist.printLinkedList();
					DLlist.insertAtSpesificIndex();
					break;
				case 3: 
					DLlist.insertAtLast();
					break;
				case 4:
					DLlist.deleteBiginning();
					break;
				case 5:
					DLlist.printLinkedList();
					DLlist.deleteElement();
					break;
				case 6:
					DLlist.deleteEndElement();
					break;
				case 7:
					DLlist.printLinkedList();
					DLlist.search();
					break;
				case 8:
					
				default:
					System.out.println("Invalid input");

			}
			System.out.print("----- After Upgrate,new Linked list -----");
			DLlist.printLinkedList();

			System.out.print("You want to continue(Y/N) : ");
			String loop = s.next();

			if("N".equals(loop) || "n".equals(loop)){
				return;
			}
		}
	}
}
