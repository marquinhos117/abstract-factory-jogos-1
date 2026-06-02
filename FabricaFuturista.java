package com.jogos1;
public class FabricaFuturista implements IFabricaTema {
    @Override public IPersonagem criarPersonagem() { return new Androide(); }
    @Override public IArma criarArma() { return new Laser(); }
}
