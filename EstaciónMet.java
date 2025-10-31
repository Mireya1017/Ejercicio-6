public class EstacionMet extends Dispositivo implements Medible, Registrable {
    private String variablesMedidas;
    private double ultimaLectura;

    public EstacionMet(int id, String nombre, String fabricante, double consumo, String variablesMedidas, double ultimaLectura) {
        super(id, nombre, fabricante, consumo);
        this.variablesMedidas = variablesMedidas;
        this.ultimaLectura = ultimaLectura;
    }

    @Override
    public double medir() {
        return ultimaLectura;
    }

    @Override
    public void registrar() {
        System.out.println("Registrando datos meteorológicos de " + getNombre() + ": " + ultimaLectura);
    }

    @Override
    public String toString() {
        return super.toString() + ", Variables: " + variablesMedidas + ", Última Lectura: " + ultimaLectura;
    }
}