/**
 * Clase que aplica como un ingrediente de masa hacia las pizzas
 * @author @Clausyari
 * @author @axlducloux
 * @author @Benjameto
 * @date 2024.03.18
 */
public class Masa_Delgada extends Pizza_Ingredientes{
    /**
     * Constructor
     */
    Pizzas pizza;

    /**
     * Clase principal
     * @param pizza
     */
    public Masa_Delgada(Pizzas pizza){
        this.pizza = pizza;
    }

    /*
     * Precio de la masa
     */
    double precio = 50.00;
    
    /**
     * Aqui usamos darResumen para especificar que se agrega Masa delgada y cuanto cuesta
     * @return informacion
     */
    public String darResumen(){
        return pizza.darResumen() + " Masa Delgada " + precio + "\n";
    }

    /**
     * Costo agregado a la pizza
     * @return costo de la pizza mas masa delgada
     */
    public double costoTotal(){
        return precio + pizza.costoTotal();
    }
}