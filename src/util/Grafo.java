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
        distancias = new double[numeroVertices * (numeroVertices - 1) / 2];

        for (int i = 0, k, j; i < numeroVertices; i++) {
//            k = col - 1 + (-(i - 1) / 2);
            j = i + 1;
//            System.out.println("Linha " + i);
            for (; j < numeroVertices; j++) {
//                System.out.println((i * col) + j - ((i * i - i) / 2) - i - 1);
//                System.out.println(i * k + j - 1);
                distancias[(i * col) + j - ((i * i - i) / 2) - i - 1] = distanciaEuclidiana(vertices.get(i), vertices.get(j));
            }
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
        return distancias[(i * col) + j - ((i * i - i) / 2) - i - 1];
    }

    private double distanciaEuclidiana(Point p, Point q) {
        return sqrt(pow(p.x - q.x, 2) + pow(p.y - q.y, 2));
    }
}
