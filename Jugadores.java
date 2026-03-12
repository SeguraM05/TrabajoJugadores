import java.util.Date;

public class Jugadores {

    int id;
    String name;
    int dorsal;
    Date nacimiento;
    float altura;
    float peso;
    String equipo;

    public Jugadores(int id, String name, int dorsal, Date nacimiento, float altura, float peso, String equipo){
        this.id = id;
        this.name = name;
        this.dorsal = dorsal;
        this.nacimiento = nacimiento;
        this.altura = altura;
        this.peso = peso;
        this.equipo = equipo;
    }

    public void correr(){
        System.out.println(name + " está corriendo");
    }

    public boolean patear(float potencia, String direccion){
        System.out.println(name + " pateó con potencia " + potencia + " hacia " + direccion);
        return true;
    }

    public boolean pasar(Jugadores receptor, float fuerza){
        System.out.println(name + " pasó el balón a " + receptor.name + " con fuerza " + fuerza);
        return true;
    }

    public void mostrar(){
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + name);
        System.out.println("Dorsal: " + dorsal);
        System.out.println("Equipo: " + equipo);
        System.out.println("--------------------");
    }
}