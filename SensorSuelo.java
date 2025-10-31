public class SensorSuelo extends Dispositivo implements Medible, Registrable {
    private String tipoMedicion;
    private double valorActual;

    public SensorSuelo(int id, String nombre, String fabricante, double consumo, String tipoMedicion, double valorActual) {
        super(id, nombre, fabricante, consumo);
        this.tipoMedicion = tipoMedicion;
        this.valorActual = valorActual;
    }

    @Override
    public double medir() {
        return valorActual;
    }

    @Override
    public void registrar() {
        System.out.println("Registrando lectura de " + getNombre() + ": " + valorActual);
    }

    public String getTipoMedicion() { return tipoMedicion; }
    public void setTipoMedicion(String tipoMedicion) { this.tipoMedicion = tipoMedicion; }

    public double getValorActual() { return valorActual; }
    public void setValorActual(double valorActual) { this.valorActual = valorActual; }

    @Override
    public String toString() {
        return super.toString() + ", Tipo Medición: " + tipoMedicion + ", Valor Actual: " + valorActual;
    }
}
