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
import java.util.Scanner;
import javax.swing.JFileChooser;
import util.Grafo;

/**
 *
 * @author reuel
 */
public class PCV_tentativaErro {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Arquivo de pontos do grafo");
        fc.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fc.setMultiSelectionEnabled(false);
        fc.showOpenDialog(null);

        File dadosGrafo = fc.getSelectedFile();
        ArrayList<Point> pontos = new ArrayList<Point>();
        if (dadosGrafo != null) {
            Scanner leitor = new Scanner(dadosGrafo);
            Point p = new Point();
            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                String[] valores = linha.split(" ");

                p.x = Integer.parseInt(valores[0]);
                p.y = Integer.parseInt(valores[1]);
                pontos.add(p);
                p = new Point();
            }
            
            Grafo g = new Grafo(pontos);
            System.out.println(g.distancia(0, 1));
            System.out.println(g.distancia(1, 2));
            System.out.println(g.distancia(2, 3));
            System.out.println(g.distancia(3, 0));

        } else {
            System.exit(-1);
        }
    }
}
