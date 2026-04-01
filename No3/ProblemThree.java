package No3;

import java.util.Arrays;

public class ProblemThree {
    public static void main(String[] args) {
        int arr[] = { 12, 4, 3, 1, 9, 657 };
        int n = 3; // Mencari elemen terbesar ke-3

        int ans = Arrays.stream(arr) // [1] Arrays.stream() → IntStream
                .boxed() // [2] boxed() → Stream<Integer>
                .sorted((a, b) -> Integer.compare(b, a)) // Urutkan descending
                .skip(n - 1) // [3] skip() lewati 2 elemen pertama
                .findFirst() // [4] findFirst() → Optional<Integer>
                .orElse(0); // [5] orElse() nilai default jika kosong

        System.out.println("The 3rd largest element is: " + ans);
    }
}
