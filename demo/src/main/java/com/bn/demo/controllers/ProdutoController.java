package com.bn.demo.controllers;

import com.bn.demo.models.ProdutoModel;
import com.bn.demo.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController // Anotação que define o tipo da classe, controller é onde o endpoint é definido
@RequestMapping(path = "/produtos") // Define o caminho para a requisição
public class ProdutoController {

    @Autowired // Injeta automaticamente as dependências necessarias
    private ProdutoService produtoService;

    @GetMapping // Define o tipo de requisição (usado normalmente para consulta)
        public ResponseEntity<List<ProdutoModel> > buscarTodosOsProdutos(){
          List<ProdutoModel> requeste = produtoService.buscarTodosProdutos();
        return ResponseEntity.ok().body(requeste);
    }

    @PostMapping // Define o tipo de requisição (usado normalmente para criar)
    public ResponseEntity <ProdutoModel> criarProdutos(@RequestBody ProdutoModel produtoModel ){ //indica que a variavel vai vir no body da request
        ProdutoModel requeste = produtoService.criarProduto(produtoModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{id}").buildAndExpand(produtoModel.getId())
                .toUri();
        return  ResponseEntity.created(uri).body(requeste);
    }

    @DeleteMapping("/{id}") // Define o tipo de requisição (usado normalmente para deletar)
    public ResponseEntity<?> deletarProdutos(@PathVariable Long id){ // Idincia que a variavel virá no caminho do endpoint como localhost:8080/produtos/1 o 1 é o path variable
        produtoService.deletarProduto(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}") // Define o tipo de requisição (usado normalmente para consulta)
    public Optional<ProdutoModel> buscarProdutoPorId(@PathVariable Long id){
        return  produtoService.buscarProdutoId(id);
    }

    @PutMapping("/{id}") // // Define o tipo de requisição (usado normalmente para atualização)
    public ResponseEntity <ProdutoModel> atualizarProdutos(@PathVariable Long id, @RequestBody ProdutoModel ProdutoModel){ // aqui no uso de ambos indica, que a variavel id vem no path e o produto no body da request
        ProdutoModel requeste = produtoService.atualizarProduto(id, ProdutoModel);
        return  ResponseEntity.ok().body(requeste);

    }








}
