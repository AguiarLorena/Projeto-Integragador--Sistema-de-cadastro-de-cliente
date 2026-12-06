import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Sistema de Cadastro de Clientes e Contatos
 * Funcionalidade: Carregar e exibir dados de arquivos CSV
 *
 *
 * Estrutura de dados:
 * - Matriz de Clientes: String[linhas][8 colunas]
 * - Matriz de Contatos: String[linhas][5 colunas]
 */
public class SistemaDeCadastro {

    /**
     * Método principal
     */
    public static void main(String[] args) {
        // Matrizes criadas localmente (não são globais)
        String[][] matrizClientes = carregarClientesCSV(); // TEMPORÁRIO: só para teste
        String[][] matrizContatos = carregarContatosCSV(); // TEMPORÁRIO: só para teste

        System.out.println("================================================");
        System.out.println(" SISTEMA DE CADASTRO DE CLIENTES e CONTATOS ");
        System.out.println("========================================");

        // Passa as matrizes para o menu principal
        menuPrincipal(matrizClientes, matrizContatos);

        System.out.println("\nSistema encerrado. Até logo!");
    }

    // ========== MENU ==========

    /**
     * Menu Principal
     * Permite acessar os módulos de clientes, contatos e relatórios
     */
    private static void menuPrincipal(String[][] matrizClientes, String[][] matrizContatos) {
        int opcao = -1;
        Scanner scanner = new Scanner(System.in);

        while (opcao != 0) {
            System.out.println("\n========== MENU PRINCIPAL ==========");
            System.out.println("1 - Gerenciar clientes");
            System.out.println("2 - Gerenciar contatos");
            System.out.println("3 - Relatórios");
            System.out.println("0 - Sair");
            System.out.println("====================================");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1: {
                        int opcaoCliente = -1;

                        while (opcaoCliente != 0) {
                            opcaoCliente = menuClientes(scanner);

                            switch (opcaoCliente) {
                                case 1:
                                    matrizClientes = incluirCliente(scanner, matrizClientes);
                                    break;

                                case 2:
                                    listarClientesTabela(matrizClientes);
                                    break;

                                case 3:
                                    consultarCliente(scanner, matrizClientes);
                                    break;

                                case 4:
                                    alterarCliente(scanner, matrizClientes);
                                    break;

                                case 5:
                                    matrizClientes = apagarCliente(scanner, matrizClientes);
                                    matrizContatos = removerContatosSemCliente(matrizContatos, matrizClientes);
                                    break;

                                case 6:
                                    ordenarClientesPorNome(matrizClientes);
                                    break;

                                case 0:
                                    break; // volta ao menu principal

                                case -1:
                                    break; // entrada inválida, a mensagem já foi mostrada

                                default:
                                    System.out.println("\nOpção inválida! Tente novamente.");
                            }
                        }
                        break;
                    }

                    case 2: {
                        int opcaoContato = -1;

                        while (opcaoContato != 0) {
                            opcaoContato = menuContatos(scanner);

                            switch (opcaoContato) {
                                case 1:
                                    matrizContatos = incluirContato(scanner, matrizClientes, matrizContatos);
                                    break;

                                case 2:
                                    listarContatosTabela(matrizContatos, matrizClientes);
                                    break;

                                case 3:
                                    listarContatosPorCliente(scanner, matrizContatos, matrizClientes);
                                    break;

                                case 4:
                                    alterarContato(scanner, matrizContatos, matrizClientes);
                                    break;

                                case 5:
                                    matrizContatos = apagarContato(scanner, matrizContatos, matrizClientes);
                                    break;

                                case 0:
                                    break; // volta ao menu principal

                                case -1:
                                    break; // entrada inválida, a mensagem já foi mostrada

                                default:
                                    System.out.println("\nOpção inválida! Tente novamente.");
                            }
                        }
                        break;
                    }

                    case 3: {
                        int opcaoRelatorio = -1;

                        while (opcaoRelatorio != 0) {
                            opcaoRelatorio = menuRelatorios(scanner);

                            switch (opcaoRelatorio) {
                                case 1:
                                    relatorioClientesTotalContatos(matrizClientes, matrizContatos);
                                    break;

                                case 2:
                                    relatorioSumarizacao(matrizClientes, matrizContatos);
                                    break;

                                case 0:
                                    break; // volta ao menu principal

                                case -1:
                                    break; // entrada inválida, a mensagem já foi mostrada

                                default:
                                    System.out.println("\nOpção inválida! Tente novamente.");
                            }
                        }
                        break;
                    }

                    case 0:
                        System.out.println("\nEncerrando sistema...");
                        break;

                    default:
                        System.out.println("\nOpção inválida! Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("\nEntrada inválida! Digite apenas números.");
                opcao = -1;
            }
        }

        scanner.close();

    }

