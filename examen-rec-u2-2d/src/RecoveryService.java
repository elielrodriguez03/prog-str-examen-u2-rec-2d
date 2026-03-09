public class RecoveryService {

    public static boolean esFolioValido(String folio) {
        // null o vacío -> false
        if (folio == null) {
            return false;
        }

        folio = folio.trim();

        if (folio.isEmpty()) {
            return false;
        }

        // longitud exacta de 6 caracteres
        if (folio.length() != 6) {
            return false;
        }

        return true;
    }

    public static boolean esTipoValido(int tipo) {
        // solo 1, 2 o 3
        if (tipo == 1 || tipo == 2 || tipo == 3) {
            return true;
        }
        return false;
    }

    public static boolean esMinutoValido(int minutos) {
        // rango 1..180
        if (minutos >= 1 && minutos <= 180) {
            return true;
        }
        return false;
    }

    public static String clasificarCarga(int minutos) {

        if (minutos <= 30) {
            return "BAJA";
        } else if (minutos <= 90) {
            return "MEDIA";
        } else {
            return "ALTA";
        }
    }

    public static boolean debeEscalar(int tipo, int minutos) {
        // Soporte (1) y minutos > 120
        if (tipo == 1 && minutos > 120) {
            return true;
        }
        return false;
    }
}
