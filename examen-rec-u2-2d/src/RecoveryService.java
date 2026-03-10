public class RecoveryService {

    public static boolean esFolioValido(String folio) {
        if (folio == null || folio.isBlank()) {
            return false;
        }
        return folio.length() == 6;
    }

    public static boolean esTipoValido(int tipo) {
        return tipo >= 1 && tipo <= 3;
    }

    public static boolean esMinutoValido(int minutos) {
        return minutos >= 1 && minutos <= 180;
    }

    public static String clasificarCarga(int minutos) {
        if (minutos <= 30) return "BAJA";
        if (minutos <= 90) return "MEDIA";
        return "ALTA";
    }

    public static boolean debeEscalar(int tipo, int minutos) {
        return tipo == 1 && minutos > 120;
    }
}