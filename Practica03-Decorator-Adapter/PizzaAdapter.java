/**
 * Clase que implementa el metodo Adapter
 * @author @Clausyari
 * @author @axlducloux
 * @author @Benjameto
 * @date 2024.03.18
 */
public class PizzaAdapter implements Restaurante{
    private Pizzas pizza;

    public PizzaAdapter(Pizzas pizza){
        this.pizza = pizza;
    }

    public String darDescripcion(){
        String instruccion = pizza.darResumen();
        return instruccion;
        
    }

    public double costoFinal(){
        double total = pizza.costoTotal();
        return total;
    }
}