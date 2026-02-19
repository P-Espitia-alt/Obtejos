import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);


        //primera forma
        Vehiculo v1 = new Vehiculo();
        v1.setModelo("Mazda");
        v1.setNumMotor("ABC123");
        v1.setSerial("123456789ABC");

        System.out.println(v1.toString());
        //segunda
        Vehiculo v2 = new Vehiculo("Honda", "741852sdfghnm", "369258147*A");
        System.out.println(v2);

        //tercera
        //Scanner teclado = new Scanner(System.in);
        Vehiculo v3 = new Vehiculo();
        System.out.println("Ingrese el modelo del vehiculo");
        v3.setModelo(teclado.next());
        System.out.println("Ingrese el numero de motor del vehiculo");
        v3.setNumMotor(teclado.next());
        System.out.println("Ingrese el serial del vehiculo");
        v3.setSerial(teclado.next());
        System.out.println(v3);


    }
}