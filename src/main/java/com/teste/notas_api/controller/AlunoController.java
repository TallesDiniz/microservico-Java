package com.teste.notas_api.controller;

import com.teste.notas_api.dto.AlunoRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AlunoController {

    @PostMapping("/media")
    public ResponseEntity<Map<String, String>> calcularMedia(@RequestBody AlunoRequest aluno) {
        double media = (aluno.getNota1() + aluno.getNota2()) / 2;
        String mensagem;

        if(media > 5) {
            mensagem = "Parabéns aluno: " + aluno.getNome() + ", você está aprovado";
        }else if (media < 5){
            mensagem = "Aluno: " + aluno.getNome() + ", reprovado!";
        } else {
            mensagem = "Aluno: " + aluno.getNome() + ", não atingiu a nota de corte, reprovado";
        }

        return ResponseEntity.ok(Map.of("mensagem", mensagem));

    }

    @GetMapping("/data-hora")
    public ResponseEntity<Map<String, String>> getDataHora() {

        String dataHora = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));

        return ResponseEntity.ok(Map.of("dataHora", dataHora));
    }

}
