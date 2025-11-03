package br.com.cotiinformatica.services;


import br.com.cotiinformatica.dtos.CategoriaResponse;
import br.com.cotiinformatica.repositories.CategoriaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoriaService {
    @Autowired //injeção de dependencia
    private CategoriaRepository categoriaRepository;

    public List<CategoriaResponse> consultar(){

        //Criando um objeto da classe ModelMapper
        var modelMapper = new ModelMapper();


        //criando uma lista vazia
        var lista = new ArrayList<CategoriaResponse>();

        //percorrer a consulta na banco de dados
        for(var categoria : categoriaRepository.findAll()){

            lista.add(modelMapper.map(categoria, CategoriaResponse.class));


            // Criando um objeto da classe response (DTO)
            // var response = new CategoriaResponse();
             // response.setId( categoria.getId() ); //preenchenado o id
            // response.setNome(categoria.getNome());//preenchendo o nome
             // lista.add( response ); //adicionando o dto na lista

        }
        return lista; // retornado a lista
    }

}
