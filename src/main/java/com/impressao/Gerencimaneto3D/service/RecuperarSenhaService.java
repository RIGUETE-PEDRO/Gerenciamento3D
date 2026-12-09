package com.impressao.Gerencimaneto3D.service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.impressao.Gerencimaneto3D.model.UsuarioEntity;
import com.impressao.Gerencimaneto3D.repository.UsuarioRepository;

@Service
public class RecuperarSenhaService {

    private final UsuarioRepository usuarioRepository;

    private static final SecureRandom random = new SecureRandom();

    public RecuperarSenhaService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public boolean recuperarSenha(String email) {

        UsuarioEntity usuario = usuarioRepository.findByEmail(email).orElse(null);

        if (usuario == null) {
            return false;
        }

        String codigo = String.format("%06d",
                random.nextInt(1_000_000));

        usuario.setToken_recuperacao(codigo);

        usuario.setToken_expira_em(
                LocalDateTime.now().plusMinutes(15)
        );

        usuarioRepository.save(usuario);
        
        return true;
    }
}