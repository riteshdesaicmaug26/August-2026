public class TwoSumProblem {
    public static void main (String[] args){

        int[] arr = {2, 7, 5, 11, 15, 20};

        int target = 13;

        System.out.println("Target: 13");
        

        for(int i = 0; i < arr.length; i++){               
            for(int j = i + 1; j < arr.length; j++){       

                if(arr[i] + arr[j] == target){           
                    System.out.println("Pair found: " + arr[i] + ", " + arr[j] );
                    System.out.println(arr[i] + "(at index "+ i + ") , " + arr[j] + "(at index " + j + ")");
                }
            }
        }
    }
}
