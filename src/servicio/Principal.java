package servicio;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner lectura = new Scanner(System.in);
        Conversor conversor = new Conversor();

        int opcion = 0;

        while(opcion != 7){

            System.out.println("""
                    
            ****************************************************
            Sea bienvenido/a al Conversor de Moneda
            
            1) Dólar => Peso argentino
            2) Peso argentino => Dólar
            3) Dólar => Real brasileño
            4) Real brasileño => Dólar
            5) Dólar => Peso colombiano
            6) Peso colombiano => Dólar
            7) Salir
            Elija una opción válida:
            ****************************************************
            """);

            opcion = lectura.nextInt();

            if(opcion == 7){
                System.out.println("Finalizando aplicación...");
                break;
            }

            System.out.println("Ingrese el valor que desea convertir:");
            double valor = lectura.nextDouble();

            conversor.convertir(opcion, valor);
        }

    }
}