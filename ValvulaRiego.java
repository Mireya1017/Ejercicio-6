public class ValvulaRiego extends Dispositivo implements Accionable {
    private boolean estado;

    public ValvulaRiego(int id, String nombre, String fabricante, double consumo) {
        super(id, nombre, fabricante, consumo);
        this.estado = false;
    }

    @Override
    public void accionar() {
        estado = !estado;
        System.out.println(getNombre() + " ahora está " + (estado ? "abierta" : "cerrada"));
    }

    public boolean isEstado() { return estado; }

    @Override
    public String toString() {
        return super.toString() + ", Estado: " + (estado ? "Abierta" : "Cerrada");
    }
}