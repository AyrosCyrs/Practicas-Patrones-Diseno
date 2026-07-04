/**
 * Clase que aplica como un ingrediente de queso hacia las pizzas
 * @author @Clausyari
 * @author @axlducloux
 * @author @Benjameto
 * @date 2024.03.18
 */
public class Queso_Manchego extends Pizza_Ingredientes{
    /**
     * Constructor
     */
    Pizzas pizza;

    /**
     * Clase principal
     * @param pizza
     */
    public Queso_Manchego(Pizzas pizza){
        this.pizza = pizza;
    }

    /*
     * Precio del queso
     */
    double precio = 35.00;
    
    /**
     * Aqui usamos darResumen para especificar que se agrega queso y cuanto cuesta
     * @return informacion
     */
    public String darResumen(){
        return pizza.darResumen() + " Queso Manchego " + precio + "\n";
    }


    /**
     * Costo agregado a la pizza
     * @return costo de la pizza mas queso
     */
    public double costoTotal(){
        return precio + pizza.costoTotal();
    }
}