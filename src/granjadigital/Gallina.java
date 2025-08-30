
package granjadigital;


public class Gallina {
    int idGallina;
    int edad;
    int huevosPuestos;
    

    public void ponerHuevo() {
        huevosPuestos ++;
        System.out.println("La gallina " + idGallina + ", puso un huevo.");
    }
            
     public void envejecer () {
         edad ++;
         System.out.println("La gallina " + idGallina + ", cumplio un anio mas, ahora tiene " + edad + " anios.");
        
     }
     
     public void mostrarEstado() {
         System.out.println("ID_Gallina: " + idGallina + "\nEdad: " + edad + "\nHuevos puestos: " + huevosPuestos + "\n-------------------");
         
     }
}
