import java.util.Arrays;
import java.util.Scanner;

public class arri {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array");
        int i = sc.nextInt();
        int arr[] = new int[i];
        for (i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();

        }

        change(arr);
        System.out.println(Arrays.toString(arr));


        }
    static void change(int arr[]) {
        arr[2] = 23;
    }
    }

