package model;

import java.util.Random;

/*
Atividade: Corrida dos Sapos com Threads
Implementar um programa que simula uma corrida entre sapos, onde cada sapo é representado por uma thread separada. O programa deve exibir o progresso da corrida em tempo real e declarar um vencedor no final.
Requisitos:

Criar uma classe Sapo que representa um sapo e implementa uma corrida.
Cada sapo é uma thread, e sua velocidade será um valor aleatório.
A corrida tem uma distância fixa (ex: 50 metros).
Cada sapo avança aleatoriamente entre 1 e 5 metros por iteração.
A thread deve dormir um tempo aleatório entre 0.1s e 0.5s para simular diferenças de velocidade.
O programa deve exibir o progresso da corrida e anunciar o vencedor.
 */
public class Sapo extends Thread {
    private String nomeSapo;
    private double distanciaPercorrida;
    private final double distanciaTotal;


    public Sapo(String nomeSapo, double distanciaTotal) {
        this.nomeSapo = nomeSapo;
        this.distanciaPercorrida = 0.0;
        this.distanciaTotal = distanciaTotal;
    }

    private static String vencedor = null;
    private static String segundoLugar = null;
    private static String terceiroLugar = null;

    @Override
    public void run() {
        Random random = new Random();

        System.out.println(nomeSapo + " começou a correr!");

        while (distanciaPercorrida < distanciaTotal) {

           // 1 e 5m
            int avanco = random.nextInt(5) + 1;
            distanciaPercorrida += avanco;

            // progresso
            System.out.printf("\n%s avançou %d metros → Total: %.1f / %.1f metros%n",
                    nomeSapo, avanco, distanciaPercorrida, distanciaTotal);

            // Verifica se chegou ou ultrapassou a linha de chegada
            if (distanciaPercorrida >= distanciaTotal) {
                registrarColocacao(nomeSapo);
                break;
            }

            // Dorme entre 100ms e 500ms (0.1s a 0.5s)
            try {
                Thread.sleep(random.nextInt(401) + 100);
            } catch (InterruptedException e) {
                System.out.println(nomeSapo + " foi mimir: 'zZzzZzz' ");
                Thread.currentThread().interrupt();
                break;
            }

        }
        System.out.println("\n🏁🏆 PÓDIO DA CORRIDA!!! 🏁🏆 ");
        System.out.println("VENCEDOR: " + vencedor);
        System.out.println("Segundo lugar: " + segundoLugar);
        System.out.println("Terceiro lugar: " + terceiroLugar);

    }
    public static synchronized void registrarColocacao(String nomeSapo) {
        if(vencedor == null) {
            vencedor = nomeSapo;
            System.out.println("🏆 " + nomeSapo + " VENCEU A CORRIDA!!! 🏆");
        } else if (segundoLugar == null) {
            segundoLugar = nomeSapo;
            System.out.println("🏆 " + nomeSapo + " FICOU EM SEGUNDO LUGAR!!!, VAI GANHAR APENAS 500$ NO TIGRE! 🏆");
        } else if (terceiroLugar == null) {
            terceiroLugar = nomeSapo;
            System.out.println("🏆 " + nomeSapo + " FICOU EM TERCEIRO LUGAR!!!, VAI GANHAR UM DIA SENDO BABÁ DOS 3 FILHOS, AOOO RENCA 🏆");

        }

    }

    public String getNomeSapo() {
        return nomeSapo;
    }

    @Override
    public String toString() {
        return "🐸 " + nomeSapo + " | Distância: " + distanciaPercorrida + "/" + distanciaTotal + " metros";
    }
}
