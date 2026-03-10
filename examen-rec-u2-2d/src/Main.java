import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int totalValidos = 0;
        int totalSoporte = 0, totalCobranza = 0, totalVentas = 0;
        int totalBaja = 0, totalMedia = 0, totalAlta = 0;
        int sumaMinutos = 0;

        while (true) {
            System.out.print("Folio (6 caracteres) o FIN: ");
            String folioEntrada = leer.next();

            if (folioEntrada.equalsIgnoreCase("FIN")) break;

            if (!RecoveryService.esFolioValido(folioEntrada)) {
                System.out.println("Folio inválido");
                continue;
            }

            System.out.print("Tipo (1=Soporte, 2=Cobranza, 3=Ventas): ");
            if (!leer.hasNextInt()) {
                System.out.println("Tipo inválido");
                return;
            }
            int tipoTicket = leer.nextInt();

            if (!RecoveryService.esTipoValido(tipoTicket)) {
                System.out.println("Tipo inválido");
                continue;
            }

            System.out.print("Minutos (1..180): ");
            if (!leer.hasNextInt()) {
                System.out.println("Minutos inválidos");
                return;
            }
            int minutosTicket = leer.nextInt();

            if (!RecoveryService.esMinutoValido(minutosTicket)) {
                System.out.println("Minutos inválidos");
                continue;
            }

            totalValidos++;
            sumaMinutos += minutosTicket;

            if (tipoTicket == 1) totalSoporte++;
            else if (tipoTicket == 2) totalCobranza++;
            else totalVentas++;

            String carga = RecoveryService.clasificarCarga(minutosTicket);
            if (carga.equals("BAJA")) totalBaja++;
            else if (carga.equals("MEDIA")) totalMedia++;
            else totalAlta++;

            if (RecoveryService.debeEscalar(tipoTicket, minutosTicket)) {
                System.out.println("ESCALADO");
                break;
            }
        }

        System.out.println("\n=== RESUMEN FINAL ===");
        System.out.println("Tickets válidos: " + totalValidos);
        System.out.println("Soporte: " + totalSoporte);
        System.out.println("Cobranza: " + totalCobranza);
        System.out.println("Ventas: " + totalVentas);
        System.out.println("Carga BAJA: " + totalBaja);
        System.out.println("Carga MEDIA: " + totalMedia);
        System.out.println("Carga ALTA: " + totalAlta);

        double promedio = (totalValidos == 0) ? 0.0 : (sumaMinutos * 1.0 / totalValidos);
        System.out.printf("Promedio minutos: %.2f\n", promedio);
    }
}