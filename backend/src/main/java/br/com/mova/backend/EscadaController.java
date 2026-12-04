package br.com.mova.backend;

import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class EscadaController {
    @GetMapping("/escadas")
    public List<String> listarEscadas() {
    return List.of("E01", "E02");
}
}