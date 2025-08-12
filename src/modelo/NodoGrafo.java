package modelo;

public class NodoGrafo {
    private String nombre;
    private int distancia;
    private NodoListaAristas listaAristas;
    private NodoGrafo siguiente;

    public NodoGrafo(String nombre) {
        this.nombre = nombre;
        this.distancia = Integer.MAX_VALUE;
    }

    public String getNombre() { 
    	return nombre; }
    
    public int getDistancia() { 
    	return distancia; }
    
    public void setDistancia(int distancia) { 
    	this.distancia = distancia; }
    
    public NodoListaAristas getListaAristas() { 
    	return listaAristas; }
    
    public void setListaAristas(NodoListaAristas listaAristas) { 
    	this.listaAristas = listaAristas; }
    
    public NodoGrafo getSiguiente() { 
    	return siguiente; }
    
    public void setSiguiente(NodoGrafo siguiente) { 
    	this.siguiente = siguiente; }
}


