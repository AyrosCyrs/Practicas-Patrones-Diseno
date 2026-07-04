/**
 * Clase abstracta que es constructor de las pizzas
 * @author @Clausyari
 * @author @axlducloux
 * @author @Benjameto
 * @date 2024.03.18
 */
public abstract class Pizzas{
    String resumen = "Ricas Pizzas!";

    /**
     * @override
     */
    public String darResumen(){
        return resumen;
    }

    /**
     * @override
     */
    public abstract double costoTotal();

}
