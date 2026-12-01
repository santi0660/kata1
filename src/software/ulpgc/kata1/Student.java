package software.ulpgc.kata1;

public record Student(String name, double grade1, double grade2) {
    public double average() {
        return (grade1 + grade2 ) / 2.0;
    }
}
