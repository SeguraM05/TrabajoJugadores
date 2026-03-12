import java.util.Date;

public class Main {

    public static void main(String[] args) {

        Jugadores j1 = new Jugadores(1,"Messi",10,new Date(),1.70f,67f,"Inter Miami");
        Jugadores j2 = new Jugadores(2,"Ronaldo",7,new Date(),1.87f,80f,"Al Nassr");
        Jugadores j3 = new Jugadores(3,"Neymar",11,new Date(),1.75f,68f,"Al Hilal");

        j1.mostrar();
        j2.mostrar();
        j3.mostrar();

        j1.correr();
        j2.patear(90,"derecha");
        j3.pasar(j1,50);
    }
}