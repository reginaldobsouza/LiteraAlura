package br.com.alura.LiteraAlura.principal;

import br.com.alura.LiteraAlura.model.*;
import br.com.alura.LiteraAlura.repository.AutorRepository;
import br.com.alura.LiteraAlura.repository.LivroRepository;
import br.com.alura.LiteraAlura.service.ConsumoApi;
import br.com.alura.LiteraAlura.service.ConverteDados;
import org.springframework.stereotype.Component;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class Principal {
    private final Scanner leitura = new Scanner(System.in);
    private final ConsumoApi consumo = new ConsumoApi();
    private final ConverteDados conversor = new ConverteDados();
    private final String ENDERECO = "https://gutendex.com/books/?search=";

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    public Principal(LivroRepository livroRepository, AutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    public void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    *** BEM VINDO AO LITERALURA ***
                    
                    Escolha uma das opções abaixo:
                    
                    1- Buscar livro pelo título
                    2- Listar livros registrados
                    3- Listar autores registrados
                    4- Listar autores vivos em um determinado ano
                    5- Listar livros em um determinado idioma
                    
                    0 - Sair
                    """;

            System.out.println(menu);
            try {
                opcao = leitura.nextInt();
                leitura.nextLine(); // Limpar o buffer

                switch (opcao) {
                    case 1:
                        buscarLivroWeb();
                        break;
                    case 2:
                        listarLivrosRegistrados();
                        break;
                    case 3:
                        listarAutoresRegistrados();
                        break;
                    case 4:
                        listarAutoresVivosPorAno();
                        break;
                    case 5:
                        listarLivrosPorIdioma();
                        break;
                    case 0:
                        System.out.println("Saindo do sistema...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                leitura.nextLine(); // Limpar o buffer do scanner
            }
        }
    }

    private void buscarLivroWeb() {
        System.out.println("Digite o nome do livro que você deseja buscar:");
        var nomeLivro = leitura.nextLine();
        var json = consumo.obterDados(ENDERECO + nomeLivro.replace(" ", "+"));
        ResultadosBusca dadosBusca = conversor.obterDados(json, ResultadosBusca.class);

        Optional<DadosLivro> livroBuscado = dadosBusca.resultados().stream().findFirst();

        if (livroBuscado.isPresent()) {
            var dadosLivro = livroBuscado.get();

            // Verifica se o livro já existe no banco de dados
            Optional<Livro> livroExistente = livroRepository.findByTituloContainingIgnoreCase(dadosLivro.titulo());
            if (livroExistente.isPresent()) {
                System.out.println("O livro '" + livroExistente.get().getTitulo() + "' já está cadastrado no banco de dados.");
                return;
            }

            try {
                Livro livro = new Livro(dadosLivro);

                if (dadosLivro.autores() != null && !dadosLivro.autores().isEmpty()) {
                    DadosAutor dadosAutor = dadosLivro.autores().get(0);
                    Autor autor;
                    // Verifica se o autor já existe no banco
                    Optional<Autor> autorExistente = autorRepository.findByNomeContainingIgnoreCase(dadosAutor.nome());

                    if (autorExistente.isPresent()) {
                        autor = autorExistente.get();
                    } else {
                        autor = new Autor(dadosAutor);
                        autor = autorRepository.save(autor);
                    }
                    livro.setAutor(autor);

                    livroRepository.save(livro);
                    System.out.println("Livro salvo com sucesso!");
                    System.out.println(livro);

                } else {
                    System.out.println("Livro encontrado, mas sem autor associado. Não foi possível salvar.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Erro ao processar o livro (idioma não suportado pela aplicação): " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Erro inesperado ao salvar o livro: " + e.getMessage());
            }

        } else {
            System.out.println("Livro não encontrado!");
        }
    }

    private void listarLivrosRegistrados() {
        List<Livro> livros = livroRepository.findAll();
        livros.forEach(System.out::println);
    }

    private void listarAutoresRegistrados() {
        List<Autor> autores = autorRepository.findAll();
        autores.forEach(System.out::println);
    }

    private void listarAutoresVivosPorAno() {
        System.out.println("Digite o ano para pesquisar autores vivos:");
        int ano = leitura.nextInt();
        leitura.nextLine();
        List<Autor> autores = autorRepository.findAutoresVivosNoAno(ano);
        autores.forEach(System.out::println);
    }

    private void listarLivrosPorIdioma() {
        System.out.println("Digite o idioma para busca (ex: pt, en, fr, es):");
        var sigla = leitura.nextLine();
        try {
            Idioma idioma = Idioma.fromString(sigla);
            List<Livro> livros = livroRepository.findByIdioma(idioma);
            livros.forEach(System.out::println);
        } catch (IllegalArgumentException e) {
            System.out.println("Idioma inválido. " + e.getMessage());
        }
    }
}