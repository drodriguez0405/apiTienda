package com.example.ApiTienda.repositorios;

import com.example.ApiTienda.modelos.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IUsuarioRepositorio extends JpaRepository<Usuario,Integer> {

}
