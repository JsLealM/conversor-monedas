package modelos;

public record MonedApi(String base_code,
                       String target_code,
                       double conversion_rate) {
}
