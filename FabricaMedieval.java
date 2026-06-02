package com.jogos1;
public class FabricaMedieval implements IFabricaTema {
    @Override public IPersonagem criarPersonagem() { return new Cavaleiro(); }
    @Override public IArma criarArma() { return new Espada(); }
}
