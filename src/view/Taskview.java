package view;

import java.util.List;

import model.Task;

public class Taskview {

    public void mostrarTareas(List<Task> tareas) {
        System.out.println("=== Lista Tareas ===");
        int aux = 1;
        for (Task t : tareas) {
            String estado = t.isCompletado() ? "[x] " : "[ ]";
            System.out.println(aux + " . " + estado + " " + t.getName());
            aux++;

        }

    }

}