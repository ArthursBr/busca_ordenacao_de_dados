import methods.LeituraBusca;
import methods.LeituraOrdenar;
import methods.Filme;

import javax.swing.*;
import java.util.Scanner;

import static Objetos.leituraVetor.exibirListaFilmes;
import static Objetos.leituraVetor.lerArquivoCSV;


public class Main {
    public static void main(String[] args) {
        int opcao;
        Scanner sc = new Scanner(System.in);
        Filme[] filmes = null;

        System.out.println("Qual arquivo você deseja alocar?");
        System.out.println("1. Alocar Lista 100");
        System.out.println("2. Arquivo Lista 1000");
        System.out.println("3. Arquivo Lista 10000");
        System.out.println("4. Arquivo Lista 100000");
        System.out.print("5. Arquivo Lista 500000\n> ");

        try {
            opcao = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Erro: Digite apenas números!");
            sc.close();
            return;
        }

        switch (opcao) {
            case 1:
                filmes = lerArquivoCSV("src/arquivos/Filmes_100L.csv", 100);
                break;
            case 2:
                filmes = lerArquivoCSV("src/arquivos/Filmes_1k.csv", 1000);
                break;
            case 3:
                filmes = lerArquivoCSV("src/arquivos/Filmes_10k.csv", 10000);
                break;
            case 4:
                filmes = lerArquivoCSV("src/arquivos/Filmes_100k.csv", 100000);
                break;
            case 5:
                filmes = lerArquivoCSV("src/arquivos/Filmes_500k.csv", 500000);
                break;
            case 6:
                SwingUtilities.invokeLater(() -> {
                    TempoOrdenacaoGraficoColuna grafico = new TempoOrdenacaoGraficoColuna("Comparação de Algoritmos");
                    grafico.setSize(900, 600);
                    grafico.setLocationRelativeTo(null);
                    grafico.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
                    grafico.setVisible(true);
                });
            default:
                System.out.println("Opção inválida!");
                sc.close();
                return;
        }

        if (filmes != null) {
            System.out.println("Arquivo carregado com sucesso!");

            System.out.println("Defina o método:");
            System.out.print("[1] Buscar\n[2] Ordenar\n[3] Gerar Gráficos de Ordenacao\n[4]Tempo de Execucao vs. Tamanho do Conjunto de Dados\n[5]Numero de Comparacoes vs. Tamanho do Conjunto de Dados\n[6]Desempenho da Arvore BST vs.Arvore AVL> ");

            try {
                opcao = sc.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("Erro: Digite apenas números!");
                sc.close();
                return;
            }
            exibirListaFilmes(filmes);

            switch (opcao) {
                case 1:
                    LeituraBusca.organizarArquivo(filmes);
                    break;
                case 2:
                    LeituraOrdenar.organizarArquivo(filmes);
                    break;
                case 3:
                    System.out.println("Iniciando geração de gráficos...");
                    SwingUtilities.invokeLater(() -> {
                        TempoOrdenacaoGraficoColuna grafico = new TempoOrdenacaoGraficoColuna("Comparação de Algoritmos");
                        grafico.setSize(900, 600);
                        grafico.setLocationRelativeTo(null);
                        grafico.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
                        grafico.setVisible(true);
                    });
                    break;
                case 4:
                    SwingUtilities.invokeLater(() -> {
                        BuscaGrafico grafico = new BuscaGrafico("Comparação de Buscas");
                        grafico.setSize(900, 600);
                        grafico.setLocationRelativeTo(null);
                        grafico.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
                        grafico.setVisible(true);
                    });
                    break;
                case 5:
                    SwingUtilities.invokeLater(() -> {
                        ComparacoesGrafico grafico = new ComparacoesGrafico("Comparação de Comparações");
                        grafico.setSize(900, 600);
                        grafico.setLocationRelativeTo(null);
                        grafico.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
                        grafico.setVisible(true);
                    });
                    break;
                case 6:
                    SwingUtilities.invokeLater(() -> {
                        AlturaArvores grafico = new AlturaArvores("Altura BST vs AVL");
                        grafico.setSize(900, 600);
                        grafico.setLocationRelativeTo(null);
                        grafico.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
                        grafico.setVisible(true);
                    });
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } else {
            System.out.println("Erro ao carregar o arquivo!");
        }
    }
}