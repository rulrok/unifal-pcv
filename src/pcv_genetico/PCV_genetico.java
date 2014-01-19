/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pcv_genetico;

import java.awt.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;
import util.Grafo;

/**
 *
 * @author rulrok
 */
public class PCV_genetico {

    static double taxaMutacao = 0.015;
    static int tamanhoPopulacao = 15;
    static int geracoes = 3000;

    public static ArrayList<Integer[]> gerarPopulacao(int numeroCidades, int tamanhoPopulacao) {
        ArrayList<Integer[]> pop = new ArrayList<Integer[]>(tamanhoPopulacao);

        ArrayList<Integer> numeros = new ArrayList<Integer>(numeroCidades - 1);
        for (int i = 0; i < numeroCidades - 1; i++) {
            numeros.add(i, i + 1);
        }

        Collections.shuffle(numeros);

        for (int i = 0; i < tamanhoPopulacao; i++) {
            Integer[] caminho = new Integer[numeroCidades];
            caminho[0] = 0;
            for (int j = 1; j < numeros.size() + 1; j++) {
                caminho[j] = numeros.get(j - 1);
            }
            pop.add(caminho);
            Collections.shuffle(numeros);
        }

        return pop;
    }

    public static double calcCusto(Integer[] v, Grafo g) {
        double custo = 0;

        for (int i = 0; i < v.length - 1; i++) {
            custo += g.distancia(i, i + 1);
        }
        custo += g.distancia(v.length - 1, 0);
        return custo;
    }

    @SuppressWarnings("ManualArrayToCollectionCopy")
    public static Integer[] cruzarCaminhos(Integer[] caminho1, Integer[] caminho2) {
        Integer[] novoCaminho = new Integer[caminho1.length];

        int posInicial = (int) (Math.random() * caminho1.length);
        while (posInicial == 0) {
            posInicial = (int) (Math.random() * caminho1.length);
        }
        int posFinal = (int) (Math.random() * caminho1.length);
        while (posFinal == 0) {
            posFinal = (int) (Math.random() * caminho1.length);
        }

        if (posInicial > posFinal) {
            int aux = posInicial;
            posInicial = posFinal;
            posFinal = aux;
        }
        for (int i = posInicial; i < posFinal; i++) {
            novoCaminho[i] = caminho1[i];
        }
        int ultimaPosicao = -1;
        for (int i = 0; i < caminho2.length; i++) {
            if (!comtemElemento(novoCaminho, caminho2[i])) {
                for (int j = ultimaPosicao + 1;; j++) {
                    if (novoCaminho[j] == null) {
                        novoCaminho[j] = caminho2[i];
                        ultimaPosicao = j;
                        break;
                    }
                }
            }
        }

//        System.out.println("------------------------------------------------");
//        System.out.println("I: "+posInicial+" F: "+posFinal);
//        System.out.println(Arrays.toString(caminho1));
//        System.out.println(Arrays.toString(caminho2));
//        System.out.println(Arrays.toString(novoCaminho));
        return novoCaminho;
    }

    public static boolean comtemElemento(Integer[] caminho, int elemento) {
        for (int i = 0; i < caminho.length; i++) {
            if (caminho[i] != null && caminho[i] == elemento) {
                return true;
            }
        }
        return false;
    }

    /**
     * Função troca dois elementos de possição
     *
     * @param caminho
     */
    public static void mutarCaminho(Integer[] caminho) {
        for (int i = 1; i < caminho.length; i++) {
            if (Math.random() < taxaMutacao) {
                int pos2 = (int) ((int) caminho.length * Math.random());
                int aux;
                aux = caminho[i];
                caminho[i] = caminho[pos2];
                caminho[pos2] = aux;
            }
        }
    }

    public static Integer[] encontrarMenorCaminho(ArrayList<Integer[]> pop, Grafo g) {
        int i = 0;
        double menorDistancia = Double.MAX_VALUE;
        int iMenorDistancia = -1;

        //Encontra o melhor caminho da população
        for (Integer[] iv : pop) {
            double custo = calcCusto(iv, g);
            if (custo < menorDistancia) {
                menorDistancia = custo;
                iMenorDistancia = i;
            }
            i++;
        }

        return pop.get(iMenorDistancia).clone();
    }

    public static Integer[] escolherCaminho(ArrayList<Integer[]> pop, Grafo g) {

        double menorCaminhoLocal = Double.MAX_VALUE;
        int iMenorCaminhoLocal = -1;
        for (int i = 0; i < tamanhoPopulacao / 2; i++) {
            int indiceAleatorio = (int) (pop.size() * Math.random());
            double custo = calcCusto(pop.get(indiceAleatorio), g);
            if (custo < menorCaminhoLocal) {
                menorCaminhoLocal = custo;
                iMenorCaminhoLocal = indiceAleatorio;
            }
        }
        return pop.get(iMenorCaminhoLocal).clone();
    }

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
                if (linha.startsWith("#")) {
                    continue;
                }
                String[] valores = linha.split(" ");

                p.x = Integer.parseInt(valores[0]);
                p.y = Integer.parseInt(valores[1]);
                pontos.add(p);
                p = new Point();
            }

            Grafo g = new Grafo(pontos);
            ArrayList<Integer[]> populacao = gerarPopulacao(g.qtdVertices(), tamanhoPopulacao);

            ArrayList<Integer[]> novaPopulacao = new ArrayList<Integer[]>(tamanhoPopulacao);
            Integer[] menorRotaInicial = encontrarMenorCaminho(populacao, g);
            imprimeCaminho(menorRotaInicial, g, "Menor caminho inicial");

            while (--geracoes > 0) {

                Integer[] melhorCaminho = encontrarMenorCaminho((ArrayList<Integer[]>) populacao, g);
                novaPopulacao.add(0, melhorCaminho);
                double[] custosEncontrados = new double[populacao.size()];
                for (int i = 1; i < populacao.size(); i++) {
                    Integer[] pai1 = escolherCaminho(populacao, g);
                    Integer[] pai2 = escolherCaminho(populacao, g);
                    Integer[] filho = cruzarCaminhos(pai1, pai2);
                    mutarCaminho(filho);
                    novaPopulacao.add(i, filho);
                }
                for (int i = 0 ; i < novaPopulacao.size();i++){
                    custosEncontrados[i] = calcCusto(novaPopulacao.get(i), g);
                }
                populacao.clear();
                populacao.addAll(novaPopulacao);
                novaPopulacao.clear();
            }
            novaPopulacao.addAll(populacao);
            Integer[] menorRota = encontrarMenorCaminho(novaPopulacao, g);
            imprimeCaminho(menorRota, g, "Menor caminho final");

        } //if

    }//metodo main

    public static void imprimeCaminho(Integer[] caminho, Grafo g, String texto) {

        System.out.println(texto);
        double custoEncontrado = calcCusto(caminho, g);
        System.out.println(custoEncontrado);
        System.out.println("Rota:");
        System.out.println(caminho);
        for (int i = 0; i < caminho.length - 1; i++) {
            System.out.print(caminho[i] + " - ");
        }
        System.out.println(caminho[caminho.length - 1]);
    }
}//classe
