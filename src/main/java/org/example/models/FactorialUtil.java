package org.example.models;

public class FactorialUtil {
    public static long evenFactorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i += 2) {
            result *= i;
        }
        return result;
    }

    public static long oddFactorial(int n) {
        long result = 1;
        for (int i = 1; i <= n; i += 2) {
            result *= i;
        }
        return result;
    }
}