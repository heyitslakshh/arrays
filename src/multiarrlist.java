import java.util.ArrayList;
import java.util.Scanner;

public class multiarrlist {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        ArrayList<ArrayList<Integer>> List = new ArrayList<>();
        //INITILIZATION
        for (int i = 0; i < 3; i++) {
            List.add(new ArrayList<>());

        }
        //ADDING ELEMENT
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                List.get(i).add(sc.nextInt());

            }

        }
        System.out.println(List);
    }
}
