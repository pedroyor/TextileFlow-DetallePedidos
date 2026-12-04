package textileflow;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import textileflow.datos.DetallePedidoDAO;
import textileflow.modelo.DetallePedido;

public class Aplicacion {
    public static void main(String[] args) {
        DetallePedidoDAO dao = new DetallePedidoDAO();

        try (Scanner entrada = new Scanner(System.in)) {
            while (true) {
                System.out.println("\nTextileFlow ERP | Detalle de pedidos");
                System.out.println("1. Registrar");
                System.out.println("2. Consultar");
                System.out.println("3. Actualizar");
                System.out.println("4. Eliminar");
                System.out.println("0. Salir");
                System.out.print("Opción: ");

                if (!entrada.hasNextLine()) {
                    return;
                }

                String opcion = entrada.nextLine().trim();
                try {
                    switch (opcion) {
                        case "1" -> {
                            dao.registrar(leerDetalle(entrada));
                            System.out.println("Detalle registrado.");
                        }
                        case "2" -> mostrarDetalles(dao.consultarPorPedido(
                            leerEnteroPositivo(entrada, "Número del pedido")
                        ));
                        case "3" -> {
                            boolean actualizado = dao.actualizar(leerDetalle(entrada));
                            System.out.println(actualizado ? "Cantidad actualizada." : "No se encontró el detalle.");
                        }
                        case "4" -> {
                            int idPedido = leerEnteroPositivo(entrada, "Número del pedido");
                            String idVariante = leerVariante(entrada);
                            boolean eliminado = dao.eliminar(idPedido, idVariante);
                            System.out.println(eliminado ? "Detalle eliminado." : "No se encontró el detalle.");
                        }
                        case "0" -> { return; }
                        default -> System.out.println("Selecciona una opción entre 0 y 4.");
                    }
                } catch (IllegalArgumentException error) {
                    System.out.println(error.getMessage());
                } catch (SQLException error) {
                    switch (error.getErrorCode()) {
                        case 1062 -> System.out.println("Esa variante ya está registrada en el pedido.");
                        case 1452 -> System.out.println("El pedido o la variante no existe.");
                        default -> System.out.println("Error de MySQL: " + error.getMessage());
                    }
                }
            }
        }
    }

    private static DetallePedido leerDetalle(Scanner entrada) {
        int idPedido = leerEnteroPositivo(entrada, "Número del pedido");
        String idVariante = leerVariante(entrada);
        int cantidad = leerEnteroPositivo(entrada, "Cantidad");
        return new DetallePedido(idPedido, idVariante, cantidad);
    }

    private static int leerEnteroPositivo(Scanner entrada, String campo) {
        System.out.print(campo + ": ");
        String texto = entrada.nextLine().trim();

        try {
            int numero = Integer.parseInt(texto);
            if (numero > 0) {
                return numero;
            }
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException(campo + " debe ser un entero mayor que cero.");
        }

        throw new IllegalArgumentException(campo + " debe ser un entero mayor que cero.");
    }

    private static String leerVariante(Scanner entrada) {
        System.out.print("Código de la variante: ");
        String variante = entrada.nextLine().trim();

        if (variante.isEmpty() || variante.length() > 10) {
            throw new IllegalArgumentException("Escribe un código de variante de 1 a 10 caracteres.");
        }

        return variante;
    }

    private static void mostrarDetalles(List<DetallePedido> detalles) {
        if (detalles.isEmpty()) {
            System.out.println("El pedido no tiene detalles registrados.");
            return;
        }

        for (DetallePedido detalle : detalles) {
            System.out.printf("Pedido %d | Variante %s | Cantidad %d%n",
                detalle.getIdPedido(), detalle.getIdVariante(), detalle.getCantidad());
        }
    }
}