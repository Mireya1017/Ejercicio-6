public class Dron extends Dispositivo implements Medible, Accionable, Registrable {
    private double autonomia;
    private String modo;

    public Dron(int id, String nombre, String fabricante, double consumo, double autonomia, String modo) {
        super(id, nombre, fabricante, consumo);
        this.autonomia = autonomia;
        this.modo = modo;
    }

    @Override
    public double medir() {
        return Math.random() * 100; // Simula medición ambiental
    }

    @Override
    public void accionar() {
        System.out.println(getNombre() + " ejecutando acción: " + modo);
    }

    @Override
    public void registrar() {
        System.out.println("Registrando actividad del dron " + getNombre() + " en modo " + modo);
    }

    @Override
    public String toString() {
        return super.toString() + ", Autonomía: " + autonomia + " min, Modo: " + modo;
    }
}