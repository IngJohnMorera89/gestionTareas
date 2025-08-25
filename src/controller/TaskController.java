package controller;

import java.util.ArrayList;
import java.util.List;

import model.Task;
import view.Taskview;

public class TaskController {

    private List<Task> tareas = new ArrayList<>();
    private Taskview vista = new Taskview();

    public void agregarTarea(String nombre) {
        tareas.add(new Task(nombre));
    }

    public void completarTarea(int indice) {
        if (indice >= 0 && indice < tareas.size()) {
            tareas.get(indice).completar();
        }
    }

    public void mostrarTareas() {
        vista.mostrarTareas(tareas);
    }
}
