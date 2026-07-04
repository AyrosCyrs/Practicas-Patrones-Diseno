/**
 * Clase que prueba WAY SUB
 * @author @Clausyari
 * @author @axlducloux
 * @author @Benjameto
 * @date 2024.03.18
 */
public class Restaurante_WaySub {
    public static void main(String[] args) {
        System.out.println("********************** W A Y   S U B ********************************");
        Baguettes baguette = new Pan1_Integral();
        System.out.println(baguette.darDescripcion() + " Total: $" + baguette.costoFinal());

        Baguettes baguette1 = new Pan2_Blanco();
        baguette1 = new Pollo(baguette1);
        baguette1 = new Pollo(baguette1);
        baguette1 = new Pollo(baguette1);
        baguette1 = new mostaza(baguette1);
        System.out.println(baguette1.darDescripcion() + " Total: $" + baguette1.costoFinal() + ".");

        System.out.println("**********************************************************************");
    }
}