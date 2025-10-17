package com.codurance.training.tasks;

import java.io.IOException;
import java.io.Writer;
import java.util.List;
import java.util.Map;

public class Tasks {
    static void format(Writer writer, List<Task> tasks) throws IOException {
        for (Task task : tasks) {
            writer.write(String.format("[%c] %d: %s%n", (task.isDone() ? 'x' : ' '), task.getId(), task.getDescription()));
        }
    }

    //TODO
    static void formatProject(Writer writer) throws IOException {
        for (Map.Entry<String, List<Task>> project : TaskList.tasks.entrySet()) {
            writer.write(project.getKey());
            writer.write("\n");
            format(writer, project.getValue());
        }
    }
}
