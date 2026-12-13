package com.plaintbox.atividadepoo;

public class PessoaAdministrativa extends Pessoa {

    public PessoaAdministrativa(String nome, String matricula) {
        super(nome, matricula);
    }

    @Override
public void SeApresentar() {
    System.out.println("Olá! Meu nome é " + getNome() + ", minha matrícula é " + getMatricula()  + " e sou uma pessoa administrativa.");
}
}
