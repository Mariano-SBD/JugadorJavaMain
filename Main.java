import java.util.Date;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Jugador j1 = new Jugador(1,"Radamel Falcao",9,new Date(),177f,72f,"Millonarios");
        Jugador j2 = new Jugador(2,"Mariano Beltran",14,new Date(),180f,75f,"Millonarios");
        Jugador j3 = new Jugador(3,"Rodrigo Contreras",27,new Date(),182f,78f,"Millonarios");

        int opcion;

        do {

            System.out.println("\nIngrese id de jugador para observar posible fichaje (1,2 o 3)");
            System.out.println("0 para salir");

            opcion = sc.nextInt();

            if(opcion == 1){
                j1.mostrarJugador();
                j1.correr();
                j1.patear(80,"derecha");
                j1.pasar(j2,50);
            }

            else if(opcion == 2){
                j2.mostrarJugador();
                j2.correr();
                j2.patear(75,"izquierda");
                j2.pasar(j3,45);
            }

            else if(opcion == 3){
                j3.mostrarJugador();
                j3.correr();
                j3.patear(70,"centro");
                j3.pasar(j1,60);
            }

        } while(opcion != 0);

        System.out.println("Programa finalizado");

        sc.close();
    }
}