package calculos;

import modelos.Moneda;

import java.text.DecimalFormat;

public class Conversion {
    private double conversionTotal;

    public Conversion (Moneda moneda){
        this.conversionTotal = moneda.getMonto() * moneda.getTasaConversion();
    }

    public double getConversionTotal (){
        DecimalFormat df = new DecimalFormat("#.00");
        return Double.valueOf(df.format(this.conversionTotal));
    }

    public void imprimirConversion (Moneda moneda){
        System.out.println("El valor "+moneda.getMonto()+" ["+moneda.getMonedaPrincipal()+
                "] corresponde al valor final de ===> "+ getConversionTotal()+
                " ["+moneda.getMonedaConvertir()+"]");
    }

}
