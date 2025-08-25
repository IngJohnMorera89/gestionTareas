package model;

public class Task {

    private String name;
    private boolean completada;

    // Constructor

    public Task(String name) {
        this.name = name;

    }

    public String getName() {
        return name;
    }

    public boolean isCompletado() {

        return completada;
    }

    public void completar() {
        this.completada = true;
    }

}
