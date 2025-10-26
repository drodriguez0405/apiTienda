package com.example.ApiTienda.controladores;

import com.example.ApiTienda.dtos.UsuarioDTO;
import com.example.ApiTienda.modelos.Usuario;
import com.example.ApiTienda.servicios.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@CrossOrigin(origins = "*")
public class UsuarioControlador {
    @Autowired
    private UsuarioServicio usuarioServicio;

    // Registrar nuevo usuario
    @PostMapping
    public ResponseEntity<?> registrarUsuario(@RequestBody UsuarioDTO usuarioDTO) {
        try {
            Usuario nuevoUsuario = new Usuario();
            nuevoUsuario.setNombre(usuarioDTO.getNombre());
            nuevoUsuario.setContrasena(usuarioDTO.getContrasena());
            nuevoUsuario.setFechaNacimiento(usuarioDTO.getFechaNacimiento()); // CORREGIDO

            Usuario usuarioGuardado = usuarioServicio.guardarUsuario(nuevoUsuario);
            return new ResponseEntity<>(usuarioGuardado, HttpStatus.CREATED);
        } catch (Exception error) {
            return new ResponseEntity<>(error.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Obtener todos los usuarios
    @GetMapping
    public ResponseEntity<?> obtenerTodosUsuarios() {
        try {
            return new ResponseEntity<>(usuarioServicio.buscarTodosUsuarios(), HttpStatus.OK);
        } catch (Exception error) {
            return new ResponseEntity<>(error.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // Obtener usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerUsuarioPorId(@PathVariable Integer id) {
        try {
            return new ResponseEntity<>(usuarioServicio.buscarUsuarioPorId(id), HttpStatus.OK);
        } catch (Exception error) {
            return new ResponseEntity<>(error.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // Actualizar usuario
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarUsuario(@PathVariable Integer id, @RequestBody UsuarioDTO usuarioDTO) {
        try {
            // Convertir DTO a Entidad
            Usuario usuarioActualizar = new Usuario();
            usuarioActualizar.setNombre(usuarioDTO.getNombre());
            usuarioActualizar.setContrasena(usuarioDTO.getContrasena());
            usuarioActualizar.setFechaNacimiento(usuarioDTO.getFechaNacimiento());

            Usuario usuarioActualizado = usuarioServicio.modificarUsuario(id, usuarioActualizar);
            return new ResponseEntity<>(usuarioActualizado, HttpStatus.OK);
        } catch (Exception error) {
            return new ResponseEntity<>(error.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Eliminar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarUsuario(@PathVariable Integer id) {
        try {
            boolean eliminado = usuarioServicio.eliminarUsuario(id);
            if (eliminado) {
                return new ResponseEntity<>("Usuario eliminado correctamente", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("No se pudo eliminar el usuario", HttpStatus.BAD_REQUEST);
            }
        } catch (Exception error) {
            return new ResponseEntity<>(error.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}
