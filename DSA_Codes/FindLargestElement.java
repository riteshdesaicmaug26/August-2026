// Problem: 
// Given an integer array, find and return the largest element. 

public class FindLargestElement {
    public static void main(String[] args){
        int[] arr = {10, 25, 5, 40, 15};

        int largest = arr[0];

        for(int i=1; i<arr.length; i++){
            if(arr[i] > largest){ //25>10
                largest = arr[i]; //40
            }
        }

        System.out.println("Largest element is: " + largest);   
    }
}
