package principal;

import calculos.Conversion;
import http.ConsultaConversion;
import modelos.MonedApi;
import modelos.Moneda;

import java.util.Scanner;

public class Principal {
    public static void realizarConversion(String monedaPrincipal, String monedaBuscada, Scanner consola) {
        try{
            ConsultaConversion consulta = new ConsultaConversion();
            MonedApi monedApi = consulta.buscaConversion(monedaPrincipal, monedaBuscada);

            System.out.print("Ingrese el valor que deseas convertir: ");
            double monto = Double.parseDouble(consola.nextLine());

            Moneda moneda = new Moneda(monedApi, monto);
            Conversion conversion = new Conversion(moneda);
            conversion.imprimirConversion(moneda);
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Debes ingresar un número.");
        } catch (RuntimeException e) {
            System.out.println("Error al hacer la conversión: " + e.getMessage());
        }
    }


    public static void main(String[] args) {
        Scanner consola = new Scanner(System.in);
        int caso = 0;
        do {
            System.out.print("""
                    ****************************************************
                    Sea Bienvenido al Conversor de Monedas =]
                    
                    1)Dolar ===> Peso Argentino.
                    2)Peso Argentino ===> Dolar.
                    3)Dolar ===> Real Brasileno.
                    4)Real Brasileno ===> Dolar.
                    5)Dolar ===> Peso Colombiano.
                    6)Peso Colombiano ===> Dolar.
                    7)Salir.
                    ****************************************************
                    """);
            try {
                caso = Integer.parseInt(consola.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número del 1 al 7.");
                continue;
            }
            switch (caso){
                case 1:
                    realizarConversion("USD", "ARS", consola);
                    break;
                case 2:
                    realizarConversion("ARS", "USD", consola);
                    break;
                case 3:
                    realizarConversion("USD", "BRL", consola);
                    break;
                case 4:
                    realizarConversion("BRL", "USD", consola);
                    break;
                case 5:
                    realizarConversion("USD", "COP", consola);
                    break;
                case 6:
                    realizarConversion("COP", "USD", consola);
                    break;
                case 7:
                    System.out.println("Cerrando Aplicacion...");
                    break;
                default:
                    System.out.println("Seleccione una opcion valida");
                    break;
            }
        }while (caso != 7);
    }
}
