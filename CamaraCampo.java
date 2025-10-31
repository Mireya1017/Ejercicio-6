public class CamaraCampo extends Dispositivo implements Registrable {
    private String resolucion;

    public CamaraCampo(int id, String nombre, String fabricante, double consumo, String resolucion) {
        super(id, nombre, fabricante, consumo);
        this.resolucion = resolucion;
    }

    @Override
    public void registrar() {
        System.out.println("Capturando imagen con resolución " + resolucion + " en " + getNombre());
    }

    @Override
    public String toString() {
        return super.toString() + ", Resolución: " + resolucion;
    }
}
