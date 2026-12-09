package com.plaintbox.TiposAcesso;

import org.springframework.stereotype.Component;

@Component
public class AcessoPublico extends Acesso{
    @Override
    public String acessar(){
        return "index";
    }
}