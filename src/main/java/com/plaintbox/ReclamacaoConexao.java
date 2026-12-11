package com.plaintbox;

import com.plaintbox.TiposAcesso.AcessoAdministrativo;
import com.plaintbox.TiposAcesso.AcessoPublico;
import com.plaintbox.servicos.ReclamacaoServico;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ReclamacaoConexao {
    private final ReclamacaoServico servico;
    private final AcessoAdministrativo administrativo;
    private final AcessoPublico publico;

    public ReclamacaoConexao(ReclamacaoServico servico, AcessoAdministrativo administrativo, AcessoPublico publico){
        this.servico = servico;
        this.administrativo = administrativo;
        this.publico = publico;
    }
    @GetMapping("/")
    public String inicio(){
        return publico.acessar();
    }
    @GetMapping("/reclamacao/cadastrar")
    public String cadastrar (Model model){
        model.addAttribute("reclamacao", new Reclamacao());
        return "reclamacao/cadastrar";
    }
 
    @PostMapping("/reclamacao/cadastrar")
public String cadastrar(@ModelAttribute Reclamacao reclamacao, RedirectAttributes redirectAttributes) {
        servico.cadastrar(reclamacao);
        redirectAttributes.addFlashAttribute("mensagem", "Reclamação enviada com sucesso!");
        return "redirect:/";
    }
    @GetMapping ("/adm/login")
    public String login (HttpSession session){
        if (session.getAttribute("admLogado") != null){
            return "redirect:/adm/painel";
        }
        return "adm/login";
    }
    @PostMapping ("/adm/login")
    public String validarLogin(@RequestParam String senha, HttpSession session, Model model){
        boolean senhaCorreta = administrativo.validarSenha(senha);
        if (senhaCorreta){
            session.setAttribute("admLogado", true);
            return "redirect:/adm/login";
        }
        model.addAttribute("erro", "senha incorreta");
        return "adm/login";
    }
    @GetMapping ("/adm/painel")
    public String painel (Model model, HttpSession session){
        if (session.getAttribute("admLogado") == null){
            return "redirect:/adm/login";
        }
        model.addAttribute("reclamacoes", servico.listar());
        return "adm/painel";
    }
    @PostMapping ("/adm/atualizar-status")
    public String mudarStatus(@RequestParam Long id, @RequestParam String status, HttpSession session){
        if (session.getAttribute("admLogado") == null){
            return "redirect:/adm/login";
        }
        if (!status.equals("Pendente") && !status.equals("Em andamento") && !status.equals("Concluída")){
            return "redirect:/adm/painel";
        }
        servico.mudarStatus(id, status);
        return "redirect:/adm/painel";
    }
    @PostMapping ("/adm/excluir")
    public String excluir(@RequestParam Long id, HttpSession session){
        if (session.getAttribute("admLogado") == null){
            return "redirect:/adm/login";
        }
        servico.excluir(id);
        return  "redirect:/adm/painel";
    }
    @PostMapping ("/adm/logout")
    public String logout (HttpSession session){
        session.invalidate();
        return "redirect:/";
    }
}