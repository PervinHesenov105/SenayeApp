/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import bean.Student;
import config.Base;

/**
 *
 * @author Perfect
 */
public class StudentUtil {

    public static void register() {
        int say = InputUtil.ededAl("Nece telebe qeydiyyat etmek isteyirsiniz?");
        Base.arr = new Student[say];
        for (int i = 0; i < say; i++) {
            System.out.println((i + 1) + ".Qeydiyyat");
            String name = InputUtil.textAl("Adi daxil edin");
            String surname = InputUtil.textAl("Soyadi daxil edin");
            String course = InputUtil.textAl("Kursu daxil edin");
            int age = InputUtil.ededAl("Yasi daxil edin");
            Student s = new Student(name, surname, age, course);
            Base.arr[i] = s;
        }
    }

    public static void showStudents() {
        if (Base.arr == null) {
            return;
        }

        for (int i = 0; i < Base.arr.length; i++) {
            if (Base.arr[i] != null) {
                System.out.println((i + 1) + "." + Base.arr[i]);
            }
        }
    }

    public static void searchAndPrint() {
        String text = InputUtil.textAl("Sozu daxil edin");
        for (int i = 0; i < Base.arr.length; i++) {
            if (Base.arr[i].getName().contains(text) || Base.arr[i].getSurname().contains(text)
                    || Base.arr[i].getCourse().contains(text)) {
                System.out.println(Base.arr[i]);
            }
        }
    }

    public static void editStudent() {
        StudentUtil.showStudents();
        int nomre = InputUtil.ededAl("Necenci telebede redakte etmek isteyirsiniz?") - 1;
        Student s = Base.arr[nomre];
        String param = InputUtil.textAl("Hansi parametri deyismek isteyirsiniz?"
                + "\n Ad | Soyad | Yas | Kurs");

        if (param.equalsIgnoreCase("ad")) {
            s.setName(InputUtil.textAl("Yeni adi daxil edin"));
        } else if (param.equalsIgnoreCase("soyad")) {
            s.setSurname(InputUtil.textAl("Yeni soyadi daxil edin"));
        } else if (param.equalsIgnoreCase("yas")) {
            s.setAge(InputUtil.ededAl("Yeni yasi daxil edin"));
        } else if (param.equalsIgnoreCase("kurs")) {
            s.setCourse(InputUtil.textAl("Yeni kursu daxil edin"));
        } else {
            System.err.println("duzgun secim etmediniz!");
        }

    }

    public static void deleteStudent() {
        StudentUtil.showStudents();
        int nomre = InputUtil.ededAl("Necenci telebeni silmek isteyirsiniz?") - 1;
        Base.arr[nomre] = null;

    }
}
