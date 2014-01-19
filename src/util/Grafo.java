/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

import java.awt.Point;

/**
 *
 * @author reuel
 */
public interface Grafo {

    public double calcCusto(Integer[] v);
    
    public int qtdVertices();

    public double distancia(int i, int j);

    public double distanciaEuclidiana(Point p, Point q);
}
