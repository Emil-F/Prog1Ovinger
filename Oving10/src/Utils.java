public class Utils {
    public String removeNonDigits(String str) {
        return str.replaceAll("\\D", "");
    }

    public long convertToDatoOgTidspunkt(String dato, String tidspunkt) {
        return Long.parseLong((dato + tidspunkt).replaceAll("\\D", ""));
    }
}
