package software.ulpgc.kata1;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import software.ulpgc.kata1.Person;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Santiago", LocalDate.of(2006, 1, 1));
        System.out.println("Soy " + person.name() + " tengo " + person.age() + " años");
    }
}
