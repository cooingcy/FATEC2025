package com.example.jdbc;

import com.example.dao.*;
import com.example.model.*;   


public class Main {
    public static void main(String[] args) {
        UsuarioDAO dao = new UsuarioDAO();

        dao.criarTabelaSeNecessario();


        // 1. Inserir 3 usuários
        System.out.println("=== INSERINDO USUÁRIOS ===");
        dao.inserir(new Usuario("Jose", "jose@email.com", 25));
        dao.inserir(new Usuario("Alberto", "alberto@email.com", 30));
        dao.inserir(new Usuario("Carlos", "carlos@email.com", 22));

        // 2. Listar todos os usuários
        System.out.println("\n=== LISTAGEM DE USUÁRIOS ===");
        dao.listarTodos().forEach(System.out::println);

        // 3. Buscar por email
        System.out.println("\n=== BUSCANDO POR EMAIL ===");
        Usuario usuarioBuscado = dao.buscarPorEmail("alberto@email.com");
        if (usuarioBuscado != null) {
            System.out.println("Encontrado: " + usuarioBuscado);
        } else {
            System.out.println("Usuário não encontrado.");
        }

        // 4. Atualizar idade
        System.out.println("\n=== ATUALIZANDO IDADE ===");
        System.out.println("Antes: " + dao.buscarPorEmail("jose@email.com"));
        dao.atualizarIdade("jose@email.com", 35);
        System.out.println("Depois: " + dao.buscarPorEmail("jose@email.com"));

        // 5. Deletar usuário
        System.out.println("\n=== DELETANDO USUÁRIO ===");
        dao.deletarPorEmail("carlos@email.com");

        // Confirmar remoção
        System.out.println("\n=== LISTAGEM FINAL ===");
        dao.listarTodos().forEach(System.out::println);
    }
}
