package com.cotacao.algodao.algodao_brasil.controller;

import com.cotacao.algodao.algodao_brasil.Algodao;
import com.cotacao.algodao.algodao_brasil.Estados;
import com.cotacao.algodao.algodao_brasil.TipoDoAlgodao;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/algodao")
public class AlgodaoController {
    private final List<Algodao> algodao;

    public AlgodaoController() {
        this.algodao = new ArrayList<>();
        algodao.add(new Algodao(TipoDoAlgodao.Tipo_31_4, 130.77, Estados.AL));
        algodao.add(new Algodao(TipoDoAlgodao.Tipo_41_4, 120.10, Estados.SP));
    }

    @GetMapping
    public List<Algodao> retornarAlgodao(){
        return algodao;
    }

    @PostMapping
    public void adicionarCotacao(@RequestBody Algodao novaCotacao){
        algodao.add(novaCotacao);
    }

    @PutMapping("/{indice}")
    public void atualizarCotacao(
            @PathVariable("indice") int indice,
            @RequestBody Algodao algodaoAtualizado
    ) {
        algodao.set(indice, algodaoAtualizado);
    }

    @DeleteMapping("/{indice}")
    public void removerCotacao(@PathVariable("indice") int indice) {
        algodao.remove(indice);
    }

}
