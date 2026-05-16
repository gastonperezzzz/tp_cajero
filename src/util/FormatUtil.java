package util;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FormatUtil {
    private static final DateTimeFormatter FECHA_FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");

    public static String formatearFecha(LocalDateTime fecha) {
        return fecha.format(FECHA_FORMATO);
    }
}
