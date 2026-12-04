public class Robot{
    String nombre;
    Integer energia;
    Integer ataque;
    Integer reparación;


    public Robot (String nombre, Integer energia, Integer ataque){
        this.nombre = nombre;
        this.energia = energia;
        this.ataque = ataque;
    }

    public Robot(Integer reparación){
        this.reparación = 2;
    }
    
    public void atacar (Robot RobotsNuevos) {
        RobotsNuevos.energia -= this.ataque;
    }
    
    public void reparar (Robot RobotsNuevos) {
        RobotsNuevos.energia += 20;
        this.reparación -= 1;
    }
   
}
