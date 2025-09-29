package com.example.Aula_de_spring_5.service;

import com.example.Aula_de_spring_5.model.Usuario;
import com.example.Aula_de_spring_5.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UsuarioService {


    @Autowired // faz o papel do construtor
   private UsuarioRepository usuarioRepository;


    //consulta no banco de dados
    public List<Usuario> listarUsuarios(){
        return usuarioRepository.findAll();
    }

    //salvar no banco de dados
    public Usuario salvar(Usuario usuario){
        if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()){
            throw new RuntimeException("Usuário já existe");
        }

        //so executa se n encontrar o email
        return usuarioRepository.save(usuario);

    }

    // update

    public Usuario atualizar(UUID id, Usuario usuario){
        if (!usuarioRepository.existsById(id)){
            throw new RuntimeException("Usuario não encontrado");
        }
        usuario.setId(id);
        return usuarioRepository.save(usuario);
    }

    // delete
    public void excluir(UUID id){
        if (!usuarioRepository.existsById(id)){
            throw new RuntimeException("Usuario não encontrado");
        }
        usuarioRepository.deleteById(id);
    }


}
