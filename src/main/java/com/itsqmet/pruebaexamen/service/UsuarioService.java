package com.itsqmet.pruebaexamen.service;

import com.itsqmet.pruebaexamen.model.Usuario; // Ajustá estos imports a tus paquetes reales
import com.itsqmet.pruebaexamen.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    // Inyección por constructor
    public UsuarioService(UsuarioRepository usuarioRepository, BCryptPasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // 1. Método para registrar usuarios (Encriptando la contraseña)
    public Usuario guardarUsuario(Usuario usuario) {
        // Encriptamos la clave con BCrypt antes de mandarla a PostgreSQL
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return usuarioRepository.save(usuario);
    }

    // 2. Método para listar todos (Lo usa el Admin en su Dashboard)
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    // 3. Método para buscar por nombre (Lo usa el Estudiante para ver su perfil)
    public Usuario buscarPorUsername(String username) {
        return usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
    }

    // 4. MÉTODO OBLIGATORIO DE SPRING SECURITY
    // Permite que Spring Security valide las credenciales contra la Base de Datos en el formulario
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        // Retornamos un usuario estándar de Spring Security con sus roles correspondientes
        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .roles(usuario.getRol()) // Spring le añade automáticamente el prefijo "ROLE_"
                .build();
    }
}