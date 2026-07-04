/**
 * Clase que aplica como un ingrediente hacia las baguettes
 * @author @Clausyari
 * @author @axlducloux
 * @author @Benjameto
 * @date 2024.03.18
 */
public class Pollo extends Baguettes_Aditamentos{
    /**
     * Constructor
     */
    Baguettes baguette;

    /**
     * Clase principal
     * @param baguette
     */
    public Pollo(Baguettes baguette){
        this.baguette = baguette;
    }

    /**
     * Precio del ingrediente
     */
    double precio = 15.50;
    
    /**
     * Informacion
     * @return nombre del ingrediente y su precio
     */
    public String darDescripcion(){
        return baguette.darDescripcion() + " pollo " + precio + "\n";
    }

    /**
     * Costo agregado a la baguette
     * @return Precio de la baguette mas el precio del ingrediente
     */
    public double costoFinal(){
        return precio + baguette.costoFinal();
    }
}