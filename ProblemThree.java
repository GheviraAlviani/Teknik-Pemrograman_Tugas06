/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaproblems;

import java.util.Arrays;

public class ProblemThree {
    public static void main(String[] args) {
        int arr[] = {12, 4, 3, 1, 9, 657};
        int n = 3;

        int ans = Arrays.stream(arr)
                .boxed()
                .sorted((a, b) -> Integer.compare(b, a))
                .skip(n - 1)
                .findFirst()
                .orElse(0);

        System.out.println("Elemen terbesar ke-3 adalah: " + ans);
    }
}
