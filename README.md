# Sistema de Cadastro de Clientes e Contatos

Projeto Integrador desenvolvido em **Java Console**, utilizando matrizes (`String[][]`) como estrutura de dados.

**Curso:** Análise e Desenvolvimento de Sistemas  
**Integrantes:** Lorena Aguiar e Marta Maria

## Sobre o projeto

O sistema permite cadastrar e gerenciar clientes e seus contatos, como telefone, e-mail, WhatsApp, Instagram e site. Cada cliente pode possuir vários contatos, estabelecendo uma relação de um para muitos (1:N).

O projeto implementa um CRUD completo, com menus no console, listagens em tabelas, ordenação manual e redimensionamento de matrizes.

## Funcionalidades

### Clientes

- Incluir cliente com código automático (maior código existente + 1).
- Listar todos os clientes em tabela.
- Consultar cliente por código.
- Alterar cliente, mantendo seu código.
- Apagar cliente e seus respectivos contatos.
- Ordenar clientes por nome, sem diferenciar maiúsculas e minúsculas.

### Contatos

- Incluir contato somente para clientes existentes, com status ATIVO.
- Listar todos os contatos com o nome do cliente.
- Listar contatos de um cliente específico.
- Alterar tipo e valor do contato.
- Apagar contato.

### Relatórios

- Clientes e quantidade de contatos de cada um, com os totais gerais.
- Sumarização: total de clientes, total de contatos, média de contatos por cliente e clientes sem contato.

## Menus

```text
MENU PRINCIPAL
1 - Gerenciar clientes
2 - Gerenciar contatos
3 - Relatórios
0 - Sair

GERENCIAR CLIENTES
1 - Incluir cliente
2 - Listar clientes (todos os clientes)
3 - Consultar cliente por código
4 - Alterar cliente
5 - Apagar cliente
6 - Ordenar por nome
0 - Voltar

GERENCIAR CONTATOS
1 - Incluir contato
2 - Listar contatos (todos os clientes)
3 - Listar contatos de um cliente
4 - Alterar contato
5 - Apagar contato
0 - Voltar

RELATÓRIOS
1 - Clientes e total de contatos
2 - Sumarização
0 - Voltar
```

## Estrutura de dados

As matrizes são criadas no `main` e passadas por parâmetro para as funções, sem utilizar variáveis globais.

### Matriz de clientes (`String[linhas][8]`)

| Coluna | Conteúdo |
| --- | --- |
| 0 | Código |
| 1 | Nome |
| 2 | CPF/CNPJ |
| 3 | Data de nascimento |
| 4 | Sexo |
| 5 | Cidade |
| 6 | Estado |
| 7 | Status |

### Matriz de contatos (`String[linhas][5]`)

| Coluna | Conteúdo |
| --- | --- |
| 0 | Código do contato |
| 1 | Código do cliente |
| 2 | Tipo |
| 3 | Valor |
| 4 | Status |

Ao incluir um registro, cria-se uma nova matriz com uma linha a mais e copiam-se os dados existentes. Ao apagar, cria-se uma matriz com uma linha a menos, desconsiderando o registro removido.

## Funções implementadas

| Grupo | Funções |
| --- | --- |
| Menus | `main`, `menuPrincipal`, `menuClientes`, `menuContatos`, `menuRelatorios` |
| Matrizes | `aumentarMatrizClientes`, `aumentarMatrizContatos` |
| Clientes | `incluirCliente`, `listarClientesTabela`, `buscarClientePorCodigo`, `consultarCliente`, `alterarCliente`, `apagarCliente`, `ordenarClientesPorNome` |
| Contatos | `incluirContato`, `listarContatosTabela`, `listarContatosPorCliente`, `buscarContatoPorCodigo`, `alterarContato`, `apagarContato` |
| Relatórios | `relatorioClientesTotalContatos`, `relatorioSumarizacao` |
| Auxiliares | `compararNomeCharPorChar`, `copiarLinha`, `limparLinha`, `trocarLinhas` |
| Apoio | `removerContatosSemCliente`, `contarContatosDoCliente` |
| Carregamento de teste | `carregarClientesCSV`, `carregarContatosCSV` |

As funções `buscarContatoPorCodigo`, `removerContatosSemCliente` e `contarContatosDoCliente` foram criadas pelo grupo como apoio às funções obrigatórias.

As funções `carregarClientesCSV` e `carregarContatosCSV` foram fornecidas pelo professor para carregar os dados de teste.

## Como executar

**Requisitos informados:** JDK 8 ou superior. O ambiente informado para execução foi o IntelliJ IDEA com OpenJDK 27.

1. Clone o repositório.
2. Mantenha os arquivos `clientes.csv` e `contatos.csv` na pasta principal do projeto.
3. Abra o projeto no IntelliJ IDEA e execute a classe `SistemaDeCadastro`.

Também é possível executar pelo terminal, a partir da pasta principal do projeto:

```bash
javac -d out src/SistemaDeCadastro.java
java -cp out SistemaDeCadastro
```

Ao iniciar, o programa carrega 20 clientes e 30 contatos dos arquivos CSV para facilitar os testes.

## Decisões de implementação

- **Ordenação manual:** utiliza o método da bolha (Bubble Sort), comparando clientes vizinhos e trocando as linhas quando necessário.
- **Comparação de nomes:** a função `compararNomeCharPorChar` converte os nomes para maiúsculas e compara os caracteres com `charAt()`. Quando os caracteres em comum são iguais, o nome mais curto vem primeiro.
- **Troca de linhas:** a função `trocarLinhas` utiliza uma matriz temporária de uma linha, com auxílio de `copiarLinha` e `limparLinha`.
- **Exclusão de clientes:** após `apagarCliente`, a função `removerContatosSemCliente` remove os contatos que ficaram sem cliente associado.
- **Média de contatos:** calculada com `int`, em centésimos e com arredondamento. Por exemplo, 30 contatos para 20 clientes resultam em 1,50. Quando não há clientes, o resultado é 0,00.
- **Status dos contatos:** sempre ATIVO. A alteração de contato modifica apenas o tipo e o valor.

## Testes

O [Plano de Testes](Plano_de_Testes.md) contém 45 casos de teste, abrangendo menus, clientes, contatos, relatórios, regras do projeto e integridade dos dados.

Conforme os resultados registrados pelo grupo, todos os 45 casos foram executados e aprovados.

## Limitações conhecidas

- Nomes iniciados por letras acentuadas, como Álvaro, podem ficar no final da ordenação devido à comparação direta dos caracteres.
- Não há validação dos campos de CPF/CNPJ, data, nome e status do cliente.
- Os dados não são persistidos. Inclusões, alterações e exclusões são perdidas ao encerrar o programa.
- Os arquivos CSV são utilizados apenas para o carregamento temporário dos dados de teste.

## Regras do projeto

**Recursos utilizados:** `Scanner`, `String`, `String[][]`, `int`, `if/else`, `switch`, `for`, `while`, funções `static`, `charAt()`, `length()` e `toUpperCase()`.

**Recursos não utilizados:** `ArrayList`, `List`, `Map`, `HashMap`, banco de dados, classes de entidade, objetos Cliente ou Contato, `compareTo()`, `compareToIgnoreCase()`, `Arrays.sort()`, `Collections.sort()` e bibliotecas externas.

O único uso de arquivos corresponde ao carregamento temporário dos CSVs de teste, por meio das funções fornecidas pelo professor.
