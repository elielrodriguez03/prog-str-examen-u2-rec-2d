public class RecoveryService {

    public static boolean esFolioValido(String folio) {

        if (folio == null || folio.trim().isEmpty()) {
            return false;
        }

        if (folio.length() == 6) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean esTipoValido(int tipo) {

        if (tipo >= 1 && tipo <= 3) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean esMinutoValido(int minutos) {

        if (minutos >= 1 && minutos <= 180) {
            return true;
        } else {
            return false;
        }
    }

    public static String clasificarCarga(int minutos) {

        if (minutos <= 30) {
            return "BAJA";
        }

        else if (minutos <= 90) {
            return "MEDIA";
        }

        else {
            return "ALTA";
        }
    }

    public static boolean debeEscalar(int tipo, int minutos) {

        if (tipo == 1 && minutos > 120) {
            return true;
        } else {
            return false;
        }
    }
}