package com.bestsubsequence;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App {

    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la longitud del vector:");
        int n = scanner.nextInt();
        logger.info("Valor de n: {}", n);

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Ingrese el elemento " + (i+1) + ":");
            a[i] = scanner.nextInt();
            logger.info("Valor de a[{}]: {}", i, a[i]);
        }
        System.out.println("Ingrese el valor de k:");
        int k = scanner.nextInt();
        logger.info("Valor de k: {}", k);

        System.out.println("El valor de la mejor subsecuencia es:" + BestSubsequence.solution(n, a, k));

        scanner.close();

    }
}
