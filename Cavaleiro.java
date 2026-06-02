package com.jogos1;
public class Cavaleiro implements IPersonagem {
    @Override public void atacar() { System.out.println("Cavaleiro ataca brandindo sua Espada!"); }
    @Override public void defender() {}
    @Override public void exibirInfo() { System.out.println("Personagem: Cavaleiro | Tema: Medieval"); }
}
