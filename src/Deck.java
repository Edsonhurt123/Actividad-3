import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Deck {
    // almacena todas las cartas en un ArrayList
    private List<Card> cartas;

    //inicializa el deck creando las 52 cartas
    public Deck(){
        cartas = new ArrayList<>();
        InicioDeck();
    }

    // Método para inicializar y llena el ArrayList con las 52 cartas de la baraja de póker
    private void InicioDeck() {
        String[] palos = {"Tréboles", "Corazones", "Picas", "Diamantes"};
        String[] valores = {"2","3","4","5","6","7","8","9","10","A","J","Q","K"};
    
         // Recorre cada palo 
    for (String palo : palos){
        // Determina el color según el palo
        String color = (palo.equals("Corazones") || palo.equals("Diamantes")) ? "Rojo" : "Negro";
        // Recorre cada valor (13 por palo)
        for (String valor : valores){
            // Crea una nueva carta y la añade al deck
            cartas.add(new Card(palo, color, valor));
        }   
    }
 }

    // Método para barajar las cartas en orden aleatorio
    public void shuffle() {
        Collections.shuffle(cartas);
          System.out.println("Se mezcló el Deck");
    }

    
    //Metodo que muestra y elimina la primera carta del deck
    public void head(){
        if(cartas.isEmpty()) {
                  System.out.println("El deck está vacío.");
            return;
        }
        Card carta = cartas.remove(0); // Quita la primera carta
        System.out.println(carta);
        System.out.println("Quedan " + cartas.size() + " cartas en deck.");
    }
 

     // Metodo que selecciona y elimina una carta aleatoria del deck
    public void pick() {
        if (cartas.isEmpty()) {
            System.out.println("El deck está vacío.");
            return;
        }
        Random random = new Random();
        int index = random.nextInt(cartas.size()); // Índice aleatorio
        Card carta = cartas.remove(index);
        System.out.println(carta);
        System.out.println("Quedan " + cartas.size() + " cartas en deck.");
    }

    //Metodo que reparte una mano de 5 cartas las quita del deck y las muestra
    public void hand() {
        if (cartas.size() < 5) {
            System.out.println("No hay suficientes cartas para una mano.");
            return;
        }
        for (int i = 0; i < 5; i++) {
            Card carta = cartas.remove(0);
            System.out.println(carta);
        }
        System.out.println("Quedan " + cartas.size() + " cartas en deck.");
    }


} 
