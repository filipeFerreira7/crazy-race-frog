import model.Sapo;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Distância da corrida: 100 metros\n");

        double distanciaTotal = 100.0;

        ArrayList<Sapo> sapos = new ArrayList<>();
        sapos.add(new Sapo("rezendeevil", distanciaTotal));
        sapos.add(new Sapo("riquelme", distanciaTotal));
        sapos.add(new Sapo("nego ney", distanciaTotal));
        sapos.add(new Sapo("tirulipa :)", distanciaTotal));
        sapos.add(new Sapo("neymar junior", distanciaTotal));
        sapos.add(new Sapo("Zé felipe", distanciaTotal));
        sapos.add(new Sapo("vini junior", distanciaTotal));

        System.out.println("Os competidores são: ");
        for(Sapo sapo : sapos) {
            System.out.println(sapo);
        }

        System.out.println("\nQuem ganhar vai levar o seguinte prêmio: VIRGINIA!!!!\n (alô virginia tocando de fundo)");

        System.out.println("\n🏁 CORRIDA DOS SAPOS - INICIADA! 🏁");

        for (Sapo sapo : sapos) {
            sapo.start();
        }

        System.out.println("Corrida em andamento! Aguarde o vencedor...\n");
    }
    }
