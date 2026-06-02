package com.jogos1;
public class Main {
    public static void executarTema(IFabricaTema fabrica, String nomeTema) {
        System.out.println("=== Tema " + nomeTema + " ===");
        IPersonagem personagem = fabrica.criarPersonagem();
        IArma arma = fabrica.criarArma();
        
        personagem.exibirInfo();
        arma.exibirInfo();
        personagem.atacar();
        arma.usar();
        arma.guardar();
        System.out.println();
    }
    
    public static void main(String[] args) {
        executarTema(new FabricaMedieval(), "Medieval");
        executarTema(new FabricaFuturista(), "Futurista");
    }
}
