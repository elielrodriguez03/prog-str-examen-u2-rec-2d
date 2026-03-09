public class RecoveryService {

    public static boolean esFolioValido(String folio) {
        return folio != null && folio.trim().length() == 6;
    }

    public static boolean esTipoValido(int tipo) {
        switch (tipo){
            case 1:
                return true;
            case 2:
                return true;
            case 3:
                return true;
            default:
                return false;
        }
    }

    public static boolean esMinutoValido(int minutos) {
        if (minutos >= 1 && minutos <= 180) {
            return true;
        }
        return false;
    }

    public static String clasificarCarga(int minutos) {
        if (minutos <= 30){
            return "BAJA";
        } else if (minutos <= 90) {
            return "MEDIA";
        }else {
            return "ALTA";
        }
    }

    public static boolean debeEscalar(int tipo, int minutos) {
      if (minutos > 120 && tipo == 1){
          return true;
      }
        return false;
    }
}
