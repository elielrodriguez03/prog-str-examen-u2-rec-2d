import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int totalTicketsValidos = 0;

        int totalSoporte = 0;
        int totalCobranza = 0;
        int totalVentas = 0;

        int totalBaja = 0;
        int totalMedia = 0;
        int totalAlta = 0;

        int sumaMinutos = 0;

        while (true) {

            System.out.print("Folio: ");
            String folio = scanner.nextLine();

            if (folio.equalsIgnoreCase("FIN")) {
                break;
            }

            if (!RecoveryService.esFolioValido(folio)) {
                System.out.println("Folio inválido");
                continue;
            }

            System.out.print("Tipo (1 Soporte, 2 Cobranza, 3 Ventas): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Tipo inválido");
                return;
            }

            int tipo = scanner.nextInt();
            scanner.nextLine();

            if (!RecoveryService.esTipoValido(tipo)) {
                System.out.println("Tipo inválido");
                continue;
            }

            System.out.print("Minutos estimados: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Minutos inválidos");
                return;
            }

            int minutos = scanner.nextInt();
            scanner.nextLine();

            if (!RecoveryService.esMinutoValido(minutos)) {
                System.out.println("Minutos inválidos");
                continue;
            }

            if (RecoveryService.debeEscalar(tipo, minutos)) {
                System.out.println("ESCALADO");
                break;
            }

            String carga = RecoveryService.clasificarCarga(minutos);

            if (carga.equals("BAJA")) {
                totalBaja++;
            } else if (carga.equals("MEDIA")) {
                totalMedia++;
            } else {
                totalAlta++;
            }

            if (tipo == 1) {
                totalSoporte++;
            } else if (tipo == 2) {
                totalCobranza++;
            } else {
                totalVentas++;
            }

            totalTicketsValidos++;

            sumaMinutos += minutos;
        }

        double promedio = 0;

        if (totalTicketsValidos > 0) {
            promedio = (double) sumaMinutos / totalTicketsValidos;
        }

        System.out.println("----- RESUMEN -----");
        System.out.println("totalTicketsValidos: " + totalTicketsValidos);
        System.out.println("totalSoporte: " + totalSoporte);
        System.out.println("totalCobranza: " + totalCobranza);
        System.out.println("totalVentas: " + totalVentas);
        System.out.println("totalBaja: " + totalBaja);
        System.out.println("totalMedia: " + totalMedia);
        System.out.println("totalAlta: " + totalAlta);

        System.out.printf("promedioMinutos: %.2f\n", promedio);

    }
}