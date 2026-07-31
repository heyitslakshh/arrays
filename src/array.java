import java.util.Arrays;
import java.util.Scanner;

public class array {
    public static void main(String[] args) {


        Scanner in = new Scanner(System.in);
        System.out.println("enter the size of array");
        int i = in.nextInt();
        int arr[] = new int[i];
        for (i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();


        }
        arr[1]=3; //modify
        System.out.println(Arrays.toString(arr));

    }

}
