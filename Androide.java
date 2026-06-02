package com.jogos1;
public class Androide implements IPersonagem {
    @Override public void atacar() { System.out.println("Androide ataca disparando seu Laser!"); }
    @Override public void defender() {}
    @Override public void exibirInfo() { System.out.println("Personagem: Androide | Tema: Futurista"); }
}
