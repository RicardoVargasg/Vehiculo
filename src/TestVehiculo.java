public class TestVehiculo {
    public static void main(String[] args) {
        Coche coche = new Coche("Opel","Calibra",1991,2);
        Moto moto = new Moto("Ducatti","Monster +", 2025, 890);

        System.out.println("Informacion del coche: ");
        coche.mostrarInfo();

        System.out.println("\nInformacion de la moto: ");
        moto.mostrarInfo();
    }
}
