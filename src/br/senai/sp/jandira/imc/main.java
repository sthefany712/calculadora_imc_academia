package br.senai.sp.jandira.imc;

public class main {
    public static void main(String[] args) {
        System.out.println("Iniciando programa...");

        CalculoImc calculoImc = new CalculoImc();
        calculoImc.obterDados();
    }
}

