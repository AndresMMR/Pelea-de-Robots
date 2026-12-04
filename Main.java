import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        ArrayList<Robot> RobotsNuevos = new ArrayList<>();
        
        System.out.print("Cuantos Robots desea crear?: ");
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

            RobotsNuevos.add(r);

        }

        System.out.print("ROBOTS CREADOS");
        System.out.println();

        for (int i = 0; i <= RobotsNuevos.size(); i++){
            
            Robot R = RobotsNuevos.get(i);

            System.out.println("Posicion: " + i);
            System.out.println("Nombre: " + R.nombre);
            System.out.println("Energia: " + R.energia);
            System.out.println("Ataque: " + R.ataque);
            System.out.println();
        }
        
        sc.close();
    }
}
