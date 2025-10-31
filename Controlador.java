import java.util.*;

public class Controlador {
    private List<Dispositivo> catalogo;

    public Controlador() {
        catalogo = new ArrayList<>();
    }

    public void init() {
        // Crear 10 dispositivos diferentes
        catalogo.add(new SensorSuelo(1,"Sensor H1","AgroTech",10,"Humedad",45.0));
        catalogo.add(new SensorSuelo(2,"Sensor T1","AgroTech",12,"Temperatura",22.0));
        catalogo.add(new EstacionMet(3,"Estacion M1","MeteoCorp",20,"Temperatura, Humedad",25.0));
        catalogo.add(new EstacionMet(4,"Estacion M2","MeteoCorp",18,"Viento, Lluvia",5.0));
        catalogo.add(new Dron(5,"Dron Riego 1","DronTech",50,30,"Riego"));
        catalogo.add(new Dron(6,"Dron Foto 1","DronTech",55,25,"Fotografía"));
        catalogo.add(new ValvulaRiego(7,"Valvula V1","ValveCorp",5));
        catalogo.add(new ValvulaRiego(8,"Valvula V2","ValveCorp",6));
        catalogo.add(new CamaraCampo(9,"Camara C1","CamTech",8,"1080p"));
        catalogo.add(new CamaraCampo(10,"Camara C2","CamTech",10,"4K"));
    }

    public List<Dispositivo> listar() {
        return catalogo;
    }

    public Dispositivo buscarPorId(int id) {
        for(Dispositivo d : catalogo) {
            if(d.getId() == id) return d;
        }
        return null;
    }

    public List<Dispositivo> buscarPorNombre(String nombre) {
        List<Dispositivo> encontrados = new ArrayList<>();
        for(Dispositivo d : catalogo) {
            if(d.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                encontrados.add(d);
            }
        }
        return encontrados;
    }

    public void ordenarPorConsumo() {
        Collections.sort(catalogo);
    }

    public void agregar(Dispositivo d) {
        catalogo.add(d);
    }
}
