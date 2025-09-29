package br.senai.sp.jandira.imc;

import java.util.Random;
import java.util.Scanner;

public class CalculoImc {
    String nome;
    double peso;
    double altura;
    double imc;
    String resultado;

    public void obterDados(){
        Scanner leitor = new Scanner(System.in);
        System.out.println("*** CALCULO IMC ***");
        System.out.println("--------------------");

        System.out.println("Digite o nome do aluno: ");
        nome = leitor.nextLine();

        System.out.println("Digite o peso (em kg): ");
        peso = leitor.nextDouble();

        System.out.println("Digite a altura (em metros): ");
        altura = leitor.nextDouble();

        System.out.println("---------------------");

        calcularImc();

    }

    public void calcularImc(){
       imc = peso/(altura * altura);
       if (imc>= 18.5 && imc <25.0){
           resultado = "PESO IDEAL (PARABÉNS)!";
       }

       resultadoImc();
    }

    public void resultadoImc(){
        System.out.println("---RESULTADO----");
        System.out.println("Aluno: " + nome);
        System.out.println("IMC Calculado: " + imc);
        System.out.println("Status: " + resultado );
    }

}
