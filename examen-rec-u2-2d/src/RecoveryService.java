public class RecoveryService {

    public static boolean esFolioValido(String folio) {
        // TODO:
        // - null o en blanco -> false
        // - longitud exacta 6
        if (folio == null) {
            return false;
        }
        folio = folio.trim();
        if (folio.length() != 6) {
            return false;
        }
        return true;
    }

    public static boolean esTipoValido(int tipo) {
        if (tipo == 1 || tipo == 2 || tipo == 3) {
            // TODO: 1, 2 o 3
            return true;
        }
        return false;
    }

    public static boolean esMinutoValido(int minutos) {
        if (minutos >= 1 && minutos <= 180) {
            // TODO: 1..180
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
        // TODO:
        // BAJA <= 30
        // MEDIA 31..90
        // ALTA > 90

    public static boolean debeEscalar(int tipo, int minutos) {
    if (tipo == 1 && minutos > 120) {
        // TODO: tipo Soporte (1) y minutos > 120
        return true;
    }
    return false;
    }
}
