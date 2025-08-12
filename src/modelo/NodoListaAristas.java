package modelo;

public class NodoListaAristas {
    private Arista arista;
    private NodoListaAristas siguiente;

    public NodoListaAristas(Arista arista) {
        this.arista = arista;
    }

    public Arista getArista() { 
    	return arista; }
    
    public NodoListaAristas getSiguiente() { 
    	return siguiente; }
    
    public void setSiguiente(NodoListaAristas siguiente) { 
    	
    	this.siguiente = siguiente; }
}
