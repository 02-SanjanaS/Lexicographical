package com.Lexicographically;

import java.util.*;

public class SmallestLexicographicArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();   
        int[] A = new int[N];
        for(int i = 0; i < N; i++){
            A[i] = sc.nextInt();
        }

        int K = sc.nextInt();  

        for(int i = 0; i < N; i++){

            int minIndex = i;

            for(int j = i + 1; j < N && j <= i + K; j++){
                if(A[j] < A[minIndex]){
                    minIndex = j;
                }
            }

            if(minIndex != i){
                int temp = A[i];
                A[i] = A[minIndex];
                A[minIndex] = temp;
                break;
            }
        }
        for(int i = 0; i < N; i++){
            System.out.println(A[i]);
        }

        sc.close();
    }
}