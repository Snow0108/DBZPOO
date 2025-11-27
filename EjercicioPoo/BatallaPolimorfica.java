public class BatallaPolimorfica {
    public static void main(String[] args) {
    
        Personaje[] luchadores = {
            new Heroe("Goku", 30, 50),
            new Villano("Bills", 25, 120),
            new Saiyajin("Roshi", 35, 150),  
            new Heroe("Vegeta", 40, 150),
            new Villano("Jiren", 20, 110)
        };

        System.out.println("  ¡Comienza la batalla polimórfica! \n");

        // Cada personaje ataca al siguiente
        for (int i = 0; i < luchadores.length - 1; i++) {
            Personaje atacante = luchadores[i];
            Personaje enemigo = luchadores[i + 1];

            System.out.println("Turno " + (i + 1) + ":");
            atacante.mostrarEstado();
            atacante.atacar(enemigo);
            enemigo.mostrarEstado();
            System.out.println("--------------------------");
        }

        System.out.println("\n ¡Fin de la batalla!");
        
        // Mostrar estado final de todos
        System.out.println("\n Estado final de todos los luchadores:");
        for (Personaje p : luchadores) {
            p.mostrarEstado();
        }
    }
}