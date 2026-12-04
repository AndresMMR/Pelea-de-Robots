import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        ArrayList<Robot> arena = new ArrayList<>();
        ArrayList<Robot> chatarra = new ArrayList<>();
        
        System.out.print("Cuantos Robots Van a luchar?: ");
        Integer robots = sc.nextInt();
        sc.nextLine();
        
        for (int i = 1; i <= robots; i++){
            
            System.out.print("Ingrese el nombre del Robot " + i + ": ");
            String nombre1 = sc.nextLine();
            
            System.out.print("Ingrese la energia del Robot " + i + ": ");
            Integer energia1 = sc.nextInt();
            
            System.out.print("Ingrese el nivel de ataque del Robot " + i + ": ");
            Integer ataque = sc.nextInt();
            sc.nextLine();
            
            Robot r = new Robot(nombre1, energia1, ataque);

            arena.add(r);
        }

        Integer turnos = 1;

        while (arena.size() > 1) {
            
            System.out.println("==TURNO " + turnos + " ==");

            for (int i = 0; i < arena.size(); i++){
                System.out.print(i + ". ");
                arena.get(i).estado();
            }

            System.out.print("Que robot usas: ");
            Integer robot = sc.nextInt();

            if (robot >= arena.size()){
                System.out.print("Ese robot no existe, intentalo de nuevo: ");
                robot = sc.nextInt();
            }

            Robot robot2 = arena.get(robot);

            System.out.println("1. Atacar");
            System.out.println("2. Reparar");
            System.out.print("Elige que hacer: ");
            Integer decide = sc.nextInt();

            if(decide > 2){
                System.out.print("Número incorrecto, intente de nuevo: ");
                decide = sc.nextInt();
            }

            if (decide == 1){

                System.out.print("A Quien Atacas?: ");
                Integer objetivo = sc.nextInt();

                if (objetivo == robot){
                    System.out.println("El robot no se puede atacar a el mismo");
                    System.out.print("Elige otro robot: ");
                    objetivo = sc.nextInt();
                }
                
                Robot enemigo = arena.get(objetivo);

                robot2.atacar(enemigo);

                if (enemigo.energia <= 0){

                    System.out.println(enemigo.nombre + " ha sido eliminado");
                    chatarra.add(enemigo);
                    arena.remove(enemigo);
                }
                turnos++;
            }

            if (decide == 2){
                System.out.println();
                arena.get(robot).reparar();
                turnos++;
            }

        }

        if (arena.size() == 1){
            System.out.println("El Ganador es " + arena.get(0).nombre);
        }

        System.out.println();
        System.out.println("===CHATARRA===");

        for (int i = 0; i < chatarra.size(); i++){
            
            Robot r = chatarra.get(i);

            System.out.println((i + 1) + " ." + r.nombre);
        } 
            
        sc.close();
    }
}
