/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.util.Scanner;

/**
 *
 * @author Perfect
 */
public class InputUtil {

    public static String textAl(String basliq) {
        Scanner sc = new Scanner(System.in);
        System.out.println(basliq + ":");
        String cavab = sc.next();
        return cavab;
    }

    public static int ededAl(String basliq) {
        Scanner sc = new Scanner(System.in);
        System.out.println(basliq + ":");
        int cavab = sc.nextInt();
        return cavab;
    }
}
