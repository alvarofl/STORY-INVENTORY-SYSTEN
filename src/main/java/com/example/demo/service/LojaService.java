
package com.example.service;

import com.example.model.LojaModel;
import com.example.repository.LojaRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class LojaService {

    private final LojaRepository lojaRepository;

    public LojaService(LojaRepository lojaRepository) {
        this.lojaRepository = lojaRepository;
    }

    public LojaModel cadastrar(LojaModel loja) {

        validarCnpj(loja.getCnpj());

        String cnpj = normalizarCnpj(loja.getCnpj());

        if (lojaRepository.existsByCnpj(cnpj)) {
            throw new IllegalArgumentException(
                "Já existe uma loja cadastrada com este CNPJ."
            );
        }

        loja.setCnpj(cnpj);

        return lojaRepository.save(loja);
    }

    @Transactional(readOnly = true)
    public Optional<LojaModel> buscarPorId(Long id) {
        return lojaRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<LojaModel> buscarPorCnpj(String cnpj) {

        validarCnpj(cnpj);

        return lojaRepository.findByCnpj(
            normalizarCnpj(cnpj)
        );
    }

    private void validarCnpj(String cnpj) {

        if (cnpj == null || cnpj.isBlank()) {
            throw new IllegalArgumentException(
                "O CNPJ é obrigatório."
            );
        }

        String cnpjNormalizado = normalizarCnpj(cnpj);

        if (!cnpjNormalizado.matches("\\d{14}")) {
            throw new IllegalArgumentException(
                "O CNPJ deve possuir 14 dígitos."
            );
        }
    }

    private String normalizarCnpj(String cnpj) {
        return cnpj.replaceAll("\\D", "");
    }
}
