
import java.util.Random;


public class Main {

    
    public static void main(String[] args) {
        String[] ciudades = {"Quito", "Loja"}; 
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int numSemanas = 3; 
        
        float[][][] temperaturas = new float[ciudades.length][dias.length][numSemanas]; //Declaramos una matriz con tamaño de la lista de ciudades, dias de la semana y numero de semanas teniendo asi un arreglo tridimensional
        
        
        Random rand = new Random(); //Para generar numeros aleatorios y evitar llenar tantos datos a mano
        //Recorremos con bucles anidados
        for (int i = 0; i < ciudades.length; i++) { //bucle para ciudades
            for (int j = 0; j < dias.length; j++) { //bucle para dias
                for (int k = 0; k < numSemanas; k++) { //bucle para cantidad semanas
                    temperaturas[i][j][k] = 20 + rand.nextFloat() * 10; //rand.nextFloat genera un numero aleatorio entre 0 y 1, si multiplico por 10 estará entre 0 y 10 y sumando 20 tenemos un numero aleatorio entre 20+0 y 20+10
                }
            }
        }
        
        for (int i = 0; i < ciudades.length; i++) {
            System.out.println("Ciudad: " + ciudades[i]);

            for (int k = 0; k < numSemanas; k++) {
                float suma = 0;
                for (int j = 0; j < dias.length; j++) {
                    suma += temperaturas[i][j][k];
                }

                float promedio = suma / dias.length;
                System.out.println("Semana " + (k + 1) + ": Promedio = " + promedio);
            }
        }
    }
    
}
