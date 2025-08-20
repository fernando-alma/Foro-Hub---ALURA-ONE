package com.desafio.forohub.domain.usuario.dto;

import com.desafio.forohub.domain.usuario.Rol;

public record ActualizarUsuarioDTO (

        String password,
        Rol role,
        String nombre,
        String apellido,
        String email,
        Boolean enabled
) {
}