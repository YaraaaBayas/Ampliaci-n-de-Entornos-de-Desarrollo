package com.codurance.training.tasks;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.io.PrintWriter;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static java.lang.System.lineSeparator;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class ApplicationTest {

    @Test
    public void gestionarDatos() {
        TaskList taskList = new TaskList();
        Task task = new Task(1d, "Realizar el proyecto de Ampliación", false);
        assertEquals(1d, task.getId());
        assertEquals("Realizar el proyecto de Ampliación", task.getDescription());
        assertFalse(task.isDone());
    }



}
