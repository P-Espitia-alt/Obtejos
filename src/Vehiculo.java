public class Vehiculo {
    private String modelo;
    private String numMotor;
    private String serial;

    public Vehiculo() {
    }

    public Vehiculo(String modelo, String numMotor, String serial) {
        this.modelo = modelo;
        this.numMotor = numMotor;
        this.serial = serial;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getNumMotor() {
        return numMotor;
    }

    public void setNumMotor(String numMotor) {
        this.numMotor = numMotor;
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "modelo='" + modelo + '\'' +
                ", numMotor='" + numMotor + '\'' +
                ", serial='" + serial + '\'' +
                '}';
    }

    public void arrancar(){
        System.out.println("Arrancando...");
    }



}
