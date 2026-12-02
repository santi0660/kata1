package software.ulpgc.kata1;

import java.time.LocalDate;

public class Task {
    private final String task;
    private final LocalDate dueDate;

    public Task(String task, LocalDate dueDate) {
        this.task = task;
        this.dueDate = dueDate;
    }

    public String getTask() {
        return task;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
}
