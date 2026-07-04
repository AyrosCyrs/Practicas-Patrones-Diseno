/**
 * Clase que aplica como un ingrediente de carne hacia las pizzas
 * @author @Clausyari
 * @author @axlducloux
 * @author @Benjameto
 * @date 2024.03.18
 */
public class Carne_Pollo extends Pizza_Ingredientes{
    /**
     * Constructor
     */
    Pizzas pizza;

    /**
     * Clase principal
     * @param pizza
     */
    public Carne_Pollo(Pizzas pizza){
        this.pizza = pizza;
    }

    /*
     * Precio de la carne
     */
    double precio = 60.00;
    
    /**
     * Aqui usamos darResumen para especificar que se agrega Pollo y cuesta tanto
     * @return informacion
     */
    public String darResumen(){
        return pizza.darResumen() + " Pollo " + precio + "\n";
    }

    /**
     * Costo agregado a la pizza
     * @return costo de la pizza mas Pollo
     */
    public double costoTotal(){
        return precio + pizza.costoTotal();
    }
}