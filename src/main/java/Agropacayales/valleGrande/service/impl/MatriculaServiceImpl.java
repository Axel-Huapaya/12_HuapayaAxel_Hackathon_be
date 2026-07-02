package Agropacayales.valleGrande.service.impl;
import Agropacayales.valleGrande.dto.request.MatriculaRequestDto;
import Agropacayales.valleGrande.exception.BusinessValidationException;
import Agropacayales.valleGrande.model.*;
import Agropacayales.valleGrande.repository.*;
import Agropacayales.valleGrande.service.MatriculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MatriculaServiceImpl implements MatriculaService {

    @Autowired MatriculaCabeceraRepository cabeceraRepo;
    @Autowired EstudianteRepository estudianteRepo;
    @Autowired CarreraRepository carreraRepo;
    @Autowired SedeRepository sedeRepo;
    @Autowired PromotorRepository promotorRepo;
    @Autowired CarreraCursoDocenteRepository ccdRepo;

    @Override @Transactional
    public MatriculaCabecera registrar(MatriculaRequestDto req) {
        if (cabeceraRepo.existsByEstudianteIdEstudianteAndCarreraIdCarreraAndPeriodoAndDeletedAtIsNull(
                req.getIdEstudiante(), req.getIdCarrera(), req.getPeriodo())) {
            throw new BusinessValidationException("El estudiante ya se encuentra matriculado en esta carrera");
        }

        MatriculaCabecera m = new MatriculaCabecera();
        m.setEstudiante(estudianteRepo.findById(req.getIdEstudiante())
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado")));
        m.setCarrera(carreraRepo.findById(req.getIdCarrera())
                .orElseThrow(() -> new RuntimeException("Carrera no encontrada")));
        m.setSede(sedeRepo.findById(req.getIdSede())
                .orElseThrow(() -> new RuntimeException("Sede no encontrada")));
        m.setPromotor(promotorRepo.findById(req.getIdPromotor())
                .orElseThrow(() -> new RuntimeException("Código de promotor obligatorio e inválido")));
        m.setPeriodo(req.getPeriodo());
        m.setMontoPago(req.getMontoPago());

        List<MatriculaDetalle> detalles = req.getIdsCcd().stream().map(idCcd -> {
            MatriculaDetalle d = new MatriculaDetalle();
            d.setMatricula(m);
            d.setCcd(ccdRepo.findById(idCcd)
                    .orElseThrow(() -> new RuntimeException("Curso no encontrado")));
            return d;
        }).collect(Collectors.toList());
        m.setDetalles(detalles);

        return cabeceraRepo.save(m);
    }

    @Override @Transactional
    public void eliminarLogico(Integer id) {
        MatriculaCabecera m = cabeceraRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Matrícula no encontrada"));
        m.setDeletedAt(LocalDateTime.now());
        cabeceraRepo.save(m);
    }

    @Override
    public List<MatriculaCabecera> listarActivas() {
        return cabeceraRepo.findAll().stream()
                .filter(m -> m.getDeletedAt() == null)
                .collect(Collectors.toList());
    }
}
