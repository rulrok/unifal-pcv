/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pcv_tentativaerro;

import java.awt.FileDialog;
import java.awt.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import javax.swing.JFileChooser;
import util.Grafo;
import util.Permutation;

/**
 *
 * @author reuel
 */
public class PCV_tentativaErro {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
//        JFileChooser fc = new JFileChooser();
//        fc.setDialogTitle("Arquivo de pontos do grafo");
//        fc.setFileSelectionMode(JFileChooser.FILES_ONLY);
//        fc.setMultiSelectionEnabled(false);
//        fc.showOpenDialog(null);
//
//        File dadosGrafo = fc.getSelectedFile();
        File dadosGrafo = new File("/home/rulrok/grafo.txt");
        ArrayList<Point> pontos = new ArrayList<Point>();
        if (dadosGrafo != null) {
            Scanner leitor = new Scanner(dadosGrafo);
            Point p = new Point();
            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                if (linha.startsWith("#")){
                    continue;
                }
                String[] valores = linha.split(" ");

                p.x = Integer.parseInt(valores[0]);
                p.y = Integer.parseInt(valores[1]);
                pontos.add(p);
                p = new Point();
            }

            Grafo g = new Grafo(pontos);

            int[] rota = new int[g.qtdVertices()];

            for (int i = 0; i < rota.length; i++) {
                rota[i] = i;

            }
            Permutation perm = new Permutation(rota);
            int[] menorRota = new int[0];
            double menorCusto = Integer.MAX_VALUE;
            double custoEncontrado = Integer.MAX_VALUE;
            while (rota[0] == 0) {
                rota = perm.getNext();
                custoEncontrado = calcCusto(rota, g);
                if (custoEncontrado < menorCusto) {
                    menorCusto = custoEncontrado;
                    menorRota = Arrays.copyOf(rota, rota.length);
                }

//                System.out.println(Arrays.toString(rota));
            }
            System.out.println(custoEncontrado);
            System.out.println("Rota encontrada");
            for (int i = 0; i < menorRota.length - 1; i++) {
                System.out.print(menorRota[i] + " - ");
            }
            System.out.println(menorRota[menorRota.length - 1]);

        } else {
            System.exit(-1);
        }
    }

    public static double calcCusto(int[] v, Grafo g) {
        double custo = 0;

        for (int i = 0; i < v.length - 1; i++) {
            custo += g.distancia(i, i + 1);
        }
        custo += g.distancia(v.length - 1, 0);
        return custo;
    }

    public static void proxPermut(int[] v) {
//        StringBuilder s = new StringBuilder();
//        for (int i = 0; i < v.length; i++) {
//            s.append(v[i]);
//        }
//        String s = Arrays.toString(v);
//        
//        int parseInt = Integer.parseInt(s.toString());
//        parseInt++;
//        s = Integer.toString(parseInt);
//        int[] retorno = new int[v.length];
//        for (int i = 0; i < retorno.length; i++) {
//            retorno[i] = s.charAt(i);
//        }

        boolean passouValor = true;
        int indice = 1;
        while (passouValor && indice < v.length) {
            v[v.length - indice]++;
            if (v[v.length - indice] == 10) {
                v[v.length - indice] = 0;
                passouValor = true;
            } else {
                passouValor = false;
            }
            indice++;
        }
    }
}
