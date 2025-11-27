class Saiyajin extends Heroe {
 public Saiyajin(String nombre, int poder, int vida) {
 super(nombre, poder, vida);
}

@Override
public void atacar(Personaje enemigo) {
 System.out.println(nombre + " lanza un KAIOKEN X3 ");
        
       
enemigo.vida -= poder * 3;
if (enemigo.vida < 0) enemigo.vida = 0;
        
       
this.vida -= 15;
if (this.vida < 0) this.vida = 0;
        
System.out.println(  nombre + " pierde 15 puntos de vida por usar su ataque especial");
}
}