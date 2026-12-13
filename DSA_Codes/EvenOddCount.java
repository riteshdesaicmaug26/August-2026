// . Count Even and Odd Numbers
// Given an integer array, count how many numbers are even and how many are odd. 

public class EvenOddCount {
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5, 6};

        int evenCount = 0;
        int oddCount = 0;

        for(int i=0; i<arr.length; i++){
            
            if(arr[i] %2 == 0){
                evenCount++;
            }
            else {
                oddCount++;
            }
        }

        System.out.println("Even Numbers: " + evenCount);
        System.out.println("Odd Numbers: " + oddCount);
    }
}
