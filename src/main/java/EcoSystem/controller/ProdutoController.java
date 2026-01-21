package EcoSystem.controller;

import EcoSystem.entidade.Produto;
import EcoSystem.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping("/listarTodos")
    public ResponseEntity<List<Produto>> findByAll(){
        return ResponseEntity.ok().body(produtoService.findByAll());
    }
}
