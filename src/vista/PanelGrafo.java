package vista;

import modelo.*;
import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class PanelGrafo extends JPanel {
    private Grafo grafo;
    private HashMap<NodoGrafo, Point> posiciones; // Guarda posición de cada nodo
    private NodoGrafo origen; // Nodo origen (centro distribución)

    public PanelGrafo(Grafo grafo) {
        this.grafo = grafo;
        this.posiciones = new HashMap<>();
        this.origen = null;
        setPreferredSize(new Dimension(600, 400));
        setBackground(Color.WHITE);
    }

    public void setOrigen(NodoGrafo origen) {
        this.origen = origen;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (grafo == null) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Calcular posiciones (alineados horizontalmente)
        calcularPosiciones();

        // Dibujar aristas primero para que queden detrás
        NodoGrafo nodoActual = grafo.getInicio();
        while (nodoActual != null) {
            Point pOrigen = posiciones.get(nodoActual);
            NodoListaAristas aristas = nodoActual.getListaAristas();
            while (aristas != null) {
                Arista arista = aristas.getArista();
                NodoGrafo destino = arista.getDestino();
                Point pDestino = posiciones.get(destino);

                // Dibujar línea con flecha y peso
                dibujarArista(g2, pOrigen, pDestino, arista.getPeso());

                aristas = aristas.getSiguiente();
            }
            nodoActual = nodoActual.getSiguiente();
        }

        // Dibujar nodos encima
        nodoActual = grafo.getInicio();
        while (nodoActual != null) {
            Point p = posiciones.get(nodoActual);
            boolean esOrigen = (origen != null && nodoActual == origen);
            dibujarNodo(g2, p, nodoActual.getNombre(), esOrigen);
            nodoActual = nodoActual.getSiguiente();
        }
    }

    private void calcularPosiciones() {
        posiciones.clear();
        int margin = 60;
        int spacing = 120;

        NodoGrafo actual = grafo.getInicio();
        int x = margin;
        int y = getHeight() / 2;

        while (actual != null) {
            posiciones.put(actual, new Point(x, y));
            x += spacing;
            actual = actual.getSiguiente();
        }
    }

    private void dibujarNodo(Graphics2D g2, Point p, String nombre, boolean esOrigen) {
        int radio = 30;
        int x = p.x - radio;
        int y = p.y - radio;

        // Color distinto para origen
        if (esOrigen) {
            g2.setColor(new Color(135, 206, 250)); // celeste
        } else {
            g2.setColor(new Color(255, 228, 196)); // beige
        }
        g2.fillOval(x, y, radio * 2, radio * 2);

        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2));
        g2.drawOval(x, y, radio * 2, radio * 2);

        // Nombre de la ciudad centrado
        FontMetrics fm = g2.getFontMetrics();
        int anchoTexto = fm.stringWidth(nombre);
        int altoTexto = fm.getAscent();
        g2.drawString(nombre, p.x - anchoTexto / 2, p.y + altoTexto / 2);
    }

    private void dibujarArista(Graphics2D g2, Point origen, Point destino, int peso) {
        g2.setColor(Color.DARK_GRAY);
        g2.setStroke(new BasicStroke(2));
        g2.drawLine(origen.x, origen.y, destino.x, destino.y);

        // Dibujar peso (costo) cerca de la mitad de la línea
        int xm = (origen.x + destino.x) / 2;
        int ym = (origen.y + destino.y) / 2;

        String textoPeso = (peso >= 0 ? "+" : "") + peso;
        g2.setColor(Color.BLUE);
        g2.drawString(textoPeso, xm, ym - 5);

        // Opcional: flecha simple en el destino
        drawArrowHead(g2, origen, destino);
    }

    private void drawArrowHead(Graphics2D g2, Point tip, Point tail) {
        double phi = Math.toRadians(40);
        int barb = 15;

        double dy = tip.y - tail.y;
        double dx = tip.x - tail.x;
        double theta = Math.atan2(dy, dx);

        double x, y;
        for (int j = 0; j < 2; j++) {
            double rho = theta + (j == 0 ? phi : -phi);
            x = tip.x - barb * Math.cos(rho);
            y = tip.y - barb * Math.sin(rho);
            g2.drawLine(tip.x, tip.y, (int) x, (int) y);
        }
    }
}

