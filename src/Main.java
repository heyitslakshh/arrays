//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //syntax
        // datatype [] variable_name = new datatype [size]
        // array or any other object created are stored in heap .
        //heap objects are non continuous.
//        int [] arr= new int[]{8, 5, 4, 6, 6};
//        System.out.println(arr[3]);
        //input of array
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array");
        int i = sc.nextInt();
        int arr [] = new int[i];
        for ( i=0 ; i< arr.length; i++){
            arr[i]= sc.nextInt();
        }

//        System.out.println("the inputed array is");
        for ( i=0; i< arr.length; i++){
            System.out.print(arr[i] + " ");

            }
        }



    }
