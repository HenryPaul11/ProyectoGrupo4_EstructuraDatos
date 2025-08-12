package controlador;

import modelo.Grafo;

public class ControladorLogistico {
    private Grafo grafo;

    public ControladorLogistico(Grafo grafo) {
        this.grafo = grafo;
    }

    public void agregarVertice(String nombreCiudad) {
        grafo.agregarVertice(nombreCiudad);
    }

    public void agregarArista(String origen, String destino, int costoEnvio) {
        grafo.agregarArista(origen, destino, costoEnvio);
    }

    public void ejecutarBellmanFord(String ciudadOrigen) {
        grafo.ejecutarBellmanFord(ciudadOrigen);
    }

    public String obtenerResultados() {
        return grafo.obtenerDistanciasComoTexto();
    }
    
    public Grafo getGrafo() {
        return grafo;
    }
}
