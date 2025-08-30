
package granjadigital;


public class GranjaDigital {

  
    public static void main(String[] args) {
        Gallina g1 = new Gallina();
        Gallina g2 = new Gallina();
        
        g1.idGallina = 1;
        g1.edad = 3;
        g1.huevosPuestos = 0;
        
        g2.idGallina = 2;
        g2.edad = 5;
        g2.huevosPuestos = 0;
        
        
        g1.envejecer();
        g1.ponerHuevo();
        g1.ponerHuevo();
        g1.ponerHuevo();
        g1.ponerHuevo();
        
        
        
        g2.envejecer();
        g2.ponerHuevo();
        g2.ponerHuevo();
        g2.ponerHuevo();
        
        
        
        System.out.println("-------------------\nEstado Anual: ");
        g1.mostrarEstado();
        g2.mostrarEstado();
    }
    
}
