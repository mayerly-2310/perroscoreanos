package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)  {
        System.out.println("perros coreanos 🌭");
        System.out.println("1. perro lobo: Salchicha ranchera doble y papas picantes --> 20000");
        System.out.println("2. perro hermafrodita: triple tocineta y salhicha XL --> 30000");
        System.out.println("3. perro de langosta: salchicha de langosta --> 40000");
        System.out.println("4. perro montañero: platanitos y mayonesa de aguardiente --> 25000");
        System.out.println("5. perro caleño:salchicha con salsa de chontaduro --> 20000");
        System.out.println("6. perro  barranquillero:butifarra y suero costeño --> 18000");
        System.out.println("7. perro venezolano: salchicha empanizada en harinapan y diablito  --> 10000");
        System.out.println("8. perro infiel: carne mixta con salsa picante  --> 5000");
        System.out.println("9. perro vejetariano: salchicha de carve con salsa soya  --> 30000");
        System.out.println("10.perro africano: longaniza antioqueña -->15000 ");
        System.out.println(" 11. terminar orden ");

        Scanner leerorden= new Scanner(System.in);
        Integer opcion =0;
        while (opcion != 11){
            System.out.println("Bienvenidos a perritos coreanos 🌭");
            System.out.println("registro de pedidos");
            System.out.println("que perro deseas ordenar ");
            opcion=leerorden.nextInt();
            System.out.println("cuantos perros deseas ");
            Integer cantidadperros= leerorden.nextInt();

            //Evaluando el pedido
            System.out.println("su perro elegido fue....."+opcion);
            System.out.println("la cantidad de perros fue...."+cantidadperros);
        }







    }
}