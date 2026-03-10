public class RecoveryService {

    public static boolean esFolioValido(String folio) {
        // TODO:
        // - null o en blanco -> false
        if(folio ==  null) {
            return false;
        }
        if (folio.trim().isEmpty()){
            return false;
        }
        // - longitud exacta 6
        if (folio.length() != 6){
            return false;
        }

        return true;
    }

    public static boolean esTipoValido(int tipo) {
        // TODO: 1, 2 o 3
        if(tipo == 1 || tipo == 2 || tipo == 3){
            return true;
        }
        return false;
    }

    public static boolean esMinutoValido(int minutos) {
        // TODO: 1..180
        if(minutos >= 1 && minutos<= 180){
            return true;
        }
        return false;
    }

    public static String clasificarCarga(int minutos) {
        // TODO:
        // BAJA <= 30
        if (minutos<=30){
            return "BAJA";
        }else if(minutos >=31 && minutos<=90){// MEDIA 31..90
            return "MEDIA";
        }else {
            return "ALTA";// ALTA > 90
        }

    }

    public static boolean debeEscalar(int tipo, int minutos) {
        // TODO: tipo Soporte (1) y minutos > 120
        if(tipo == 1 && minutos > 120){
            return true;
        }
        return false;
    }
}
