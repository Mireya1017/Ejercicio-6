public abstract class Dispositivo implements Comparable<Dispositivo> {
    private int id;
    private String nombre;
    private String fabricante;
    private double consumo;

    public Dispositivo(int id, String nombre, String fabricante, double consumo) {
        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumo = consumo;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getFabricante() { return fabricante; }
    public double getConsumo() { return consumo; }

    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }
    public void setConsumo(double consumo) { this.consumo = consumo; }

    @Override
    public String toString() {
        return "ID: " + id + ", Nombre: " + nombre + ", Fabricante: " + fabricante + ", Consumo: " + consumo + "W";
    }

    @Override
    public int compareTo(Dispositivo otro) {
        return Double.compare(this.consumo, otro.consumo);
    }
}