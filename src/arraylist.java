import java.util.ArrayList;
import java.util.Scanner;

public class arraylist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //syntax of array list.
        //Arraylist <datatype> variable name = new Arraylist<>(contains qty)
        ArrayList <Integer> list = new ArrayList<>(10);
        list.add(23);
        list.add(34);
        list.add(34);
        list.add(34);
        list.add(34);
        list.add(34);
        list.add(34);
        System.out.println(list.get(3));
        System.out.println(list.contains(34));
        list.set(3,99);
        System.out.println(list);
//        inputusing for loop.
//        for (int i = 0; i < 6; i++) {
//            list.add(sc.nextInt());
//        }
//        System.out.println(list);
    }
}
