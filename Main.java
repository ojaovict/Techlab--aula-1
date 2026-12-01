import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AtivoTI servidor = new AtivoTI();

        servidor.setId(101);
        servidor.setCodigoPatrimonio("PAT-001");
        servidor.setModelo("Servidor Dell PowerEdge");
        servidor.setDataAquisicao("2023-05-10");
        servidor.setStatus("Disponível");

        ChamadoSuporte chamado = new ChamadoSuporte();

        chamado.setId(1);
        chamado.setTitulo("Falha Critica de Hardware");
        chamado.setDescricao("Servidor apresentando falhas.");
        chamado.setDataAbertura("2026-12-01");
        chamado.setAtivoRelacionado(servidor);

        System.out.println("===== TESTE DE ENCAPSULAMENTO =====");

        servidor.setStatus("Quebrado");
        chamado.setAtivoRelacionado(null);

        chamado.exibirDetalhes();

        System.out.println("\n===== TESTE DE PRIORIDADE ALTA =====");

        chamado.setPrioridade("ALTA");

        chamado.exibirDetalhes();

        // Desafio 2: Cadastro via teclado

        int opcao;

        do {
            System.out.println("\n===== TECHLAB INVENTORY =====");
            System.out.println("1 - Cadastrar ativo");
            System.out.println("2 - Exibir ativo cadastrado");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    AtivoTI novoAtivo = new AtivoTI();

                    System.out.print("Digite o ID: ");
                    novoAtivo.setId(scanner.nextInt());
                    scanner.nextLine();

                    System.out.print("Codigo do patrimonio: ");
                    novoAtivo.setCodigoPatrimonio(
                        scanner.nextLine()
                    );

                    System.out.print("Modelo: ");
                    novoAtivo.setModelo(scanner.nextLine());

                    System.out.print("Data de aquisicao: ");
                    novoAtivo.setDataAquisicao(
                        scanner.nextLine()
                    );

                    System.out.println("Status:");
                    System.out.println("1 - Disponível");
                    System.out.println("2 - Em Uso");
                    System.out.println("3 - Manutenção");

                    System.out.print("Escolha: ");
                    int escolhaStatus = scanner.nextInt();
                    scanner.nextLine();

                    switch (escolhaStatus) {
                        case 1:
                            novoAtivo.setStatus("Disponível");
                            break;

                        case 2:
                            novoAtivo.setStatus("Em Uso");
                            break;

                        case 3:
                            novoAtivo.setStatus("Manutenção");
                            break;

                        default:
                            System.out.println("Status invalido.");
                    }

                    System.out.println("\nAtivo cadastrado:");
                    novoAtivo.exibirDetalhes();

                    break;

                case 2:
                    servidor.exibirDetalhes();
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opcao invalida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}