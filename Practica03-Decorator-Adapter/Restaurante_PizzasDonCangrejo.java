/**
 * Clase que prueba Pizzas de Don Cangrejo
 * @author @Clausyari
 * @author @axlducloux
 * @author @Benjameto
 * @date 2024.03.18
 */
public class Restaurante_PizzasDonCangrejo {
    public static void main(String[] args) {
        System.out.println("********************** W A Y   S U B ********************************");
        System.out.println("********************** M E N U ********************************");
        Pizzas pizza = new Pizza_Hawaiana();
        pizza = new Masa_Delgada(pizza);
        pizza = new Carne_Jamon(pizza);
        pizza = new Carne_Salchicha(pizza);
        pizza = new Queso_Manchego(pizza);
        pizza = new Queso_Manchego(pizza);
        pizza = new Queso_Manchego(pizza);
        System.out.println(pizza.darResumen() + " Total: $" + pizza.costoTotal() + "\n");

        Pizzas pizza1 = new PizzaPeperoni();
        pizza1 = new Masa_Gruesa(pizza1);
        pizza1 = new Carne_Salchicha(pizza1);
        pizza1 = new Queso_Cheddar(pizza1);
        pizza1 = new Queso_Cheddar(pizza1);
        pizza1 = new Carne_Salchicha(pizza1);
        pizza1 = new Carne_Jamon(pizza1);
        System.out.println(pizza1.darResumen() + " Total: $" + pizza1.costoTotal() + "\n");

        Pizzas pizza2 = new PizzaPastor();
        pizza2 = new Masa_Delgada(pizza2);
        pizza2 = new Carne_Jamon(pizza2);
        pizza2 = new Carne_Salchicha(pizza2);
        pizza2 = new Carne_Salchicha(pizza2);
        pizza2 = new Carne_Pollo(pizza2);
        pizza2 = new Queso_Manchego(pizza2);
        pizza2 = new Queso_Cheddar(pizza2);
        pizza2 = new Queso_Manchego(pizza2);
        System.out.println(pizza2.darResumen() + " Total: $" + pizza2.costoTotal() + "\n");

        System.out.println("**********************************************************************");
    }
}
