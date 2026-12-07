package com.codurance.training.tasks;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public final class ApplicationTest {

    @Test
    public void gestionarDatos() {
        Id id = new Id("1");
        Task task = new Task(id, "Realizar el proyecto de Ampliación", false);
        assertEquals(id, task.getId());
        assertEquals("Realizar el proyecto de Ampliación", task.getDescription());
        assertFalse(task.isDone());
    }

    @Test
    public void validarIdAlfanumerico() {
        Id id = new Id("Tarea1");
        assertEquals("Tarea1", id.getValue());
    }

    @Test(expected = IllegalArgumentException.class)
    public void errorIdConEspacios() {
        new Id("Tarea1"); 
    }
}