/**
 * Clase que aplica como un ingrediente de masa hacia las pizzas
 * @author @Clausyari
 * @author @axlducloux
 * @author @Benjameto
 * @date 2024.03.18
 */
public class Masa_Gruesa extends Pizza_Ingredientes{
    /**
     * Constructor
     */
    Pizzas pizza;

    /**
     * Clase principal
     * @param pizza
     */
    public Masa_Gruesa(Pizzas pizza){
        this.pizza = pizza;
    }
    
    /*
     * Precio de la masa
     */
    double precio = 90.00;
    
    /**
     * Aqui usamos darResumen para especificar que se agrega masa gruesa y cuesta tanto
     * @return informacion
     */
    public String darResumen(){
        return pizza.darResumen() + " Masa Gruesa " + precio + "\n";
    }

    /**
     * Costo agregado a la pizza
     * @return costo de la pizza mas masa gruesa
     */
    public double costoTotal(){
        return precio + pizza.costoTotal();
    }
}