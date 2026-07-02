package Agropacayales.valleGrande.rest;
import Agropacayales.valleGrande.dto.request.MatriculaRequestDto;
import Agropacayales.valleGrande.model.MatriculaCabecera;
import Agropacayales.valleGrande.service.MatriculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/matriculas")
@CrossOrigin
public class MatriculaController {
    @Autowired MatriculaService service;

    @PostMapping
    public ResponseEntity<MatriculaCabecera> registrar(@RequestBody MatriculaRequestDto req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrar(req));
    }

    @GetMapping
    public ResponseEntity<List<MatriculaCabecera>> listar() {
        return ResponseEntity.ok(service.listarActivas());
    }

    @PatchMapping("/{id}/eliminar")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminarLogico(id);
        return ResponseEntity.noContent().build();
    }
}
