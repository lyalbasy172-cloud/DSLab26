package Array;

public class Main {

    public static void main(String[] args) {
        Arrays arr = new Arrays();
        int[] numbers = {1, 2, 3, 4, 5, 74, 2, 6, 36};

        // arr.update(numbers, 7, 9);
        // arr.delete(numbers, 3);
        // arr.traverSal(numbers);

        int result = arr.linearSearch(numbers, 33);
        if (result != -1)
            System.out.println("value found at index:" + result);
        else
            System.out.println("value not found");

        // int[] numbers2 = new int[10];
        // arr.input(numbers2);
        // arr.traverSal(numbers2);
        // arr.revers_traverSal(numbers2);

        // System.out.println(java.util.Arrays.toString(numbers));
    }
}
