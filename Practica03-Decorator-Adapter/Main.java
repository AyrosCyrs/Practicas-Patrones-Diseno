/**
 * Clase Principal que implementa todo
 * @author @Clausyari
 * @author @axlducloux
 * @author @Benjameto
 * @date 2024.03.18
 */
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("********************************** R E S T A U R A N T E ****************************************");
        System.out.println("Pizzas: 1");
        System.out.println("Baguettes: 2");
        System.out.println("Salir: 3");

        System.out.println("Digite su eleccion:");
        int opcion = scanner.nextInt();
        System.out.println("*********************************************************************************************");

        switch (opcion) {
            case 1:
            System.out.println("********************** P I Z Z A S   D O N    C A N G R E J O ********************************");
            System.out.println("*********************************** M E N U **************************************************");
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

            Pizzas pizza3 = new PizzaAmericana();
            pizza3 = new Masa_Gruesa(pizza3);
            pizza3 = new Carne_Jamon(pizza3);
            pizza3 = new Carne_Salchicha(pizza3);
            pizza3 = new Carne_Salchicha(pizza3);
            pizza3 = new Carne_Pollo(pizza3);
            pizza3 = new Queso_Manchego(pizza3);
            pizza3 = new Queso_Cheddar(pizza3);
            pizza3 = new Queso_Manchego(pizza3);
            pizza3 = new Queso_Manchego(pizza3);
            pizza3 = new Queso_Manchego(pizza3);
            System.out.println(pizza3.darResumen() + " Total: $" + pizza3.costoTotal() + "\n");

            Pizzas pizza4 = new PizzaSuprema();
            pizza4 = new Masa_Gruesa(pizza4);
            pizza4 = new Carne_Jamon(pizza4);
            pizza4 = new Carne_Jamon(pizza4);
            pizza4 = new Carne_Jamon(pizza4);
            pizza4 = new Carne_Salchicha(pizza4);
            pizza4 = new Carne_Salchicha(pizza4);
            pizza4 = new Carne_Pollo(pizza4);
            pizza4 = new Carne_Pollo(pizza4);
            pizza4 = new Carne_Pollo(pizza4);
            pizza4 = new Queso_Manchego(pizza4);
            pizza4 = new Queso_Cheddar(pizza4);
            pizza4 = new Queso_Manchego(pizza4);
            pizza4 = new Queso_Manchego(pizza4);
            pizza4 = new Queso_Manchego(pizza4);
            System.out.println(pizza4.darResumen() + " Total: $" + pizza4.costoTotal() + "\n");

            System.out.println("*************************************************************************************");

            System.out.println("Diga que pizza quiere:");
            System.out.println("Pizza Hawaiana: 1");
            System.out.println("Pizza Peperoni: 2");
            System.out.println("Pizza Pastor: 3");
            System.out.println("Pizza Americana: 4");
            System.out.println("Pizza Suprema: 5");
            System.out.println("Salir: 6");
            int numero1 = scanner.nextInt();

            switch (numero1) {
                case 1:
                System.out.println("************************* R E C I B O *********************************************");
                System.out.println(pizza.darResumen() + " Total: $" + pizza.costoTotal() + "\n");
                System.out.println("*************************** G R A C I A S <3 *******************************************");
                    break;

                case 2:
                System.out.println("************************* R E C I B O *********************************************");
                System.out.println(pizza1.darResumen() + " Total: $" + pizza1.costoTotal() + "\n");
                System.out.println("*************************** G R A C I A S <3 *******************************************");
                    break;
            
                case 3:
                System.out.println("************************* R E C I B O *********************************************");
                System.out.println(pizza2.darResumen() + " Total: $" + pizza2.costoTotal() + "\n");
                System.out.println("*************************** G R A C I A S <3 *******************************************");
                    break;

                case 4:
                System.out.println("************************* R E C I B O *********************************************");
                System.out.println(pizza3.darResumen() + " Total: $" + pizza3.costoTotal() + "\n");
                System.out.println("*************************** G R A C I A S <3 *******************************************");
                    break;

                case 5:
                System.out.println("************************* R E C I B O *********************************************");
                System.out.println(pizza4.darResumen() + " Total: $" + pizza4.costoTotal() + "\n");
                System.out.println("*************************** G R A C I A S <3 *******************************************");
                    break;
                case 6:
                System.out.println("Adios!");
                break;

            }
            break;
        
            case 2:
            System.out.println("******************************* W A Y   S U B ************************************");
            System.out.println("Que tipo de pan quieres");
            System.out.println("Pan Integral: 1");
            System.out.println("Pan Blanco: 2");
            System.out.println("Pan Italiano: 3");
            System.out.println("Salir: 4");
            int numero2 = scanner.nextInt();

            switch (numero2) {
                case 1:
                Baguettes baguette1 = new Pan1_Integral();
                int op = 0;
                do {
                    //Baguettes baguette1 = new Pan1_Integral();
                    System.out.println("Que ingredientes quieres?");
                    System.out.println("Pollo: 1");
                    System.out.println("Peperoni: 2");
                    System.out.println("Jamon: 3");
                    System.out.println("Lechuga: 4");
                    System.out.println("Jitomate: 5");
                    System.out.println("Cebolla: 6");
                    System.out.println("Mostaza: 7");
                    System.out.println("Catsup: 8");
                    System.out.println("Mayonesa: 9");
                    System.out.println("Terminar: 10");
                    op = scanner.nextInt();
                    switch (op) {
                        case 1:
                        baguette1 = new Pollo(baguette1);
                            break;
                        case 2:
                        baguette1 = new peperoni(baguette1);
                            break;
                        case 3:
                        baguette1 = new Jamon(baguette1);
                            break;
                        case 4:
                        baguette1 = new lechuga(baguette1);
                            break;
                        case 5:
                        baguette1 = new jitomate(baguette1);
                            break;
                        case 6:
                        baguette1 = new cebolla(baguette1);
                            break;
                        case 7:
                        baguette1 = new mostaza(baguette1);
                            break;
                        case 8:
                        baguette1 = new catsup(baguette1);
                            break;
                        case 9:
                        baguette1 = new mayonesa(baguette1);
                            break;    
                        case 10:
                            break;
                    }
                } while (op!=10);
                System.out.println("************************* R E C I B O *********************************************");
                System.out.println(baguette1.darDescripcion() + " Total: $" + baguette1.costoFinal() + ".");
                System.out.println("*************************** G R A C I A S <3 *******************************************");
                break;

                case 2:
                Baguettes baguette2 = new Pan2_Blanco();
                int op2 = 0;
                do {
                    System.out.println("Que ingredientes quieres?");
                    System.out.println("Pollo: 1");
                    System.out.println("Peperoni: 2");
                    System.out.println("Jamon: 3");
                    System.out.println("Lechuga: 4");
                    System.out.println("Jitomate: 5");
                    System.out.println("Cebolla: 6");
                    System.out.println("Mostaza: 7");
                    System.out.println("Catsup: 8");
                    System.out.println("Mayonesa: 9");
                    System.out.println("Terminar: 10");
                    op2 = scanner.nextInt();
                    switch (op2) {
                        case 1:
                        baguette2 = new Pollo(baguette2);
                            break;
                        case 2:
                        baguette2 = new peperoni(baguette2);
                            break;
                        case 3:
                        baguette2 = new Jamon(baguette2);
                            break;
                        case 4:
                        baguette2 = new lechuga(baguette2);
                            break;
                        case 5:
                        baguette2 = new jitomate(baguette2);
                            break;
                        case 6:
                        baguette2 = new cebolla(baguette2);
                            break;
                        case 7:
                        baguette2 = new mostaza(baguette2);
                            break;
                        case 8:
                        baguette2 = new catsup(baguette2);
                            break;
                        case 9:
                        baguette2 = new mayonesa(baguette2);
                            break;    
                        case 10:
                            break;
                    }
                } while (op2!=10);
                System.out.println("************************* R E C I B O *********************************************");
                System.out.println(baguette2.darDescripcion() + " Total: $" + baguette2.costoFinal() + ".");
                System.out.println("*************************** G R A C I A S <3 *******************************************");
                    break;

                case 3:
                Baguettes baguette3 = new Pan3_Italiano();
                int op3 = 0;
                do {
                    //Baguettes baguette1 = new Pan1_Integral();
                    System.out.println("Que ingredientes quieres?");
                    System.out.println("Pollo: 1");
                    System.out.println("Peperoni: 2");
                    System.out.println("Jamon: 3");
                    System.out.println("Lechuga: 4");
                    System.out.println("Jitomate: 5");
                    System.out.println("Cebolla: 6");
                    System.out.println("Mostaza: 7");
                    System.out.println("Catsup: 8");
                    System.out.println("Mayonesa: 9");
                    System.out.println("Terminar: 10");
                    op3 = scanner.nextInt();
                    switch (op3) {
                        case 1:
                        baguette3 = new Pollo(baguette3);
                            break;
                        case 2:
                        baguette3 = new peperoni(baguette3);
                            break;
                        case 3:
                        baguette3 = new Jamon(baguette3);
                            break;
                        case 4:
                        baguette3 = new lechuga(baguette3);
                            break;
                        case 5:
                        baguette3 = new jitomate(baguette3);
                            break;
                        case 6:
                        baguette3 = new cebolla(baguette3);
                            break;
                        case 7:
                        baguette3 = new mostaza(baguette3);
                            break;
                        case 8:
                        baguette3 = new catsup(baguette3);
                            break;
                        case 9:
                        baguette3 = new mayonesa(baguette3);
                            break;    
                        case 10:
                            break;
                    }
                } while (op3!=10);
                System.out.println("************************* R E C I B O *********************************************");
                System.out.println(baguette3.darDescripcion() + " Total: $" + baguette3.costoFinal() + ".");
                System.out.println("*************************** G R A C I A S <3 *******************************************");
                
                break;

                case 4:
                System.out.println("Adios!");
                break;
            }
            break;

            case 3:
            System.out.println("Adios!");
            break;
        }

    }

}