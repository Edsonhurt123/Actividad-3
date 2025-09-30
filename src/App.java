public class App {
    public static void main(String[] args) throws Exception {
          // Crear un nuevo deck
        Deck deck = new Deck();

        // Mezclar el deck
        deck.shuffle();

        // Mostrar la primera carta y removerla
        deck.head();

         // Sacar una carta aleatoria y removerla
        deck.pick();

        //Sacar 5 cartas
        deck.hand();
    }
}
