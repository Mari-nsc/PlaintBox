package com.plaintbox.TiposAcesso;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@Component
public class AcessoAdministrativo extends Acesso{
    private final String senha;

    public AcessoAdministrativo(@Value("${plaintbox.admin.password}") String senha){
        this.senha = senha;
    }
    @Override
    public String acessar(){
        return "adm/painel";
    }
    public boolean validarSenha(String senhaInformada){
        return MessageDigest.isEqual(senha.getBytes(StandardCharsets.UTF_8), senhaInformada.getBytes(StandardCharsets.UTF_8));
    }
}