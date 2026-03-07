public class RecoveryService {

    public static boolean esFolioValido(String folio) {
        // TODO:
        // - null o en blanco -> false
        // - longitud exacta 6
        if(folio == null || folio.isBlank()){
            return false;

        }else{
            return folio.length() == 6;

        }
    }

    public static boolean esTipoValido(int tipo) {
        // TODO: 1, 2 o 3
        return (tipo == 1 || tipo == 2 || tipo == 3);
    }

    public static boolean esMinutoValido(int minutos) {
        // TODO: 1..180
        return (minutos >= 1 && minutos <= 180);
    }

    public static String clasificarCarga(int minutos) {
        // TODO:
        // BAJA <= 30
        // MEDIA 31..90
        // ALTA > 90
        if(minutos <= 30){
            return "BAJA";
        }else if(minutos >= 31 && minutos <= 90){
            return "MEDIA";

        }
        return "ALTA";
    }

    public static boolean debeEscalar(int tipo, int minutos) {
        // TODO: tipo Soporte (1) y minutos > 120
        return (tipo == 1 && minutos > 120);
    }
}
