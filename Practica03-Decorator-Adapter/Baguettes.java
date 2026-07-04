/**
 * Clase abstracta que es constructora de todas las baguettes
 * @author @Clausyari
 * @author @axlducloux
 * @author @Benjameto
 * @date 2024.03.18
 */
public abstract class Baguettes implements Restaurante{
    /**
     * Default
     */
    String descripcion = "Ricas Baguettes!";

    /**
     * 
     * @override
     */
    public String darDescripcion(){
        return descripcion;
    }

    /**
     * 
     * @override
     */
    public abstract double costoFinal();
}