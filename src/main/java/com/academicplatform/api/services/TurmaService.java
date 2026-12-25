package com.academicplatform.api.services;

// Importação de arquivos existentes e componentes 

import com.academicplatform.api.dto.request.TurmaRequestDTO;
import com.academicplatform.api.dto.response.TurmaResponseDTO;
import com.academicplatform.api.enums.StatusTurma;
import com.academicplatform.api.models.Turma;
import com.academicplatform.api.repositories.TurmaRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class TurmaService {

    private final TurmaRepository turmaRepository;

    public TurmaService(TurmaRepository turmaRepository) {
        this.turmaRepository = turmaRepository;
    }

    // Cadastrar turma
    @Transactional
    public TurmaResponseDTO cadastrarTurma(TurmaRequestDTO dto) {

        if (turmaRepository.existsByCodigo(dto.getCodigo())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Já existe uma turma cadastrada com este código."
            );
        }

        Turma turma = new Turma();

        turma.setNome(dto.getNome());
        turma.setCodigo(dto.getCodigo());
        turma.setSemestre(dto.getSemestre());
        turma.setStatus(StatusTurma.ATIVA);

        Turma turmaSalva = turmaRepository.save(turma);

        return converterParaResponseDTO(turmaSalva);
    }

    // Listar todas as turmas
    @Transactional(readOnly = true)
    public List<TurmaResponseDTO> listarTurmas() {

        return turmaRepository.findAll()
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    // Buscar turma por ID
    @Transactional(readOnly = true)
    public TurmaResponseDTO buscarTurmaPorId(Long id) {

        Turma turma = turmaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Turma não encontrada."
                ));

        return converterParaResponseDTO(turma);
    }

    // Atualizar turma
    @Transactional
    public TurmaResponseDTO atualizarTurma(
            Long id,
            TurmaRequestDTO dto) {

        Turma turma = turmaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Turma não encontrada."
                ));

        boolean codigoEmUso =
                turmaRepository.existsByCodigo(dto.getCodigo())
                && !turma.getCodigo().equalsIgnoreCase(dto.getCodigo());

        if (codigoEmUso) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Este código já está sendo utilizado por outra turma."
            );
        }

        turma.setNome(dto.getNome());
        turma.setCodigo(dto.getCodigo());
        turma.setSemestre(dto.getSemestre());

        Turma turmaAtualizada = turmaRepository.save(turma);

        return converterParaResponseDTO(turmaAtualizada);
    }

    // Excluir turma
    @Transactional
    public void excluirTurma(Long id) {

        Turma turma = turmaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Turma não encontrada."
                ));

        try {
            turmaRepository.delete(turma);
            turmaRepository.flush();

        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Não é possível excluir esta turma, pois existem registros vinculados a ela."
            );
        }
    }

    // Converter entidade para DTO de resposta
    private TurmaResponseDTO converterParaResponseDTO(Turma turma) {

        return new TurmaResponseDTO(
                turma.getId(),
                turma.getCodigo(),
                turma.getNome(),
                turma.getSemestre(),
                turma.getStatus().name()
        );
    }
}