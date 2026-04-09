package com.Manu.Manu.controller;

import com.Manu.Manu.Model.ProdutoModel;
import com.Manu.Manu.service.ProdutosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

public class ProdutosController{
    @Controller
    @RestController
    @RequestMapping("/produtos")
    public class ProdutoController {

        @Autowired
        private ProdutosService.ProdutoServices produtoServices;

        @GetMapping
        public ResponseEntity<List<ProdutoModel>> findAll(){
            List<ProdutoModel> produtoLista = produtoServices.findAll();
            return ResponseEntity.ok().body(produtoLista);
        }

        @PostMapping
        public ResponseEntity<ProdutoModel> postMappping (@RequestBody ProdutoModel produtoModel) {
            ProdutoModel produto = produtoServices.criar(produtoModel);
            URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("{/id}").buildAndExpand(produtoModel.getId()).toUri();
            return ResponseEntity.ok().body(produto);
        }

        @GetMapping
        public Optional<List<ProdutoModel>> findById(Long id){
            Optional produto = produtoServices.findById(id);
            return ResponseEntity.ok().body(produto).getBody();
        }

        @DeleteMapping
        public ResponseEntity<?> deleteMapping (Long id){
            produtoServices.delete(id);
        }
    }

}
