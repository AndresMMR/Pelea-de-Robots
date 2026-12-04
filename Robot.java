public class Robot{
    String nombre;
    Integer energia;
    Integer ataque;
    Integer reparación;


    public Robot (String nombre, Integer energia, Integer ataque){
        this.nombre = nombre;
        this.energia = energia;
        this.ataque = ataque;
        this.reparación = 2;
    }

    
    public void atacar (Robot RobotsNuevos) {
        RobotsNuevos.energia -= this.ataque;
        System.out.println(this.nombre + " atacó a " + RobotsNuevos.nombre + " y lo dejó a " + RobotsNuevos.energia + " energia");
    }
    
    public void reparar () {
        if (reparación > 0){
            energia += 20;
            reparación --;
            System.out.println(nombre + " se reparó con +20 de energia, ahora tiene " + energia + " de energia, y le quedan " + reparación + " reparaciones");
        } else {
            System.out.println("Ya no hay reparaciones");
        }
    }

    public void estado(){
        System.out.println("Nombre " + nombre + " | " + "Energia " + energia + " | " + "Ataque " + ataque);
    }
   
}
