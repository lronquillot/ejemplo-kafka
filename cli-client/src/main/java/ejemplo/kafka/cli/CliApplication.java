package ejemplo.kafka.cli;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ejemplo.kafka.cli.service.CliService;
import ejemplo.kafka.cli.exception.CliErrorHandler;
import lombok.AllArgsConstructor;

import java.util.Scanner;

@SpringBootApplication
@AllArgsConstructor
public class CliApplication implements CommandLineRunner {

    private final CliService cliService;
    private final CliErrorHandler errorHandler;

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(CliApplication.class);
        app.setWebApplicationType(WebApplicationType.NONE);
        app.run(args);
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        System.out.println("\n*********************************************");
        System.out.println("*          CLI - APACHE KAFKA               *");
        System.out.println("*********************************************");

        while (!salir) {
            try {
                System.out.println("\nSeleccione una opción:");
                System.out.println("1. Ejemplo 1: Tópico simple-test");
                System.out.println("2. Ejemplo 2: Manejo de Errores (Forzar error)");
                System.out.println("3. Ejemplo 3: Tópico test-database (WebFlux)");
                System.out.println("4. Ejemplo 4: Tópico replica-test");
                System.out.println("5. Salir");
                System.out.print("Opción > ");

                String opcion = scanner.nextLine();

                switch (opcion) {
                    case "1":
                        procesarLlamada("/publish/simple", scanner);
                        break;
                    case "2":
                        System.out.println("Respuesta: " + cliService.forceError());
                        break;
                    case "3":
                        procesarLlamada("/publish/database", scanner);
                        break;
                    case "4":
                        procesarLlamada("/publish/replica", scanner);
                        break;
                    case "5":
                        salir = true;
                        System.out.println("Cerrando sistema...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                errorHandler.handle(e);
            }
        }
    }

    private void procesarLlamada(String endpoint, Scanner scanner) {
        System.out.print("Ingrese el mensaje/ID para enviar: ");
        String mensaje = scanner.nextLine();
        System.out.println("Respuesta: " + cliService.callAPI(endpoint, mensaje));
    }
}
