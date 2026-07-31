public class maxval {
    public static void main(String[] args) {
        int []arr={2,3,4,2,3,4,93,4};

        System.out.println(max(arr));
    }
    static int max(int arr[] ){
        int maxval=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (maxval<arr[i]){
                maxval=arr[i];
            }

        }
        return maxval;

    }
}
