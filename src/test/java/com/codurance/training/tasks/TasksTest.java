package com.codurance.training.tasks;

import junit.framework.TestCase;
import org.junit.Test;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class TasksTest {

    @Test
    public void test_format_should_output_done_and_not_done_tasks_correctly() throws Exception {
        List<Task> taskList = new ArrayList<>();
        taskList.add(new Task(1, "First task", false));
        taskList.add(new Task(2, "Second task", true));

        StringWriter writer = new StringWriter();
        Tasks.format(writer, taskList);

        String expected =
                "[ ] 1: First task\n" +
                        "[x] 2: Second task\n";

        assertEquals(expected, writer.toString());
    }

    @Test
    public void testFormatShouldOutputNothingForEmptyTaskList() throws Exception {
        List<Task> emptyTasks = new ArrayList<>();
        StringWriter writer = new StringWriter();

        Tasks.format(writer, emptyTasks);

        assertEquals("", writer.toString());
    }
}
