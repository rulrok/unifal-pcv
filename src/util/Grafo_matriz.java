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
public final class Grafo_matriz implements Grafo {

    @Override
    public double calcCusto(Integer[] v) {
        double custo = 0;
        for (int i = 0; i < v.length - 1; i++) {
            final double distancia = distancia(v[i], v[i + 1]);
            custo += distancia;
        }
        custo += distancia(v[v.length - 1], v[0]);
        return custo;
    }

    double[][] distancias;
    int numeroVertices;
    int col;

    public Grafo_matriz(ArrayList<Point> vertices) {
        numeroVertices = vertices.size();
        col = numeroVertices - 1;
        distancias = new double[numeroVertices][numeroVertices];

        for (int i = 0, j; i < numeroVertices; i++) {
            j = i + 1;
            for (; j < numeroVertices; j++) {
                distancias[i][j] = distanciaEuclidiana(vertices.get(i), vertices.get(j));
            }
        }
    }

    @Override
    public int qtdVertices() {
        return numeroVertices;
    }

    @Override
    public double distancia(int i, int j) {
        if (i == j) {
            return 0;
        }
        if (i > j) {
            int aux = i;
            i = j;
            j = aux;
        }
        return distancias[i][j];
    }

    @Override
    public double distanciaEuclidiana(Point p, Point q) {
        return sqrt(pow(p.x - q.x, 2) + pow(p.y - q.y, 2));
    }
}
