package com.Manu.Manu.service;

import com.Manu.Manu.Model.ProdutoModel;
import com.Manu.Manu.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

public class ProdutosService {
    @Service
    public class ProdutoServices {

        @Autowired
        private ProdutoRepository produtoRepository;

        public List<ProdutoModel> findAll() {
            return produtoRepository.findAll();
        }

        public ProdutoModel criar(ProdutoModel produtoModel) {
            return produtoRepository.save(produtoModel);
        }

        public Optional findById(Long id) {
            return produtoRepository.findById(id);
        }

        public void delete(Long id) {
            produtoRepository.deleteById(id);
        }

        public ProdutoModel atualizar(ProdutoModel produtoModel, Long id) {
            ProdutoModel model = produtoRepository.findById(id).get();
            model.setNome(produtoModel.getNome());
            return produtoRepository.save(model);
        }




    }
}
