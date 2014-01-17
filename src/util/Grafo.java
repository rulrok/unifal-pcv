/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

import java.awt.Point;
import java.util.ArrayList;
import static java.lang.Math.*;

/**
 *
 * @author reuel
 */
public class Grafo {

    double[] distancias;
    int numeroVertices;
    int col;

    public Grafo(ArrayList<Point> vertices) {
        numeroVertices = vertices.size();
        col = numeroVertices - 1;
        distancias = new double[34];
        int k = 0;
        for (int i = 0, j; i < col; i++) {
            j = i + 1;
            for (; j < numeroVertices; j++) {
                distancias[(i) * (col) + (j - 1) ] = distanciaEuclidiana(vertices.get(i), vertices.get(j));
            }
            k++;
        }
    }

    public int qtdVertices() {
        return numeroVertices;
    }

    public double distancia(int i, int j) {
        if (i == j) {
            return 0;
        }
        if (i > j) {
            int aux = i;
            i = j;
            j = aux;
        }
        return distancias[(i) * col + (j - 1)];
    }

    private double distanciaEuclidiana(Point p, Point q) {
        return sqrt(pow(p.x - q.x, 2) + pow(p.y - q.y, 2));
    }
}
