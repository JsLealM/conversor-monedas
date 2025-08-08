package modelos;

public class Moneda {
    private String monedaPrincipal;
    private String monedaConvertir;
    private double monto;
    private double tasaConversion;

    public Moneda (MonedApi monedaPrincipal, double monto){
        this.monto = monto;
        this.monedaPrincipal = monedaPrincipal.base_code();
        this.monedaConvertir = monedaPrincipal.target_code();
        this.tasaConversion  = monedaPrincipal.conversion_rate();
    }

    public String getMonedaPrincipal() {
        return monedaPrincipal;
    }
    public String getMonedaConvertir() {
        return monedaConvertir;
    }
    public double getMonto() {
        return monto;
    }
    public double getTasaConversion() {
        return tasaConversion;
    }
}
