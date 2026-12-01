package software.ulpgc.kata1;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Santiago", 5.0, 5.0);
        System.out.println("Soy " + student.name() + " tengo " + student.average() + " de nota");
    }
}
