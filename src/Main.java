import model.*;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int opcion = 0;
        String correo;
        String nombreUsu;
        String password;

        Criatura criatura1 = null;
        Criatura criatura2 = null;
        Criatura criatura3 = null;

        GestionarCombate combate1 = new GestionarCombate();

        Scanner sc = new Scanner(System.in);

        System.out.println("------------------------ INICIAR SESION ------------------------");
        System.out.println(" -> Introduce tu correo electronico: ");
        correo = sc.nextLine();
        System.out.println(" -> Introduce un numero de usuario: ");
        nombreUsu = sc.nextLine();
        System.out.println(" -> Introduce tu contraseña: ");
        password = sc.nextLine();
        Jugador jugador1 = new Jugador(nombreUsu, password, correo);
        System.out.println("------------------------ SESION INICIADA ------------------------\n");

        do {
            System.out.println("------------------------ TEK - KEN ------------------------");
            System.out.println("1. Crear Criatura");
            System.out.println("2. Hacer comer a un criatura determinada");
            System.out.println("3. Hacer descansar a un criatura determinada");
            System.out.println("4. Realizar lucha");
            System.out.println("5. Mostrar caracteristicas de una determinada criatura");
            System.out.println("6. Mostrar datos del jugador");
            System.out.println("7. Salir");
            System.out.println("Escoge una de las opciones: ");
            opcion = sc.nextInt(); sc.nextLine();
            System.out.println("------------------------ TEK - KEN ------------------------");
            switch (opcion){
                case 1:
                    int criatura = 0;
                    System.out.println("------------------------ CREACION ------------------------");
                    System.out.println("1 - Orco");
                    System.out.println("2 - Enano");
                    System.out.println("3 - Elfo");
                    System.out.println("Elige un tipo de criatura: ");
                    criatura = sc.nextInt(); sc.nextLine();
                    switch (criatura){
                        case 1:
                            System.out.println("Elige un nombre para tu Orco: ");
                            criatura1 = new Orco(sc.nextLine());
                            System.out.println("¡ " + criatura1.getNombre() + " se ha creado correctamente !");
                            break;
                        case 2:
                            System.out.println("Elige un nombre para tu Enano: ");
                            criatura2 = new Enano(sc.nextLine());
                            System.out.println("¡ " + criatura2.getNombre() + " se ha creado correctamente !");
                            break;
                        case 3:
                            System.out.println("Elige un nombre para tu Elfo: ");
                            criatura3 = new Elfo(sc.nextLine());
                            System.out.println("¡ " + criatura3.getNombre() + " se ha creado correctamente !");
                            break;
                    }
                    System.out.println("------------------------ CREACION ------------------------");
                    break;

                case 2:
                    int criaturaCome = 0;
                    System.out.println("------------------------ COMER ------------------------");
                    System.out.println("1 - Orco");
                    System.out.println("2 - Enano");
                    System.out.println("3 - Elfo");
                    System.out.println("¿Que criatura quieres que coma?");
                    criaturaCome = sc.nextInt();
                    switch (criaturaCome){
                        case 1:
                            if (criatura1 == null){
                                System.out.println("El Orco no se ha creado");
                                break;
                            } else {
                                criatura1.comer();
                                System.out.println("¡ " + criatura1.getNombre() + " esta lleno!");
                            }
                            break;
                        case 2:
                            if (criatura2 == null){
                                System.out.println("El Enano no se ha creado");
                                break;
                            } else {
                                criatura2.comer();
                                System.out.println("¡ " + criatura2.getNombre() + " esta lleno!");
                            }
                            break;
                        case 3:
                            if (criatura3 == null){
                                System.out.println("El Elfo no se ha creado");
                                break;
                            } else {
                                criatura3.comer();
                                System.out.println("¡ " + criatura3.getNombre() + " esta lleno!");
                            }
                            break;
                    }
                    System.out.println("------------------------ COMER ------------------------");
                    break;
                case 3:
                    int criaturaDescansa = 0;
                    System.out.println("------------------------ DESCANSAR ------------------------");
                    System.out.println("1 - Orco");
                    System.out.println("2 - Enano");
                    System.out.println("3 - Elfo");
                    System.out.println("¿Que criatura quieres que descanse?");
                    criaturaDescansa = sc.nextInt();
                    switch (criaturaDescansa){
                        case 1:
                            if (criatura1 == null){
                                System.out.println("El Orco no se ha creado");
                                break;
                            } else {
                                criatura1.descansar();
                                System.out.println("¡ " + criatura1.getNombre() + " esta como nuevo !");
                            }
                            break;
                        case 2:
                            if (criatura2 == null){
                                System.out.println("El Enano no se ha creado");
                                break;
                            } else {
                                criatura2.descansar();
                                System.out.println("¡ " + criatura2.getNombre() + " esta como nuevo !");
                            }
                            break;
                        case 3:
                            if (criatura3 == null){
                                System.out.println("El Elfo no se ha creado");
                                break;
                            } else {
                                criatura3.descansar();
                                System.out.println("¡ " + criatura3.getNombre() + " esta como nuevo!");
                            }
                            break;
                    }
                    System.out.println("------------------------ DESCANSAR ------------------------");
                    break;
                case 4:
                    int combate;
                    System.out.println("------------------------ VS ------------------------");
                    System.out.println("Elige quien quieres que pelee: " + "\n1 - Orco vs Enano \n2 - Orco vs Elfo \n3 - Enano vs Elfo");
                    combate = sc.nextInt(); sc.nextLine();
                    switch (combate){
                        case 1:
                            if (criatura1 == null || criatura2 == null){
                                System.out.println("Hay alguna criatura que NO ha sido creada");
                            } else {
                                System.out.println("La criatura " +criatura1.getNombre()+ " y " +criatura2.getNombre()+ " se enfrentan");
                                combate1.realizarCombate(criatura1, criatura2);
                                System.out.println("Media de " +criatura1.getNombre()+ " = " +criatura1.media());
                                System.out.println("Media de " +criatura2.getNombre()+ " = " +criatura2.media());
                                if (criatura1.media()>= criatura2.media()){
                                    System.out.println(criatura1+ " HA GANADO");
                                } else {
                                    System.out.println(criatura2+ " HA GANADO");
                                }
                            }
                            System.out.println("------------------------ VS ------------------------");
                            break;
                        case 2:
                            if (criatura1 == null || criatura3 == null){
                                System.out.println("Hay alguna criatura que NO ha sido creada");
                            } else {
                                System.out.println("La criatura " +criatura1.getNombre()+ " y " +criatura3.getNombre()+ " se enfrentan");
                                combate1.realizarCombate(criatura1,criatura3);
                                System.out.println("Media de " +criatura1.getNombre()+ " = " +criatura1.media());
                                System.out.println("Media de " +criatura3.getNombre()+ " = " +criatura3.media());
                                if (criatura1.media()>= criatura3.media()){
                                    System.out.println(criatura1+ " HA GANADO");
                                } else {
                                    System.out.println(criatura3+ " HA GANADO");
                                }
                            }
                            System.out.println("------------------------ VS ------------------------");
                            break;
                        case 3:
                            if (criatura2 == null || criatura3 == null){
                                System.out.println("Hay alguna criatura que NO ha sido creada");
                            } else {
                                System.out.println("La criatura " +criatura2.getNombre()+ " y " +criatura3.getNombre()+ " se enfrentan");
                                combate1.realizarCombate(criatura3,criatura2);
                                System.out.println("Media de " +criatura2.getNombre()+ " = " +criatura2.media());
                                System.out.println("Media de " +criatura3.getNombre()+ " = " +criatura3.media());
                                if (criatura2.media()>= criatura3.media()){
                                    System.out.println(criatura2+ " HA GANADO");
                                } else {
                                    System.out.println(criatura3+ " HA GANADO");
                                }
                            }
                            System.out.println("------------------------ VS ------------------------");
                            break;
                    }
                    break;
                case 5:
                    int caracteristicas;
                    System.out.println("------------------------ CARACTERISTICAS DE CRIATURA ------------------------");
                    System.out.println("1 - Orco\n2 - Enano\n3 - Elfo\nIndica de que criatura quieres mostrar caracteristicas: ");
                    caracteristicas = sc.nextInt();sc.nextLine();
                    switch (caracteristicas){
                        case 1:
                            if (criatura1 == null){
                                System.out.println("El Orco no se ha creado");
                                break;
                            } else {
                                System.out.println(criatura1.toString());
                            }
                            break;
                        case 2:
                            if (criatura2 == null){
                                System.out.println("El Enano no se ha creado");
                                break;
                            } else {
                                System.out.println(criatura2.toString());
                            }
                            break;
                        case 3:
                            if (criatura3 == null){
                                System.out.println("El Elfo no se ha creado");
                                break;
                            } else {
                                System.out.println(criatura3.toString());
                            }
                            break;
                    }
                    System.out.println("------------------------ CARACTERISTICAS DE CRIATURA ------------------------");
                    break;
                case 6:
                    System.out.println("------------------------ CARACTERISTICAS DE JUGADOR ------------------------");
                    if (jugador1 == null){
                        System.out.println("El Jugador NO ha sido creado");
                    }
                    System.out.println(jugador1.toString());
                    System.out.println("------------------------ CARACTERISTICAS DE JUGADOR ------------------------");
                    break;
            }
        } while (opcion != 7);
    }
}