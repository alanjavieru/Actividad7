package actividad7;

import java.util.Scanner;


public class Actividad7 {


    public static void main(String[] args) {

        Animal animal;
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Seleccione una opción");
        System.out.println("(1 - perro) o (2- gato)");
        int opcion = scanner.nextInt();
        
        if (opcion ==1 ){
        animal = new Perro();
        animal.hablar();
        
        }else if(opcion == 2){
        animal = new Gato();
        animal.hablar();
        
        }else{
        animal = new Animal();
            System.out.println("Opción incorrecta");
        }
        
    }
    
}
