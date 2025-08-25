import controller.TaskController;

public class App {
    public static void main(String[] args) throws Exception {

        TaskController controlador = new TaskController();

        controlador.agregarTarea("Estuduar Java");
        controlador.agregarTarea("Estuduar SprintBoot");
        controlador.agregarTarea("Estuduar POO");

        controlador.mostrarTareas();

        controlador.completarTarea(1);
        controlador.completarTarea(2);

        controlador.mostrarTareas();

    }
}
