import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = scanner.nextInt();

        do {
            System.out.println("---MENU---");
            System.out.println("1. Registrar una tarea");
            System.out.println("2. Modificar  tareas");
            System.out.println("3. Listar tareas");
            System.out.println("4. Completar Tarea");
            System.out.println("5. Mostrar completas");
            System.out.println("6. Listar incompletas");
            System.out.println("7. Salir");

        }
        while (opcion != 7);


    }
}
