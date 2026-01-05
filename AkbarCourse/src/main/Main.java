package main;

import bean.Student;
import config.Base;
import java.util.Scanner;
import util.InputUtil;
import util.StudentUtil;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {

            int menu = InputUtil.ededAl("Menyudan secin:"
                    + "\n1.Qeydiyyat"
                    + "\n2.Telebeleri goster"
                    + "\n3.Axtaris"
                    + "\n4.Duzelis"
                    + "\n5.Silmek"
                    + "\n6.Cixis");

            if (menu == 1) {
                StudentUtil.register();
            } else if (menu == 2) {
                StudentUtil.showStudents();
            } else if (menu == 3) {
                StudentUtil.searchAndPrint();
            } else if (menu == 4) {
                StudentUtil.editStudent();
            } else if (menu == 5) {
                StudentUtil.deleteStudent();
            } else if (menu == 6) {
                System.exit(0);
            }
        }
    }
}
