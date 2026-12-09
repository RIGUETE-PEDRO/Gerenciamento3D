package com.impressao.Gerencimaneto3D.Request;

import jakarta.validation.constraints.NotNull;


public record RecuperarSenhaRequest(
    @NotNull(message = "O e-mail é obrigatório")
    String email
) {
}