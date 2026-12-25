package com.academicplatform.api.services;

// Importação de arquivos existentes e componentes 

import com.academicplatform.api.dto.request.UsuarioCadastroRequestDTO;
import com.academicplatform.api.dto.request.UsuarioAtualizacaoRequestDTO;
import com.academicplatform.api.dto.response.UsuarioResponseDTO;
import com.academicplatform.api.enums.Perfil;
import com.academicplatform.api.enums.StatusUsuario;
import com.academicplatform.api.models.Usuario;
import com.academicplatform.api.repositories.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class UsuarioService {
    
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Cadastrar usuário
    
    @Transactional
    public UsuarioResponseDTO cadastrarUsuario(UsuarioCadastroRequestDTO dto) {

        if(usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Esse e-mail já está cadastrado."
            );
        }

        if (dto.getPerfil() == null || dto.getPerfil() == Perfil.ADMINISTRADOR) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Selecione um perfil válido para o usuário."
            );
        }

        Usuario usuario = new Usuario();

        usuario.setNome(dto.getNome());
        usuario.setTelefone(dto.getTelefone());
        usuario.setEmail(dto.getEmail());
        usuario.setSenhaHash(passwordEncoder.encode(dto.getSenha()));
        usuario.setPerfil(dto.getPerfil());
        usuario.setStatus(StatusUsuario.ATIVO);

        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        return converterParaResponseDTO(usuarioSalvo);
    }

    // Listar todos os usuários

    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> listarUsuario() {
        
        return usuarioRepository.findAll()
            .stream()
            .map(this::converterParaResponseDTO)
            .toList();
    }

    // Buscar usuário por ID

    @Transactional(readOnly = true)
    public UsuarioResponseDTO buscarUsuarioPorId(Long id) {
        
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Usuário não encontrado."
            ));

        return converterParaResponseDTO(usuario);
    } 

    // Atualizar usuário

    @Transactional
    public UsuarioResponseDTO atualizarUsuario(
            Long id,
            UsuarioAtualizacaoRequestDTO dto) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuário não encontrado."
                ));

        boolean emailEmUso = usuarioRepository.existsByEmail(dto.getEmail())
                && !usuario.getEmail().equalsIgnoreCase(dto.getEmail());

        if (emailEmUso) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Este e-mail já está cadastrado."
            );
        }

        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());

        Usuario usuarioAtualizado = usuarioRepository.save(usuario);

        return converterParaResponseDTO(usuarioAtualizado);
    }

    // Converter entidade para DTO de resposta
    
    private UsuarioResponseDTO converterParaResponseDTO(Usuario usuario) {

        return new UsuarioResponseDTO(
            usuario.getId(),
            usuario.getNome(),
            usuario.getTelefone(),
            usuario.getEmail(),
            usuario.getPerfil()
        );
    }
}
