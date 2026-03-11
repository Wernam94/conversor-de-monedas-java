package servicio;

import api.ConsultaAPI;
import modelo.Moneda;
import com.google.gson.Gson;
import java.util.Map;

public class Conversor {

    public void convertir(int opcion, double valor){

        ConsultaAPI consulta = new ConsultaAPI();
        String json = consulta.obtenerDatos();

        Gson gson = new Gson();
        Moneda moneda = gson.fromJson(json, Moneda.class);

        Map<String, Double> tasas = moneda.conversion_rates;

        double resultado = 0;

        switch (opcion){

            case 1:
                resultado = valor * tasas.get("ARS");
                System.out.println("Resultado: " + resultado + " pesos argentinos");
                break;

            case 2:
                resultado = valor / tasas.get("ARS");
                System.out.println("Resultado: " + resultado + " dólares");
                break;

            case 3:
                resultado = valor * tasas.get("BRL");
                System.out.println("Resultado: " + resultado + " reales brasileños");
                break;

            case 4:
                resultado = valor / tasas.get("BRL");
                System.out.println("Resultado: " + resultado + " dólares");
                break;

            case 5:
                resultado = valor * tasas.get("COP");
                System.out.println("Resultado: " + resultado + " pesos colombianos");
                break;

            case 6:
                resultado = valor / tasas.get("COP");
                System.out.println("Resultado: " + resultado + " dólares");
                break;

            default:
                System.out.println("Opción inválida");
        }

    }
}