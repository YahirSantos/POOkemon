import java.util.Scanner;
import java.util.Random;

public class main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);
        boolean miTurno = true;
        int jugando = 1;
        boolean reinicio;

        while (jugando == 1) {
            reinicio = false;
            System.out.println("Pokemon Java!!!!\n");
            System.out.println("(Entrenador Java): Hola! Soy el entrenador Java, bienvenido a tu aventura en pokemon! ");
            System.out.println("(Entrenador Java): En este programa lucharemos hasta la muerte con pokemones iniciales.");
            System.out.println("(Entrenador Java): Para empezar, elige tu inicial!\n ");
            System.out.println("* ¿Que inicial elijo?: ");
            pokemon miPokemon = seleccionarInicial(sc);
            System.out.println("\n(Entrenador Java): Muy bien, " + miPokemon.nombre + " eh?");
            System.out.println("(Entrenador Java): Como eres nuevo por aquí te dejare elegir mi pokemon.");
            System.out.println("(Entrenador Java): De todos modos aquí reviven al instate... por alguna razon.\n");
            System.out.println("* Contra que pokemon quiero luchar:");
            pokemon pokemonEnemigo = seleccionarEnemigo(sc);
            System.out.println("(Entrenador Java): " + pokemonEnemigo.nombre + "? JA! Esta bien, veamos si eres mas duro de lo que te ves!\n");
            System.out.println("COMIENZA LA BATALLA!!!");
            System.out.println("Ve "+ miPokemon + ("!!!"));
            miPokemon.ps = miPokemon.psmax;
            pokemonEnemigo.ps = pokemonEnemigo.psmax;

            while (miPokemon.ps > 0 && pokemonEnemigo.ps > 0) {
                if(reinicio) break;
                if(miTurno){
                    mostrarSalud(miPokemon, miTurno);
                    System.out.println("Tu turno.");
                    System.out.println("1. Pelear");
                    System.out.println("2. Huir");
                    char op = sc.next().charAt(0);
                    switch (op) {
                        case '1':
                            miTurnoPelear(miPokemon, pokemonEnemigo, sc);
                            miTurno = false;
                            break;
                        case '2':
                            System.out.println("\nHuyes de la pelea...");
                            jugando = miTurnoHuir(sc);
                            if(jugando == 1){
                                reinicio = true;
                            } else if (jugando == 2) {
                                System.exit(0);
                            }
                    }
                }
                else{
                    System.out.println("\nTurno del oponente.");
                    mostrarSalud(pokemonEnemigo, miTurno);
                    turnoEnemigo(pokemonEnemigo, miPokemon, random);
                    miTurno = true;
                }
            }
            if(pokemonEnemigo.ps <= 0){
                pokemonEnemigo.desmayarse();
                System.out.println("Has ganado!");
                miPokemon.subirNivel(random.nextInt(19)+92);
                jugando = miTurnoHuir(sc);
            }
            else if (miPokemon.ps <= 0){
                miPokemon.desmayarse();
                System.out.println("Has perdido!");
                jugando = miTurnoHuir(sc);
            }
        }


    }

    public static pokemon seleccionarInicial(Scanner sc) {
        while (true) {
            System.out.println("1. Charmander");
            System.out.println("2. Squirtle");
            System.out.println("3. Bulbasaur");
            char op = sc.next().charAt(0);

            switch (op) {
                case '1':
                    Charmander cham = new Charmander();
                    System.out.println("Has elegido a Charmander!");
                    System.out.println("Analizando con Pokedex...");
                    cham.mostrarDescripcion();
                    return cham;
                case '2':
                    Squirtle sqam = new Squirtle();
                    System.out.println("Has elegido a Squirtle!");
                    System.out.println("Analizando con Pokedex...");
                    sqam.mostrarDescripcion();
                    return sqam;
                case '3':
                    Bulbasaur bsam = new Bulbasaur();
                    System.out.println("Has elegido a Bulbasaur!");
                    System.out.println("Analizando con Pokedex...");
                    bsam.mostrarDescripcion();
                    return bsam;
                default:
                    System.out.println("Pokemon invalido!");
                    break;
            }
        }
    }

    public static pokemon seleccionarEnemigo(Scanner sc) {
        while(true) {
            System.out.println("1. Charmander");
            System.out.println("2. Squirtle");
            System.out.println("3. Bulbasaur");
            char op = sc.next().charAt(0);

            switch (op) {
                case '1':
                    Charmander chen = new Charmander();
                    System.out.println("Entrenador Java te ha retado a una batalla!");
                    System.out.println("Entrenador Java ha enviado a Charmander!");
                    System.out.println("(Charmander): Charmander!");
                    return chen;
                case '2':
                    Squirtle sqen = new Squirtle();
                    System.out.println("Entrenador Java te ha retado a una batalla!");
                    System.out.println("Entrenador Java ha enviado a Squirtle!");
                    System.out.println("(Squirtle): Squirtle!");
                    return sqen;
                case '3':
                    Bulbasaur bsen = new Bulbasaur();
                    System.out.println("Entrenador Java te ha retado a una batalla!");
                    System.out.println("Entrenador Java ha enviado a Bulbasaur!");
                    System.out.println("(Bulbasaur): Bulbasaur!");
                    return bsen;
                default:
                    System.out.println("Pokemon invalido!");
                    break;
            }
        }


    }

    public static void mostrarSalud(pokemon p, boolean turno) {
        if (turno) {
            System.out.println("\n"+p.nombre + " | PS: " + p.ps + "/" + p.psmax + " (Aliado)");
        }
        else {
            System.out.println(p.nombre + " | PS: " + p.ps + "/" + p.psmax + " (Enemigo)");
        }
    }

    public static void miTurnoPelear(pokemon miPokemon, pokemon pokemonEnemigo, Scanner sc) {
            while(true) {
                System.out.println("Elegir movimiento:");
                System.out.println("1. " + miPokemon.ataques[0].getNombre());
                System.out.println("2. " + miPokemon.ataques[1].getNombre());
                System.out.println("3. " + miPokemon.ataques[2].getNombre());
                System.out.println("4. " + miPokemon.ataques[3].getNombre());
                int ataque = sc.nextInt();

                switch (ataque) {
                    case 1:
                        miPokemon.ataques[0].usar();
                        pokemonEnemigo.recibirAtaque(miPokemon.ataques[0].getTipo(), miPokemon.atacar());
                        break;
                    case 2:
                        miPokemon.ataques[1].usar();
                        pokemonEnemigo.recibirAtaque(miPokemon.ataques[1].getTipo(), miPokemon.atacar());
                        break;
                    case 3:
                        miPokemon.ataques[2].usar();
                        pokemonEnemigo.recibirAtaque(miPokemon.ataques[2].getTipo(), miPokemon.atacar());
                        break;
                    case 4:
                        miPokemon.ataques[3].usar();
                        pokemonEnemigo.recibirAtaque(miPokemon.ataques[3].getTipo(), miPokemon.atacar());
                        break;
                    default:
                        System.out.println("Movimiento invalido!");
                        continue;
                }
                break;
            }
    }

    public static int miTurnoHuir(Scanner sc) {
        System.out.println("¿Qué deseas hacer?");
        System.out.println("1. Volver y fingir ser otra persona para engañar al entrenador (REINICIAR JUEGO)");
        System.out.println("2. Saquenme de aqui, ese entrenador me dio miedito (SALIR DEL JUEGO)");
        char op = sc.next().charAt(0);

        switch (op) {
            case '1':
                System.out.println("Me disfrazo de otra persona y vuelvo a empezar.");
                return 1;
            case '2':
                System.out.println("Me voy de aqui!");
                return 2;
            default:
                System.out.println("¡¿Que estoy haciendo?! ¡Este loco me va a volver a atacar si sigo aqui parado!");
                return 0;
        }
    }

    public static void turnoEnemigo(pokemon pokemonEnemigo, pokemon miPokemon, Random random) {
        int numAtaque = random.nextInt(4);
        Ataque ataque = pokemonEnemigo.ataques[numAtaque];
        ataque.usar();
        miPokemon.recibirAtaque(ataque.getTipo(), pokemonEnemigo.atacar());
    }
}