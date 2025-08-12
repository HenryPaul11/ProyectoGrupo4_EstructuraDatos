package modelo;

public class Arista {
    private NodoGrafo origen; // Ciudad de partida
    private NodoGrafo destino; // Ciudad de llegada  
    private int peso; // Costo de envío (puede ser negativo)

    public Arista(NodoGrafo origen, NodoGrafo destino, int peso) {
        this.origen = origen;
        this.destino = destino;
        this.peso = peso;
    }

    public NodoGrafo getOrigen() { 
    	return origen; }
    
    public NodoGrafo getDestino() { 
    	return destino; }
    
    public int getPeso() { 
    	return peso; }
}
