import java.util.Arrays;
import java.util.Scanner;

public class multidimensionalarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[][] = new int[3][3];
        //enhance for loop syntax note one thing enhanced for lop is only used to read the input it doesnt used to get input for getting input use simple for lopp.
        //for(datatype variable:collection name )
//        System.out.println(variable);
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                arr[row][col] = sc.nextInt();


            }
        }
//       1st method to print array

//       for(int row =0; row<arr.length; row++){
//           System.out.println(Arrays.toString(arr[row]));
//       }
        // 2nd method to print 2darray.enhance forloop

        for (int []num: arr){
            System.out.println(Arrays.toString(num));
        }
        //3rd method to simple method


//        for (int row =0; row<arr.length; row++){
//            for (int col=0; col<arr[row].length; col++){
//                System.out.print(arr[row][col]+" ");
//
//
//            }
//            System.out.println();
//        }
//        
    }
}

