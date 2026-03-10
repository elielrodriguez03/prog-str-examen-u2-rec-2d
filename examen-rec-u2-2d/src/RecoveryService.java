public class RecoveryService {

    public static boolean esFolioValido(String folio) {
        // TODO:
        // - null o en blanco -> false
        // - longitud exacta 6
        if (folio == null || folio.isBlank() || folio.length() != 6) {
            System.out.println("Folio inválido");
            return false;
        }
        return true;
    }

    public static boolean esTipoValido(int tipo) {
        // TODO: 1, 2 o 3

        if (tipo != 1 && tipo != 2 && tipo != 3) {
            System.out.println("Tipo inválido");
            return false;
        }
        return true;
    }

    public static boolean esMinutoValido(int minutos) {
        // TODO: 1..180
        if (minutos < 1 || minutos > 180) {
            System.out.println("Minutos inválidos");
            return false;
        }
        return true;
    }

    public static String clasificarCarga(int minutos) {
        // TODO:
        // BAJA <= 30
        // MEDIA 31..90
        // ALTA > 90
        if (minutos <= 30) {
            return "BAJA";
        } else if (minutos <= 90) {
            return "MEDIA";
        } else {
            return "ALTA";
        }
    }

    public static boolean debeEscalar(int tipo, int minutos) {
        // TODO: tipo Soporte (1) y minutos > 120
        if (tipo == 1 && minutos > 120) {
            System.out.println("ESCALADO");
            return true;
        }
        return false;
    }
}
