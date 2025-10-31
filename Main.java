public class Main {
    public static void main(String[] args) {
        Controlador controlador = new Controlador();
        controlador.init();
        VistaConsola vista = new VistaConsola(controlador);
        vista.mostrarMenu();
    }
}