    /**
     * Menu de Clientes
     * Mostra as opções e devolve o número digitado (-1 se for inválido)
     */
    private static int menuClientes(Scanner scanner) {
        System.out.println("\n========== GERENCIAR CLIENTES ==========");
        System.out.println("1 - Incluir cliente");
        System.out.println("2 - Listar clientes (todos os clientes)");
        System.out.println("3 - Consultar cliente por código");
        System.out.println("4 - Alterar cliente");
        System.out.println("5 - Apagar cliente");
        System.out.println("6 - Ordenar por nome");
        System.out.println("0 - Voltar");
        System.out.println("========================================");
        System.out.print("Escolha uma opção: ");

        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("\nEntrada inválida! Digite apenas números.");
            return -1;
        }
    }

    /**
     * Menu de Contatos
     * Mostra as opções e devolve o número digitado (-1 se for inválido)
     */
    private static int menuContatos(Scanner scanner) {
        System.out.println("\n========== GERENCIAR CONTATOS ==========");
        System.out.println("1 - Incluir contato");
        System.out.println("2 - Listar contatos (todos os clientes)");
        System.out.println("3 - Listar contatos de um cliente");
        System.out.println("4 - Alterar contato");
        System.out.println("5 - Apagar contato");
        System.out.println("0 - Voltar");
        System.out.println("========================================");
        System.out.print("Escolha uma opção: ");

        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("\nEntrada inválida! Digite apenas números.");
            return -1;
        }
    }

    /**
     * Menu de Relatórios
     * Mostra as opções e devolve o número digitado (-1 se for inválido)
     */
    private static int menuRelatorios(Scanner scanner) {
        System.out.println("\n========== RELATÓRIOS ==========");
        System.out.println("1 - Clientes e total de contatos");
        System.out.println("2 - Sumarização");
        System.out.println("0 - Voltar");
        System.out.println("================================");
        System.out.print("Escolha uma opção: ");

        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("\nEntrada inválida! Digite apenas números.");
            return -1;
        }
    }

    // ========== FUNÇÕES DE CARREGAMENTO DE DADOS ==========

    /**
     * Carrega clientes do arquivo clientes.csv
     * Formato: codigo,nome,cpf_cnpj,data_nascimento,sexo,cidade,estado,status
     */
    private static String[][] carregarClientesCSV() {
        String arquivo = "clientes.csv";
        String[][] matrizClientes = new String[0][8];
        int contador = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            boolean primeiraLinha = true;

            while ((linha = br.readLine()) != null) {
                // Pula o cabeçalho
                if (primeiraLinha) {
                    primeiraLinha = false;
                    continue;
                }

                // Divide a linha por vírgula
                String[] dados = linha.split(",");

                if (dados.length >= 8) {
                    // Aumenta a matriz em 1 linha
                    matrizClientes = aumentarMatrizClientes(matrizClientes);
                    int indice = matrizClientes.length - 1;

                    // Preenche a nova linha com os dados do CSV
                    matrizClientes[indice][0] = dados[0].trim(); // codigo
                    matrizClientes[indice][1] = dados[1].trim(); // nome
                    matrizClientes[indice][2] = dados[2].trim(); // cpf_cnpj
                    matrizClientes[indice][3] = dados[3].trim(); // data_nascimento
                    matrizClientes[indice][4] = dados[4].trim(); // sexo
                    matrizClientes[indice][5] = dados[5].trim(); // cidade
                    matrizClientes[indice][6] = dados[6].trim(); // estado
                    matrizClientes[indice][7] = dados[7].trim().toUpperCase(); // status

                    contador++;
                }
            }

            System.out.println("✓ " + contador + " clientes foram carregados do arquivo.");

        } catch (IOException e) {
            System.out.println("\n✗ Erro ao ler arquivo " + arquivo + ": " + e.getMessage());
            System.out.println("Certifique-se de que o arquivo existe no diretório do projeto.");
        }

        return matrizClientes;
    }

    /**
     * Carrega contatos do arquivo contatos.csv
     * Formato: codigo_contato,codigo_cliente,tipo,valor,status
     */
    private static String[][] carregarContatosCSV() {
        String arquivo = "contatos.csv";
        String[][] matrizContatos = new String[0][5];
        int contador = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            boolean primeiraLinha = true;

            while ((linha = br.readLine()) != null) {
                // Pula o cabeçalho
                if (primeiraLinha) {
                    primeiraLinha = false;
                    continue;
                }

                // Divide a linha por vírgula
                String[] dados = linha.split(",");

                if (dados.length >= 5) {
                    // Aumenta a matriz em 1 linha
                    matrizContatos = aumentarMatrizContatos(matrizContatos);
                    int indice = matrizContatos.length - 1;

                    // Preenche a nova linha com os dados do CSV
                    matrizContatos[indice][0] = dados[0].trim(); // codigo_contato
                    matrizContatos[indice][1] = dados[1].trim(); // codigo_cliente
                    matrizContatos[indice][2] = dados[2].trim(); // tipo
                    matrizContatos[indice][3] = dados[3].trim(); // valor
                    matrizContatos[indice][4] = dados[4].trim().toUpperCase(); // status

                    contador++;
                }
            }

            System.out.println("✓ " + contador + " contatos foram carregados do arquivo.");

        } catch (IOException e) {
            System.out.println("\n✗ Erro ao ler arquivo " + arquivo + ": " + e.getMessage());
            System.out.println("Certifique-se de que o arquivo existe no diretório do projeto.");
        }

        return matrizContatos;
    }

    // ========== FUNÇÕES DE MANIPULAÇÃO DE MATRIZES ==========

    /**
     * Aumenta a matriz de clientes em 1 linha
     * Cria uma nova matriz com uma linha a mais e copia os dados existentes
     */
    private static String[][] aumentarMatrizClientes(String[][] matrizClientes) {

        String[][] novaMatriz = new String[matrizClientes.length + 1][8];

        for (int i = 0; i < matrizClientes.length; i++) {
            for (int j = 0; j < 8; j++) {
                novaMatriz[i][j] = matrizClientes[i][j];
            }
        }

        return novaMatriz;
    }

    /**
     * Aumenta a matriz de contatos em 1 linha
     * Cria uma nova matriz com uma linha a mais e copia os dados existentes
     */
    private static String[][] aumentarMatrizContatos(String[][] matrizContatos) {

        String[][] novaMatriz = new String[matrizContatos.length + 1][5];

        for (int i = 0; i < matrizContatos.length; i++) {
            for (int j = 0; j < 5; j++) {
                novaMatriz[i][j] = matrizContatos[i][j];
            }
        }

        return novaMatriz;
    }

    // ========== FUNÇÕES DE CLIENTES ==========

    /**
     * Inclui um novo cliente
     * O código é gerado automaticamente: maior código da matriz + 1
     * Devolve a matriz com o cliente novo
     */
    private static String[][] incluirCliente(Scanner scanner, String[][] matrizClientes) {
        System.out.println("\n========== INCLUIR CLIENTE ==========");

        // 1) Acha o maior código que já existe na coluna 0
        int maior = 0;
        for (int i = 0; i < matrizClientes.length; i++) {
            int codigoAtual = Integer.parseInt(matrizClientes[i][0]);
            if (codigoAtual > maior) {
                maior = codigoAtual;
            }
        }

        // 2) O código do novo cliente é o maior + 1
        int novoCodigo = maior + 1;

        // 3) Pede os dados do cliente
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF ou CNPJ: ");
        String cpfCnpj = scanner.nextLine();

        System.out.print("Data de nascimento (dd/mm/aaaa): ");
        String nascimento = scanner.nextLine();

        System.out.print("Sexo (M/F): ");
        String sexo = scanner.nextLine();

        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();

        System.out.print("Estado (ex.: SP): ");
        String estado = scanner.nextLine();

        System.out.print("Status (ATIVO/INATIVO): ");
        String status = scanner.nextLine().toUpperCase();

        // 4) Ganha uma linha nova na matriz e preenche a última linha
        matrizClientes = aumentarMatrizClientes(matrizClientes);
        int indice = matrizClientes.length - 1;

        matrizClientes[indice][0] = String.valueOf(novoCodigo);
        matrizClientes[indice][1] = nome;
        matrizClientes[indice][2] = cpfCnpj;
        matrizClientes[indice][3] = nascimento;
        matrizClientes[indice][4] = sexo;
        matrizClientes[indice][5] = cidade;
        matrizClientes[indice][6] = estado;
        matrizClientes[indice][7] = status;

        // 5) Confirma e devolve a matriz nova
        System.out.println("\nCliente incluído com sucesso! Código: " + novoCodigo);

        return matrizClientes;
    }

    /**
     * Lista todos os clientes em formato de tabela
     * Um cliente por linha, colunas separadas por " | "
     */
    private static void listarClientesTabela(String[][] matrizClientes) {
        System.out.println("\nCódigo | Nome | CPF/CNPJ | Nascimento | Sexo | Cidade | Estado | Status");
        System.out.println("--------------------------------------------------------------------------------------------");

        // Se não há clientes, avisa e sai da função
        if (matrizClientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        // for de fora: uma volta para cada cliente (linha da matriz)
        for (int i = 0; i < matrizClientes.length; i++) {

            // for de dentro: uma volta para cada dado do cliente (coluna 0 a 7)
            for (int j = 0; j < 8; j++) {
                System.out.print(matrizClientes[i][j]);

                // Coloca o separador entre as colunas, mas não depois da última
                if (j < 7) {
                    System.out.print(" | ");
                }
            }

            // Terminou as 8 colunas: pula para a linha de baixo
            System.out.println();
        }
    }

    /**
     * Procura um cliente pelo código
     * Devolve a posição (linha) do cliente na matriz, ou -1 se não achar
     */
    private static int buscarClientePorCodigo(String[][] matrizClientes, String codigo) {
        int codigoBuscado;

        // Converte o texto digitado para número; se não for número, não achou
        try {
            codigoBuscado = Integer.parseInt(codigo.trim());
        } catch (NumberFormatException e) {
            return -1;
        }

        // Percorre as linhas comparando o código de cada cliente (coluna 0)
        for (int i = 0; i < matrizClientes.length; i++) {
            if (Integer.parseInt(matrizClientes[i][0]) == codigoBuscado) {
                return i; // achou: devolve a posição e encerra a função
            }
        }

        // Terminou o for sem achar
        return -1;
    }

    /**
     * Consulta um cliente pelo código e mostra a linha dele em formato de tabela
     */
    private static void consultarCliente(Scanner scanner, String[][] matrizClientes) {
        System.out.print("\nDigite o código do cliente: ");
        String codigo = scanner.nextLine();

        int posicao = buscarClientePorCodigo(matrizClientes, codigo);

        if (posicao == -1) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        System.out.println("\nCliente encontrado:");
        System.out.println("Código | Nome | CPF/CNPJ | Nascimento | Sexo | Cidade | Estado | Status");
        System.out.println("--------------------------------------------------------------------------------------------");

        for (int j = 0; j < 8; j++) {
            System.out.print(matrizClientes[posicao][j]);

            if (j < 7) {
                System.out.print(" | ");
            }
        }

        System.out.println();
    }

    /**
     * Altera um cliente
     * Lista os clientes, pergunta qual alterar, mostra o cliente encontrado,
     * pede a confirmação (S/N) e grava os novos dados na linha dele.
     * Não devolve matriz: só muda valores de uma linha, não o tamanho.
     */
    private static void alterarCliente(Scanner scanner, String[][] matrizClientes) {
        System.out.println("\n========== ALTERAR CLIENTE ==========");

        // 1) Mostra todos os clientes para a pessoa escolher
        listarClientesTabela(matrizClientes);

        // Se não há clientes, não tem o que alterar
        if (matrizClientes.length == 0) {
            return;
        }

        // 2) Pergunta o código e procura o cliente
        System.out.print("\nQual cliente deseja alterar => ");
        String codigo = scanner.nextLine();

        int posicao = buscarClientePorCodigo(matrizClientes, codigo);

        if (posicao == -1) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        // 3) Mostra só o cliente encontrado, em tabela
        System.out.println("\nCliente encontrado:");
        System.out.println("Código | Nome | CPF/CNPJ | Nascimento | Sexo | Cidade | Estado | Status");
        System.out.println("--------------------------------------------------------------------------------------------");

        for (int j = 0; j < 8; j++) {
            System.out.print(matrizClientes[posicao][j]);

            if (j < 7) {
                System.out.print(" | ");
            }
        }

        System.out.println();

        // 4) Pede a confirmação: só continua se a resposta começar com S
        System.out.print("\nDeseja alterar este cliente? (S/N) ");
        String resposta = scanner.nextLine().toUpperCase();

        if (resposta.length() == 0 || resposta.charAt(0) != 'S') {
            System.out.println("Alteração cancelada.");
            return;
        }

        // 5) Pede os novos dados (o código do cliente não muda)
        System.out.println("\nDigite os novos dados:");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF ou CNPJ: ");
        String cpfCnpj = scanner.nextLine();

        System.out.print("Data de nascimento (dd/mm/aaaa): ");
        String nascimento = scanner.nextLine();

        System.out.print("Sexo (M/F): ");
        String sexo = scanner.nextLine();

        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();

        System.out.print("Estado (ex.: SP): ");
        String estado = scanner.nextLine();

        System.out.print("Status (ATIVO/INATIVO): ");
        String status = scanner.nextLine().toUpperCase();

        // 6) Grava os novos dados na linha do cliente (colunas 1 a 7)
        matrizClientes[posicao][1] = nome;
        matrizClientes[posicao][2] = cpfCnpj;
        matrizClientes[posicao][3] = nascimento;
        matrizClientes[posicao][4] = sexo;
        matrizClientes[posicao][5] = cidade;
        matrizClientes[posicao][6] = estado;
        matrizClientes[posicao][7] = status;

        System.out.println("\nCliente alterado com sucesso!");
    }

    /**
     * Apaga um cliente
     * Lista os clientes, pergunta qual apagar, mostra o cliente encontrado,
     * pede a confirmação (S/N) e recria a matriz sem a linha dele.
     * Devolve a matriz nova (com uma linha a menos)
     */
    private static String[][] apagarCliente(Scanner scanner, String[][] matrizClientes) {
        System.out.println("\n========== APAGAR CLIENTE ==========");

        // 1) Mostra todos os clientes para a pessoa escolher
        listarClientesTabela(matrizClientes);

        // Se não há clientes, não tem o que apagar
        if (matrizClientes.length == 0) {
            return matrizClientes;
        }

        // 2) Pergunta o código e procura o cliente
        System.out.print("\nQual cliente deseja apagar => ");
        String codigo = scanner.nextLine();

        int posicao = buscarClientePorCodigo(matrizClientes, codigo);

        if (posicao == -1) {
            System.out.println("Cliente não encontrado.");
            return matrizClientes;
        }

        // 3) Mostra só o cliente encontrado, em tabela
        System.out.println("\nCliente encontrado:");
        System.out.println("Código | Nome | CPF/CNPJ | Nascimento | Sexo | Cidade | Estado | Status");
        System.out.println("--------------------------------------------------------------------------------------------");

        for (int j = 0; j < 8; j++) {
            System.out.print(matrizClientes[posicao][j]);

            if (j < 7) {
                System.out.print(" | ");
            }
        }

        System.out.println();

        // 4) Pede a confirmação: só continua se a resposta começar com S
        System.out.print("\nConfirma exclusão? (S/N) ");
        String resposta = scanner.nextLine().toUpperCase();

        if (resposta.length() == 0 || resposta.charAt(0) != 'S') {
            System.out.println("Exclusão cancelada.");
            return matrizClientes;
        }

        // 5) Cria uma matriz com uma linha a menos e copia todas as linhas, menos a apagada
        String[][] novaMatriz = new String[matrizClientes.length - 1][8];
        int novaLinha = 0;

        for (int i = 0; i < matrizClientes.length; i++) {
            if (i != posicao) {
                for (int j = 0; j < 8; j++) {
                    novaMatriz[novaLinha][j] = matrizClientes[i][j];
                }
                novaLinha++;
            }
        }

        // 6) Confirma e devolve a matriz nova
        System.out.println("\nCliente apagado com sucesso!");

        return novaMatriz;
    }

    /**
     * Remove os contatos sem cliente
     * Chamada depois de apagar um cliente: tira da matriz de contatos todo contato
     * cujo código de cliente não existe mais na matriz de clientes.
     * Devolve a matriz de contatos nova (ou a mesma, se nenhum contato precisou sair)
     */
    private static String[][] removerContatosSemCliente(String[][] matrizContatos, String[][] matrizClientes) {

        // 1) Conta quantos contatos continuam tendo cliente
        int manter = 0;
        for (int i = 0; i < matrizContatos.length; i++) {
            if (buscarClientePorCodigo(matrizClientes, matrizContatos[i][1]) != -1) {
                manter++;
            }
        }

        // 2) Se nenhum contato precisa sair, devolve a mesma matriz
        if (manter == matrizContatos.length) {
            return matrizContatos;
        }

        // 3) Cria a matriz menor e copia só os contatos que continuam tendo cliente
        String[][] novaMatriz = new String[manter][5];
        int novaLinha = 0;

        for (int i = 0; i < matrizContatos.length; i++) {
            if (buscarClientePorCodigo(matrizClientes, matrizContatos[i][1]) != -1) {
                for (int j = 0; j < 5; j++) {
                    novaMatriz[novaLinha][j] = matrizContatos[i][j];
                }
                novaLinha++;
            }
        }

        // 4) Avisa quantos contatos foram removidos
        System.out.println((matrizContatos.length - manter) + " contato(s) do cliente apagado também foram removidos.");

        return novaMatriz;
    }

    /**
     * Ordena os clientes por nome (ordem alfabética), sem diferenciar maiúsculas de minúsculas
     * Método da bolha: compara cada cliente com o vizinho e troca as linhas se estiverem fora de ordem.
     * Não devolve matriz: só troca linhas de lugar, o tamanho não muda.
     */
    private static void ordenarClientesPorNome(String[][] matrizClientes) {

        // 1) Cada volta do for de fora faz uma passada completa pela matriz
        for (int i = 0; i < matrizClientes.length - 1; i++) {

            // 2) O for de dentro compara os vizinhos; o final já ordenado fica de fora (- i)
            for (int j = 0; j < matrizClientes.length - 1 - i; j++) {

                // 3) Se o nome de cima vem depois do nome de baixo, estão fora de ordem
                if (compararNomeCharPorChar(matrizClientes[j][1], matrizClientes[j + 1][1]) > 0) {
                    trocarLinhas(matrizClientes, j, j + 1);
                }
            }
        }

        // 4) Confirma e mostra o resultado
        System.out.println("\nClientes ordenados por nome!");
        listarClientesTabela(matrizClientes);
    }

    // ========== FUNÇÕES DE CONTATOS ==========

    /**
     * Inclui um novo contato
     * Só inclui se o cliente existir. O código do contato é gerado automaticamente:
     * maior código da matriz de contatos + 1. O status do contato é sempre ATIVO.
     * Devolve a matriz de contatos com o contato novo
     */
    private static String[][] incluirContato(Scanner scanner, String[][] matrizClientes, String[][] matrizContatos) {
        System.out.println("\n========== INCLUIR CONTATO ==========");

        // 1) Pede o código do cliente e procura na matriz de clientes
        System.out.print("Digite o código do cliente: ");
        String codigoCliente = scanner.nextLine();

        int posicaoCliente = buscarClientePorCodigo(matrizClientes, codigoCliente);

        // O contato só pode ser incluído se o cliente existir
        if (posicaoCliente == -1) {
            System.out.println("Cliente não encontrado.");
            return matrizContatos;
        }

        // 2) Mostra o nome do cliente encontrado (coluna 1 da matriz de clientes)
        System.out.println("Cliente encontrado: " + matrizClientes[posicaoCliente][1]);

        // 3) Mostra os tipos sugeridos e pede o tipo e o valor do contato
        System.out.println("\nTipos sugeridos: Telefone, WhatsApp, Email, Instagram, Site, LinkedIn, Outro");

        System.out.print("Digite o tipo do contato: ");
        String tipo = scanner.nextLine();

        System.out.print("Digite o valor do contato: ");
        String valor = scanner.nextLine();

        // 4) Acha o maior código de contato que já existe na coluna 0
        int maior = 0;
        for (int i = 0; i < matrizContatos.length; i++) {
            int codigoAtual = Integer.parseInt(matrizContatos[i][0]);
            if (codigoAtual > maior) {
                maior = codigoAtual;
            }
        }

        // 5) O código do novo contato é o maior + 1
        int novoCodigo = maior + 1;

        // 6) Ganha uma linha nova na matriz e preenche a última linha
        matrizContatos = aumentarMatrizContatos(matrizContatos);
        int indice = matrizContatos.length - 1;

        matrizContatos[indice][0] = String.valueOf(novoCodigo);
        matrizContatos[indice][1] = matrizClientes[posicaoCliente][0];
        matrizContatos[indice][2] = tipo;
        matrizContatos[indice][3] = valor;
        matrizContatos[indice][4] = "ATIVO";

        // 7) Confirma e devolve a matriz nova
        System.out.println("\nContato incluído com sucesso! Código: " + novoCodigo);

        return matrizContatos;
    }

    /**
     * Lista todos os contatos em formato de tabela
     * Mostra também o nome do cliente (JOIN manual: busca o nome na matriz de clientes)
     */
    private static void listarContatosTabela(String[][] matrizContatos, String[][] matrizClientes) {
        System.out.println("\nCodCont | CodCli | Nome Cliente | Tipo | Valor | Status");
        System.out.println("----------------------------------------------------------------------------");

        // Se não há contatos, avisa e sai da função
        if (matrizContatos.length == 0) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        // Uma volta para cada contato (linha da matriz de contatos)
        for (int i = 0; i < matrizContatos.length; i++) {

            // Procura o cliente dono do contato (código do cliente está na coluna 1)
            int posicaoCliente = buscarClientePorCodigo(matrizClientes, matrizContatos[i][1]);

            // O nome do cliente está na coluna 1 da matriz de clientes
            String nomeCliente = "(cliente não encontrado)";
            if (posicaoCliente != -1) {
                nomeCliente = matrizClientes[posicaoCliente][1];
            }

            // Imprime na ordem da tabela, com o nome do cliente no meio
            System.out.println(matrizContatos[i][0] + " | "
                    + matrizContatos[i][1] + " | "
                    + nomeCliente + " | "
                    + matrizContatos[i][2] + " | "
                    + matrizContatos[i][3] + " | "
                    + matrizContatos[i][4]);
        }
    }

    /**
     * Lista os contatos de um cliente
     * Mostra todos os contatos, pergunta qual cliente e lista só os contatos dele
     */
    private static void listarContatosPorCliente(Scanner scanner, String[][] matrizContatos, String[][] matrizClientes) {
        System.out.println("\n========== LISTAR CONTATOS DE UM CLIENTE ==========");

        // 1) Mostra todos os contatos para a pessoa escolher o cliente
        listarContatosTabela(matrizContatos, matrizClientes);

        // Se não há contatos, não tem o que escolher
        if (matrizContatos.length == 0) {
            return;
        }

        // 2) Pergunta o código do cliente e procura na matriz de clientes
        System.out.print("\nSelecione o cliente que quer listar os contatos => ");
        String codigo = scanner.nextLine();

        int posicaoCliente = buscarClientePorCodigo(matrizClientes, codigo);

        if (posicaoCliente == -1) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        // 3) Mostra o cabeçalho da tabela
        System.out.println("\nCodCont | CodCli | Nome Cliente | Tipo | Valor | Status");
        System.out.println("----------------------------------------------------------------------------");

        // 4) Percorre os contatos e mostra só os que são desse cliente
        int encontrados = 0;

        for (int i = 0; i < matrizContatos.length; i++) {

            // O contato é do cliente escolhido se a busca devolve a mesma posição
            if (buscarClientePorCodigo(matrizClientes, matrizContatos[i][1]) == posicaoCliente) {
                System.out.println(matrizContatos[i][0] + " | "
                        + matrizContatos[i][1] + " | "
                        + matrizClientes[posicaoCliente][1] + " | "
                        + matrizContatos[i][2] + " | "
                        + matrizContatos[i][3] + " | "
                        + matrizContatos[i][4]);
                encontrados++;
            }
        }

        // 5) Se nenhum contato foi mostrado, avisa
        if (encontrados == 0) {
            System.out.println("Nenhum contato encontrado para este cliente.");
        }
    }

    /**
     * Procura um contato pelo código
     * Devolve a posição (linha) do contato na matriz, ou -1 se não achar
     */
    private static int buscarContatoPorCodigo(String[][] matrizContatos, String codigo) {
        int codigoBuscado;

        // Converte o texto digitado para número; se não for número, não achou
        try {
            codigoBuscado = Integer.parseInt(codigo.trim());
        } catch (NumberFormatException e) {
            return -1;
        }

        // Percorre as linhas comparando o código de cada contato (coluna 0)
        for (int i = 0; i < matrizContatos.length; i++) {
            if (Integer.parseInt(matrizContatos[i][0]) == codigoBuscado) {
                return i; // achou: devolve a posição e encerra a função
            }
        }

        // Terminou o for sem achar
        return -1;
    }

    /**
     * Altera um contato
     * Lista os contatos, pergunta qual alterar, mostra o contato encontrado,
     * pede a confirmação (S/N) e grava o novo tipo e o novo valor na linha dele.
     * O status continua ATIVO e os códigos não mudam.
     * Não devolve matriz: só muda valores de uma linha, não o tamanho.
     */
    private static void alterarContato(Scanner scanner, String[][] matrizContatos, String[][] matrizClientes) {
        System.out.println("\n========== ALTERAR CONTATO ==========");

        // 1) Mostra todos os contatos para a pessoa escolher
        listarContatosTabela(matrizContatos, matrizClientes);

        // Se não há contatos, não tem o que alterar
        if (matrizContatos.length == 0) {
            return;
        }

        // 2) Pergunta o código e procura o contato
        System.out.print("\nQual contato deseja alterar => ");
        String codigo = scanner.nextLine();

        int posicao = buscarContatoPorCodigo(matrizContatos, codigo);

        if (posicao == -1) {
            System.out.println("Contato não encontrado.");
            return;
        }

        // 3) Mostra só o contato encontrado, em tabela
        System.out.println("\nContato encontrado:");
        System.out.println("CodCont | CodCli | Tipo | Valor | Status");
        System.out.println("--------------------------------------------------------");

        for (int j = 0; j < 5; j++) {
            System.out.print(matrizContatos[posicao][j]);

            if (j < 4) {
                System.out.print(" | ");
            }
        }

        System.out.println();

        // 4) Pede a confirmação: só continua se a resposta começar com S
        System.out.print("\nDeseja alterar este contato? (S/N) ");
        String resposta = scanner.nextLine().toUpperCase();

        if (resposta.length() == 0 || resposta.charAt(0) != 'S') {
            System.out.println("Alteração cancelada.");
            return;
        }

        // 5) Pede o novo tipo e o novo valor (códigos e status não mudam)
        System.out.println("\nDigite os novos dados:");

        System.out.print("Tipo: ");
        String tipo = scanner.nextLine();

        System.out.print("Valor: ");
        String valor = scanner.nextLine();

        // 6) Grava o novo tipo (coluna 2) e o novo valor (coluna 3) na linha do contato
        matrizContatos[posicao][2] = tipo;
        matrizContatos[posicao][3] = valor;

        System.out.println("\nContato alterado com sucesso!");
    }

    /**
     * Apaga um contato
     * Lista os contatos, pergunta qual apagar, mostra o contato encontrado,
     * pede a confirmação (S/N) e recria a matriz de contatos sem a linha dele.
     * Devolve a matriz nova (com uma linha a menos)
     */
    private static String[][] apagarContato(Scanner scanner, String[][] matrizContatos, String[][] matrizClientes) {
        System.out.println("\n========== APAGAR CONTATO ==========");

        // 1) Mostra todos os contatos para a pessoa escolher
        listarContatosTabela(matrizContatos, matrizClientes);

        // Se não há contatos, não tem o que apagar
        if (matrizContatos.length == 0) {
            return matrizContatos;
        }

        // 2) Pergunta o código e procura o contato
        System.out.print("\nQual contato deseja apagar => ");
        String codigo = scanner.nextLine();

        int posicao = buscarContatoPorCodigo(matrizContatos, codigo);

        if (posicao == -1) {
            System.out.println("Contato não encontrado.");
            return matrizContatos;
        }

        // 3) Mostra só o contato encontrado, em tabela
        System.out.println("\nContato encontrado:");
        System.out.println("CodCont | CodCli | Tipo | Valor | Status");
        System.out.println("--------------------------------------------------------");

        for (int j = 0; j < 5; j++) {
            System.out.print(matrizContatos[posicao][j]);

            if (j < 4) {
                System.out.print(" | ");
            }
        }

        System.out.println();

        // 4) Pede a confirmação: só continua se a resposta começar com S
        System.out.print("\nConfirma exclusão? (S/N) ");
        String resposta = scanner.nextLine().toUpperCase();

        if (resposta.length() == 0 || resposta.charAt(0) != 'S') {
            System.out.println("Exclusão cancelada.");
            return matrizContatos;
        }

        // 5) Cria uma matriz com uma linha a menos e copia todas as linhas, menos a apagada
        String[][] novaMatriz = new String[matrizContatos.length - 1][5];
        int novaLinha = 0;

        for (int i = 0; i < matrizContatos.length; i++) {
            if (i != posicao) {
                for (int j = 0; j < 5; j++) {
                    novaMatriz[novaLinha][j] = matrizContatos[i][j];
                }
                novaLinha++;
            }
        }

        // 6) Confirma e devolve a matriz nova
        System.out.println("\nContato apagado com sucesso!");

        return novaMatriz;
    }

    // ========== FUNÇÕES DE RELATÓRIOS ==========

    /**
     * Conta quantos contatos um cliente tem
     * Percorre a matriz de contatos comparando o código do cliente (coluna 1) com o código recebido
     */
    private static int contarContatosDoCliente(String[][] matrizContatos, String codigoCliente) {

        // Converte o código do cliente para número, para comparar por número
        int codigo = Integer.parseInt(codigoCliente.trim());
        int total = 0;

        // Uma volta para cada contato
        for (int i = 0; i < matrizContatos.length; i++) {
            if (Integer.parseInt(matrizContatos[i][1].trim()) == codigo) {
                total++;
            }
        }

        return total;
    }

    /**
     * Relatório: clientes e total de contatos
     * Lista cada cliente com a quantidade de contatos dele
     * e mostra no final o total de clientes e o total de contatos
     */
    private static void relatorioClientesTotalContatos(String[][] matrizClientes, String[][] matrizContatos) {
        System.out.println("\n========== CLIENTES E TOTAL DE CONTATOS ==========");
        System.out.println("Código | Nome | Total de Contatos");
        System.out.println("------------------------------------------------------");

        // Se não há clientes, avisa (os totais continuam aparecendo no final)
        if (matrizClientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado.");
        }

        // Uma volta para cada cliente: mostra código, nome e quantos contatos ele tem
        for (int i = 0; i < matrizClientes.length; i++) {
            int total = contarContatosDoCliente(matrizContatos, matrizClientes[i][0]);

            System.out.println(matrizClientes[i][0] + " | "
                    + matrizClientes[i][1] + " | "
                    + total);
        }

        // Totais no final
        System.out.println("------------------------------------------------------");
        System.out.println("Total de clientes: " + matrizClientes.length);
        System.out.println("Total de contatos: " + matrizContatos.length);
    }

    /**
     * Relatório: sumarização de dados
     * Mostra o total de clientes, o total de contatos, a média de contatos por cliente
     * e os clientes sem contato. A média é calculada só com int (em centésimos).
     */
    private static void relatorioSumarizacao(String[][] matrizClientes, String[][] matrizContatos) {
        int totalClientes = matrizClientes.length;
        int totalContatos = matrizContatos.length;

        // 1) Conta quantos clientes não têm nenhum contato
        int semContato = 0;
        for (int i = 0; i < matrizClientes.length; i++) {
            if (contarContatosDoCliente(matrizContatos, matrizClientes[i][0]) == 0) {
                semContato++;
            }
        }

        System.out.println("\n========== SUMARIZAÇÃO ==========");
        System.out.println("Total de clientes: " + totalClientes);
        System.out.println("Total de contatos: " + totalContatos);

        // 2) Média de contatos por cliente (sem dividir por zero quando não há clientes)
        if (totalClientes == 0) {
            System.out.println("Contatos por cliente (média): 0,00");
        } else {
            // Média em centésimos, arredondada (30 contatos / 20 clientes = 150 = 1,50)
            int centesimos = (totalContatos * 100 + totalClientes / 2) / totalClientes;
            int resto = centesimos % 100;

            // Se o resto for menor que 10, precisa de um zero na frente (1,05 e não 1,5)
            String zero = "";
            if (resto < 10) {
                zero = "0";
            }

            System.out.println("Contatos por cliente (média): " + (centesimos / 100) + "," + zero + resto);
        }

        // 3) Clientes sem contato: a quantidade e, embaixo, o nome de cada um
        System.out.println("Clientes sem contato: " + semContato);

        for (int i = 0; i < matrizClientes.length; i++) {
            if (contarContatosDoCliente(matrizContatos, matrizClientes[i][0]) == 0) {
                System.out.println("   " + matrizClientes[i][0] + " | " + matrizClientes[i][1]);
            }
        }
    }

    // ========== FUNÇÕES AUXILIARES ==========

    /**
     * Compara dois nomes letra por letra, sem diferenciar maiúsculas de minúsculas
     * Devolve -1 se nome1 vem antes de nome2, 1 se vem depois e 0 se são iguais
     */
    private static int compararNomeCharPorChar(String nome1, String nome2) {

        // 1) Passa os dois nomes para maiúsculas, para "ana" e "Ana" serem iguais
        String a = nome1.toUpperCase();
        String b = nome2.toUpperCase();

        // 2) Compara letra por letra, até acabar o menor dos dois nomes
        for (int i = 0; i < a.length() && i < b.length(); i++) {
            char letraA = a.charAt(i);
            char letraB = b.charAt(i);

            // Na primeira letra diferente já dá para decidir
            if (letraA < letraB) {
                return -1; // nome1 vem antes
            }

            if (letraA > letraB) {
                return 1; // nome1 vem depois
            }
        }

        // 3) Todas as letras em comum são iguais: o nome mais curto vem primeiro
        if (a.length() < b.length()) {
            return -1;
        }

        if (a.length() > b.length()) {
            return 1;
        }

        // 4) Mesmo tamanho e mesmas letras: são iguais
        return 0;
    }

    /**
     * Copia uma linha inteira de uma matriz para uma linha de outra matriz
     * (ou da mesma matriz). Copia todas as colunas, uma por uma.
     */
    private static void copiarLinha(String[][] origem, int linhaOrigem, String[][] destino, int linhaDestino) {

        // Uma volta para cada coluna da linha de origem
        for (int j = 0; j < origem[linhaOrigem].length; j++) {
            destino[linhaDestino][j] = origem[linhaOrigem][j];
        }
    }

    /**
     * Limpa uma linha da matriz
     * Coloca texto vazio em todas as colunas da linha
     */
    private static void limparLinha(String[][] matriz, int linha) {

        // Uma volta para cada coluna da linha
        for (int j = 0; j < matriz[linha].length; j++) {
            matriz[linha][j] = "";
        }
    }

    /**
     * Troca duas linhas de lugar na matriz
     * Usa uma matriz temporária de 1 linha para guardar a primeira linha durante a troca
     */
    private static void trocarLinhas(String[][] matriz, int linha1, int linha2) {

        // 1) Cria a matriz temporária, com o mesmo número de colunas das linhas
        String[][] temporaria = new String[1][matriz[linha1].length];

        // 2) Guarda a linha 1 na temporária
        copiarLinha(matriz, linha1, temporaria, 0);

        // 3) Copia a linha 2 para o lugar da linha 1
        copiarLinha(matriz, linha2, matriz, linha1);

        // 4) Copia a linha guardada (a antiga linha 1) para o lugar da linha 2
        copiarLinha(temporaria, 0, matriz, linha2);

        // 5) Limpa a temporária
        limparLinha(temporaria, 0);
    }

}
