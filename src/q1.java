import java.util.Arrays;

public class q1 {
    public static void main(String[] args) {
        //swapping array index.
        int arr[] ={1,2,3,4,5,6,9};
        swap(arr , 1,4);
        System.out.println(Arrays.toString(arr));

    }
    static void swap(int []arr, int index1 , int index2){
        int temp = arr[index1];
        arr[index1]=arr[index2];
        arr[index2]=temp;
    }
}
