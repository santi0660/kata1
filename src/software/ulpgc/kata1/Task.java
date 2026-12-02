package software.ulpgc.kata1;

import java.time.LocalDate;

public record Task(String task, LocalDate dueDate) {
    public boolean isOverdue() {
        return LocalDate.now().isAfter(dueDate);
    }
}
