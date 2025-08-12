package modelo;

public class Grafo {
    private NodoGrafo inicio;

    public void agregarVertice(String nombreCiudad) {
        if (getVertice(nombreCiudad) != null) return; // Evita duplicados
        NodoGrafo nuevaCiudad = new NodoGrafo(nombreCiudad);
        nuevaCiudad.setSiguiente(inicio);
        inicio = nuevaCiudad;
    }

    public void agregarArista(String ciudadOrigen, String ciudadDestino, int costoEnvio) {
        NodoGrafo origen = getVertice(ciudadOrigen);
        NodoGrafo destino = getVertice(ciudadDestino);

        if (origen != null && destino != null) {
            Arista ruta = new Arista(origen, destino, costoEnvio);
            NodoListaAristas conexion = new NodoListaAristas(ruta);
            conexion.setSiguiente(origen.getListaAristas());
            origen.setListaAristas(conexion);
        }
    }

    public NodoGrafo getVertice(String nombreCiudad) {
        NodoGrafo actual = inicio;
        while (actual != null) {
            if (actual.getNombre().equalsIgnoreCase(nombreCiudad)) return actual;
            actual = actual.getSiguiente();
        }
        return null;
    }

    public void reiniciarDistancias() {
        NodoGrafo actual = inicio;
        while (actual != null) {
            actual.setDistancia(Integer.MAX_VALUE);
            actual = actual.getSiguiente();
        }
    }

    public int contarVertices() {
        int count = 0;
        NodoGrafo actual = inicio;
        while (actual != null) {
            count++;
            actual = actual.getSiguiente();
        }
        return count;
    }

    public void ejecutarBellmanFord(String ciudadOrigen) {
        reiniciarDistancias();
        NodoGrafo origen = getVertice(ciudadOrigen);
        if (origen != null) {
            origen.setDistancia(0);
            int numVertices = contarVertices();
            for (int i = 0; i < numVertices - 1; i++) {
                relajarTodo();
            }
        }
    }

    public void relajarTodo() {
        NodoGrafo actual = inicio;
        while (actual != null) {
            NodoListaAristas rutas = actual.getListaAristas();
            while (rutas != null) {
                Arista a = rutas.getArista();
                int costoActual = actual.getDistancia();
                int nuevoCosto = costoActual + a.getPeso();
                if (costoActual != Integer.MAX_VALUE && nuevoCosto < a.getDestino().getDistancia()) {
                    a.getDestino().setDistancia(nuevoCosto);
                }
                rutas = rutas.getSiguiente();
            }
            actual = actual.getSiguiente();
        }
    }

    public String obtenerDistanciasComoTexto() {
        StringBuilder resultado = new StringBuilder();
        resultado.append("📊 ANÁLISIS DE COSTOS DE ENVÍO\n");
        NodoGrafo actual = inicio;
        while (actual != null) {
            String ciudad = actual.getNombre();
            int costo = actual.getDistancia();
            if (costo == Integer.MAX_VALUE) {
                resultado.append(String.format("❌ %-10s: DESTINO INACCESIBLE\n", ciudad));
            } else if (costo == 0) {
                resultado.append(String.format("🏭 %-10s: CENTRO DE DISTRIBUCIÓN\n", ciudad));
            } else {
                resultado.append(String.format("💰 %-10s: Costo mínimo $%d\n", ciudad, costo));
            }
            actual = actual.getSiguiente();
        }
        return resultado.toString();
    }
    
    public NodoGrafo getInicio() {
        return inicio;
    }
}


