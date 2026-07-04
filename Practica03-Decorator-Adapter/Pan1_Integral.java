/**
 * Clase que aplica como un ingrediente de pan hacia las baguettes
 * @author @Clausyari
 * @author @axlducloux
 * @author @Benjameto
 * @date 2024.03.18
 */
public class Pan1_Integral extends Baguettes{

    /*
     * Precio del pan
     */
    double precio = 50.00;

    /**
     * Aqui especificamos que se agrega Pan y cuanto cuesta
     * @return informacion
     */
    public Pan1_Integral(){
        descripcion = "Pan Integral: " + precio + "\n";
    }

    /**
     * Costo agregado a la baguette
     * @return costo de la pizza mas Pan
     */
    public double costoFinal(){
        return precio;
    }
}