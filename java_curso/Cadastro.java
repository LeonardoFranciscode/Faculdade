package java_curso;

import java.util.HashSet;
import java.util.Set;

public class Cadastro {

    String nome;
    int idade;
    String email;

    Cadastro(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

    public static void main(String[] args) {

        CadastroList cadastroList = new CadastroList();

        Cadastro cadastro1 = new Cadastro(
            "João", 25, "joao@email.com"
        );

        Cadastro cadastro2 = new Cadastro(
            "Maria", 27, "maria@email.com"
        );

        Cadastro cadastro3 = new Cadastro(
            "Pedro", 28, "pedro@email.com"
        );

        cadastroList.adicionarCadastro(cadastro1);
        cadastroList.adicionarCadastro(cadastro2);
        cadastroList.adicionarCadastro(cadastro3);

        cadastroList.listarCadastros();
    }
}


class CadastroList {

    private Set<Cadastro> cadastros;

    public CadastroList() {
        this.cadastros = new HashSet<>();
    }

    public void adicionarCadastro(Cadastro cadastro) {
        cadastros.add(cadastro);
    }

    public void listarCadastros() {

        for (Cadastro cadastro : cadastros) {

            System.out.println(
                "Nome: " + cadastro.nome +
                ", Idade: " + cadastro.idade +
                ", Email: " + cadastro.email
            );
        }
    }
}