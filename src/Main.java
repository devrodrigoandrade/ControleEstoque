import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Produto> produtos = new ArrayList<>();

        int opcao;

        do {

            System.out.println("\n===== CONTROLE DE ESTOQUE =====");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Listar Produtos");
            System.out.println("3 - Buscar Produto");
            System.out.println("4 - Entrada de Estoque");
            System.out.println("5 - Saída de Estoque");
            System.out.println("6 - Remover Produto");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Código: ");
                    String codigo = scanner.nextLine();

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Preço: ");
                    double preco = scanner.nextDouble();

                    System.out.print("Quantidade: ");
                    int quantidade = scanner.nextInt();
                    scanner.nextLine();

                    Produto produto = new Produto(
                            codigo,
                            nome,
                            preco,
                            quantidade
                    );

                    produtos.add(produto);

                    System.out.println("Produto cadastrado com sucesso!");
                    break;

                case 2:

                    if (produtos.isEmpty()) {

                        System.out.println("Nenhum produto cadastrado.");

                    } else {

                        System.out.println("\n===== PRODUTOS CADASTRADOS =====");

                        for (Produto p : produtos) {

                            System.out.println(p);
                            System.out.println("--------------------");

                        }
                    }

                    break;

                case 3:

                    System.out.print("Digite o código do produto: ");
                    String codigoBusca = scanner.nextLine();

                    boolean encontrado = false;

                    for (Produto p : produtos) {

                        if (p.getCodigo().equalsIgnoreCase(codigoBusca)) {

                            System.out.println("\nProduto encontrado:");
                            System.out.println(p);

                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {

                        System.out.println("Produto não encontrado.");
                    }

                    break;

                case 4:

                    System.out.print("Código do produto: ");
                    String codigoEntrada = scanner.nextLine();

                    boolean entradaRealizada = false;

                    for (Produto p : produtos) {

                        if (p.getCodigo().equalsIgnoreCase(codigoEntrada)) {

                            System.out.print("Quantidade para adicionar: ");
                            int qtdEntrada = scanner.nextInt();
                            scanner.nextLine();

                            p.adicionarEstoque(qtdEntrada);

                            System.out.println("Estoque atualizado com sucesso!");

                            entradaRealizada = true;
                            break;
                        }
                    }

                    if (!entradaRealizada) {

                        System.out.println("Produto não encontrado.");
                    }

                    break;

                case 5:

                    System.out.print("Código do produto: ");
                    String codigoSaida = scanner.nextLine();

                    boolean saidaRealizada = false;

                    for (Produto p : produtos) {

                        if (p.getCodigo().equalsIgnoreCase(codigoSaida)) {

                            System.out.print("Quantidade para remover: ");
                            int qtdSaida = scanner.nextInt();
                            scanner.nextLine();

                            if (qtdSaida <= p.getQuantidade()) {

                                p.removerEstoque(qtdSaida);

                                System.out.println("Saída registrada com sucesso!");

                            } else {

                                System.out.println("Estoque insuficiente.");
                            }

                            saidaRealizada = true;
                            break;
                        }
                    }

                    if (!saidaRealizada) {

                        System.out.println("Produto não encontrado.");
                    }

                    break;

                case 6:

                    System.out.print("Código do produto para remover: ");
                    String codigoRemover = scanner.nextLine();

                    boolean removido = false;

                    for (int i = 0; i < produtos.size(); i++) {

                        if (produtos.get(i).getCodigo().equalsIgnoreCase(codigoRemover)) {

                            produtos.remove(i);

                            System.out.println("Produto removido com sucesso!");

                            removido = true;
                            break;
                        }
                    }

                    if (!removido) {

                        System.out.println("Produto não encontrado.");
                    }

                    break;

                case 7:

                    System.out.println("Sistema encerrado.");
                    break;

                default:

                    System.out.println("Opção inválida.");
            }

        } while (opcao != 7);

        scanner.close();
    }
}