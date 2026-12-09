package com.plaintbox.servicos;
import com.plaintbox.Reclamacao;
import com.plaintbox.repositorio.ReclamacaoRepositorio;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ReclamacaoServico{
    private final ReclamacaoRepositorio repositorio;

    public ReclamacaoServico(ReclamacaoRepositorio repositorio){
        this.repositorio = repositorio;
    }
    public Reclamacao cadastrar(Reclamacao reclamacao){
        return repositorio.save(reclamacao);
    }
    public List<Reclamacao> listar(){
        return repositorio.findAll();
    }
    public Reclamacao mudarStatus(Long id, String status){
        if(!"Pendente".equals(status) && !"Em andamento".equals(status) && !"Concluída".equals(status)){
            throw new IllegalArgumentException("Status inválido");
        }
        Optional<Reclamacao> reclamProcurada = repositorio.findById(id);

        if(reclamProcurada.isPresent()){
            Reclamacao reclamacao = reclamProcurada.get();
            reclamacao.setStatus(status);
            return repositorio.save(reclamacao);
        }
        return null;
    }
    public void excluir(Long id){
        repositorio.deleteById(id);
    }
}