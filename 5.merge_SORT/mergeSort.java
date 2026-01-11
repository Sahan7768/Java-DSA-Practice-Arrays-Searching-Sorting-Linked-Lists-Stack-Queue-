public class mergeSort{
	
	//Merge sort method dividing Method
	public static void mergeArray(int[] arr){
		
		int size = arr.length;
		
		if(size<=1) return;  //base case
		
		int mid = size/2;
		
		int[] left = new int[mid];
		int[] right = new int[size - mid];
		
		int i=0 , j=0;
		
		for(; i<size; i++){
			if(i < mid){
				left[i] = arr[i];
			}else{
				right[j] = arr[i];
				j++;
			}
		}
		
		mergeArray(left);
		mergeArray(right);
		merge(left, right, arr);
	}
	
	//conqure the tow dividing Array with sorting method
	public static void merge(int[] left, int[] right, int[] arr){
		
		int lsize = arr.length/2;
		int rsize = arr.length - lsize;
		
		int i=0, l=0, r=0;
		
		//Check the condition fors for merging
		while(l<lsize && r<rsize){
			if(left[l]  < right[r]){
				arr[i++] = left[l++];
			}else{
				arr[i++] = right[r++];
			}
		}
		
		while(l < lsize){
			arr[i++] = left[l++];
		}
		
		while(r < rsize){
			arr[i++] = right[r++];
		}
	}
	
	//print the array method
	public static void printArray(int[] arr, int size){
		for(int i=0; i<size; i++){
			System.out.print(arr[i] + " ");
		}
		System.out.println("");
	}
	
	//Main method
	public static void main(String[] args){
		
		int[] arr = {25,36,12,9,48,2,59,15,1};
		int size  = arr.length;
		
		//Unsorted Array
		System.out.print("\nUnsorted Array is : ");
		printArray(arr, size);
		
		mergeArray(arr);
		
		//sorted Array
		System.out.print("\nSorted Array is : ");
		printArray(arr, size);
	}
}