/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

import java.awt.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author rulrok
 */
public class Leitor {

    File arquivo;

    public Leitor(File origem) {
        arquivo = origem;
    }

    public ArrayList<Point> obterPontos() throws FileNotFoundException {

        ArrayList<Point> pontos = new ArrayList<Point>();

        Scanner leitor = new Scanner(arquivo);
        Point p = new Point();
        while (leitor.hasNextLine()) {
            String linha = leitor.nextLine();
            if (linha.startsWith("#")) {
                continue;
            }
            String[] valores = linha.split(" ");

            p.x = Integer.parseInt(valores[0]);
            p.y = Integer.parseInt(valores[1]);
            pontos.add(p);
            p = new Point();
        }
        return pontos;
    }
}
