package com.plaintbox.atividadepoo;

public class PessoaPublica extends Pessoa{

    public PessoaPublica(String nome, String matricula){
        super(nome, matricula);
    }

   @Override
public void SeApresentar() {
    System.out.println("Olá! Meu nome é " + getNome()  + ", minha matrícula é " + getMatricula() + " e sou uma pessoa pública.");
}
}
