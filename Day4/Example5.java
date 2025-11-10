

public class Example5 {
    import java.util.Arrays;


    public static void main(String[] args) {
        int[] arr = {12, 34, 56, 1, 89, 23, 67};

        Arrays.sort(arr);
        System.out.println("Smallest two numbers: " + arr[0] + ", " + arr[1]);
        System.out.println("Largest two numbers: " + arr[arr.length - 2] + ", " + arr[arr.length - 1]);
    }
}

    

