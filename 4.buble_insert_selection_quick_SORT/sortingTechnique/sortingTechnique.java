public class test {
    //Print array
    public static void printArray(int arr[]){
        System.out.print("sorted array is : ");
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");

        }
        System.out.println("");
    }

    //1.Insertion sort
    public static void insertionSort(int arr[]){
        for(int i=1; i<arr.length; i++){
            int key =arr[i];
            int j=i-1;
            while(j>-1 && arr[j]>key){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    }

    //2.Bubble sorting 
    public static void bubbleSort(int arr2[]){
        for(int i=0; i<arr2.length-1; i++){
            for(int j=0; j<arr2.length-i-1;j++){
                if(arr2[j] > arr2[j+1]){
                    int temp = arr2[j];
                    arr2[j] = arr2[j+1];
                    arr2[j+1] = temp;
                }
            }
        }
    }

    //3.selection sort
    public static void selectionSort(int arr3[]){
        
        for(int i=0; i<arr3.length; i++){
            int minIndex = i;
            for(int j=i+1; j<arr3.length; j++){
                if(arr3[minIndex] > arr3[j]){
                    minIndex = j;
                }
            }
            int temp = 0;
            temp = arr3[minIndex];
            arr3[minIndex] = arr3[i];
            arr3[i] = temp;
        }
    }

    //4.merge sort methods colection
    public static void mergesort(int arr[]){
        int size = arr.length;

        if(size<=1) return;

        int mid = size/2;

        int[] left = new int[mid];
        int[] rigth = new int[size-mid];

        int i=0;
        int j=0;

        for(; i<size; i++){
            if(i<mid){
                left[i] = arr[i];
            }else{
                rigth[j] = arr[i];
                j++;
            }
        }
        mergesort(left);
        mergesort(rigth);
        merge(arr,left,rigth);
    }
    public static void merge(int[] arr,int[] left,int[] rigth){
        int lsize = arr.length/2;
        int rsize = arr.length-lsize;

        int i=0,l=0,r=0;

        while(l<lsize && r<rsize){
            if(left[l] < rigth[r]){
                arr[i] = left[l];
                i++;
                l++;
            }else{
                arr[i] = rigth[r];
                i++;
                r++;
            }
        }

        while(l<lsize){
            arr[i] =left[l];
            i++;
            l++;
        }

        while(r<rsize){
            arr[i]=rigth[r];
            i++;
            r++;
        }
    }

    //5.Quick sort
    public static void quicksort(int[] arr){
        if(arr == null || arr.length == 0){
            return;
        }
        quicksort(arr, 0, arr.length-1);
    }

    public static void quicksort(int[] arr, int low, int high){
        if(low < high){
            int pivotIndex = partition(arr,low,high);
            quicksort(arr, low, pivotIndex-1);
            quicksort(arr, pivotIndex+1,high);
        }
    }

    public static int partition(int[] arr, int low, int high){
        int pivot = arr[high];
        int i = low-1;
        for(int j=low; j<high; j++){
            if(arr[j] <= pivot){
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i+1];
        arr[i+1] = arr[high];
        arr[high] = temp;
        return i+1;
    }





    public static void main(String[] args){
        int[] arr = {9,6,4,5,7,2,8,1,3};
        
        insertionSort(arr);
        printArray(arr);

        int[] arr1 = {9,6,4,5,7,2,8,1,3};
        bubbleSort(arr1);
        printArray(arr1);

        int[] arr3 = {9,6,4,5,7,2,8,1,3};
        insertionSort(arr3);
        printArray(arr3);

        int[] arr4 = {9,6,4,5,7,2,8,1,3};
        mergesort(arr4);
        printArray(arr4);

        int[] arr5 = {7,8,1,2,4,5,9,3,6};
        quicksort(arr5);
        printArray(arr5);
        
    }
    
}
