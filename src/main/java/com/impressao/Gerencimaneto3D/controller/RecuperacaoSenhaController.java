package com.impressao.Gerencimaneto3D.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.impressao.Gerencimaneto3D.Request.RecuperarSenhaRequest;
import com.impressao.Gerencimaneto3D.service.RecuperarSenhaService;

@RestController
@RequestMapping("/api/auth")
public class RecuperacaoSenhaController {

    private final RecuperarSenhaService recuperarSenhaService;

    public RecuperacaoSenhaController(RecuperarSenhaService recuperarSenhaService) {
        this.recuperarSenhaService = recuperarSenhaService;
    }

    @PostMapping("/recuperar-senha")
    public String recuperarSenha(@RequestBody RecuperarSenhaRequest request) {

        boolean sucesso = recuperarSenhaService.recuperarSenha(request.email());

        if (!sucesso) {
            return "Não foi possível realizar a recuperação.";
        }

        return "Solicitação de recuperação realizada com sucesso.";
    }
}