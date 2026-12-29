package com.example.controller;

import com.example.dto.LojaCadastroDTO;
import com.example.model.LojaModel;
import com.example.service.LojaService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
//identificar classe controller mvc
@Controller

//identificar caminho requisição
@RequestMapping("/lojas")
public class LojaController {

    private final LojaService lojaService;

    public LojaController(LojaService lojaService) {
        this.lojaService = lojaService;
    }
//recebe requisição get exibe tela cadastro
    @GetMapping("/cadastro")
    public String exibirCadastro(Model model) {
//adiciona objeto lojaCadastroDTO ao modelo para ser usado na view
        model.addAttribute("lojaCadastroDTO", new LojaCadastroDTO());

        return "lojas/cadastro";
    }

    @PostMapping("/cadastro")
    public String cadastrar(
            @Valid @ModelAttribute("lojaCadastroDTO") LojaCadastroDTO dto,
            BindingResult resultado,
            // RedirectAttributes é usado para adicionar atributos de redirecionamento
            RedirectAttributes redirectAttributes) {

        if (resultado.hasErrors()) {
            return "lojas/cadastro";
        }
//esse try catch é usado para capturar exceções que podem ocorrer durante o processo de cadastro da loja. Se uma exceção do tipo IllegalArgumentException for lançada, o código dentro do bloco catch será executado, permitindo que você trate o erro de forma adequada, como adicionar uma mensagem de erro ao BindingResult e retornar à página de cadastro.
        try {
            LojaModel loja = new LojaModel();

            loja.setRazaoSocial(dto.getRazaoSocial());
            loja.setNomeFantasia(dto.getNomeFantasia());
            loja.setCnpj(dto.getCnpj());
            loja.setEmail(dto.getEmail());
            loja.setTelefone(dto.getTelefone());
            loja.setResponsavel(dto.getResponsavel());
            loja.setEndereco(dto.getEndereco());

            lojaService.cadastrar(loja);

            redirectAttributes.addFlashAttribute(
                "mensagemSucesso",
                "Loja cadastrada com sucesso!"
            );

            return "redirect:/lojas/cadastro";

        } catch (IllegalArgumentException e) {

            resultado.reject("erro.cadastro", e.getMessage());

            return "lojas/cadastro";
        }
    }
}