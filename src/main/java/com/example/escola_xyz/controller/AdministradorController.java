package com.example.escola_xyz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.example.escola_xyz.Repository.AdminisistradorRepository;
import com.example.escola_xyz.Repository.VerificaCadastroAdmRepository;
import com.example.escola_xyz.model.Administrador;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.PostMapping;



@Controller
public class AdministradorController {

    // Permite a transformação de um OBJ0Java em uma Entidade de BD
    // Cada obj criado vira uma linha do BD
    @Autowired
    AdminisistradorRepository ar;

    @Autowired
    VerificaCadastroAdmRepository vcar;

    // Verificar acesso e cadastro
    boolean acessoAdm = false;

    // Métodos
    // Método para navegar na página de cadastro
    @GetMapping("/cadastrar-adm")
    public String acessoCadastroAdmPage() {
        return "cadastro/cadastro-adm";
    }
    
    // Método para enviar o cadastro do ADM
    @PostMapping("/cadastrar-adm")
    public ModelAndView cadastrarAdmBD(Administrador adm, RedirectAttributes attributes) {
        boolean verificarCpf = vcar.existsById(adm.getCpf()); // Se existir, retorna true, senão, false
        ModelAndView mv = new ModelAndView("redirect:login-adm");
        if (verificarCpf){
            //obj adm --> pega as informações do formulário e cria um obj da Classe adm
            ar.save(adm); // Salva no BD
            String mensagem = "Cadastro Realizado com Sucesso"; // Log para o sistema
            System.out.println(mensagem);
            attributes.addFlashAttribute("msg", mensagem); //Leva a mensagem para a tela de view
            attributes.addFlashAttribute("classe","verde");
        }else { // Deu errado, pessoa não pode se cadastrar
            String mensagem = "Cadastro não permitido";
            System.out.println(mensagem);
            attributes.addFlashAttribute("msg",mensagem);
            attributes.addFlashAttribute("classe","vermelho");
        }
        return mv;
    }

    
    // Método para página de login do ADM
    @GetMapping("/login-adm")
    public String acessoLoginPageAdm() {
        return "login/login-adm";
    }
    

    // Método para carregar a página interna após o login
    @PostMapping("acesso-adm")
    public ModelAndView acessoAdm(@RequestParam String cpf,
    @RequestParam String senha, RedirectAttributes attributes) {
    
        ModelAndView mv = new ModelAndView("redirect:/interna-adm");
        boolean verificaCpf = ar.existsById(cpf); // Verifica se o cpf está cadastrado
        boolean verificaSenha = ar.findByCpf(cpf).getSenha().equals (senha);  // Pego o cpf, solicito a senha e comparo com a senha digitada

        if(verificaCpf && verificaSenha){
            acessoAdm = true;
        } else {
            String mensagem = "CPF ou Senha Incorreto";
            System.out.println(mensagem);
            attributes.addFlashAttribute("msg",mensagem);
            attributes.addFlashAttribute("classe", "vermelho");
            mv.setViewName("redirect:/login-adm");
        }
        
        return mv;
    }
    
    // Acessar a página interna
    @GetMapping("/interna-adm")
    public ModelAndView acessoInternaPageAdm (RedirectAttributes attributes) {
        String vaiPara = ""; // Endereçode redirecionamento
        if (acessoAdm) {  // Verifica se o usuério está logado
            vaiPara = "interna/interna-adm";  // Se estiver, vai para a página interna
        } else {  // Caso contrário, nega o acesso e redireciona para o login
            String mensagem = "Acesso não permitido";
            System.out.println(mensagem);
            attributes.addFlashAttribute("msg",mensagem);
            attributes.addFlashAttribute("classe", "vermelha");
            vaiPara = "redirect:/login-adm";
        }
        ModelAndView mv = new ModelAndView(vaiPara); //Model and View, vai direcionar a navegação
        return mv;
    }
    

}
