# A3 Algoritmos e Programação - 2026/02 - Gerenciamento de Mini-Mercado

## **INTEGRANTES DO GRUPO**
> - Caio Henrique -        826199626
> - Kauã Vagner -          8261114707
> - Leonardo Hurtado -     8261102545
> - Matheus Severo -       8261101756

# Projeto wow
mais informações úteis sobre o projeto quando a gente fizer mais coisa.

## Menu Principal
> 1. Produtos
> 2. Clientes
> 3. Realizar Compra
> 4. Controle de Estoque
> 0. Sair

## Menu de Produtos
> 1. Cadastrar Produto
> 2. Listar Produtos
> 3. Buscar Produto
> 4. Alterar Produto
> 5. Remover Produto
> 0. Voltar

## Menu de Clientes
> 1. Cadastrar Cliente
> 2. Listar Clientes
> 3. Buscar Cliente
> 4. Alterar Cliente
> 5. Remover Cliente
> 0. Voltar

## Controle de Estoque
O sistema deve ser capaz de controlar a quantidade disponível de produtos, com base nos conceitos de CRUD.

# Estrutura das Classes
## ***PRODUTO***:
> - cod -- Id do Produto
> - nome -- nome do produto
> - preco -- preço do produto
> - estoque -- quantidade disponível

## ***CLIENTE***
> - cpf -- cpf do cliente
> - nome -- nome do cliente
> - telefone -- telefone do cliente
> - email -- email do cliente

# Persistência de Dados
Os dados serão armazenados em arquivos .csv
> - Salvar dados no arquivo
> - Carregar os dados salvos ao iniciar

# Separação da Equipe:
O matheus vai separar bonitinho

# INSTRUÇÕES DE EXECUÇÃO:

O sistema é um programa de console para gerenciar um mini-mercado: cadastro de clientes, lista de produtos e compras com sacola. A navegação é feita digitando o **número da opção** e apertando **Enter**.

> **Atenção ao digitar:** os menus aceitam apenas números. Digitar uma letra onde se espera um número encerra o programa com erro.

## Menu Principal

| Opção | Função |
|---|---|
| 1. Ver Produtos | Lista os produtos disponíveis |
| 2. Menu do Cliente | Cadastro e consulta de clientes |
| 3. Realizar Compra | Monta a sacola e finaliza a compra |
| 4. Menu Admin | Área restrita para cadastrar produtos (exige senha) |
| 0. Sair | Encerra o programa |

---

## 1. Ver Produtos
Mostra todos os produtos cadastrados no formato `ID | Nome | Preço`. Digite `0` para voltar ao Menu Principal.

---

## 2. Menu do Cliente
Tem duas opções: **1. Cadastrar Cliente**, que abre o menu de cadastro, e **0. Voltar ao Menu Principal**.

### Menu de Cadastro de Clientes

**1. Cadastrar Cliente**
Pede, nesta ordem, nome, CPF, telefone e e-mail. Cada dado é validado, e o sistema repete a pergunta até receber um valor correto:

| Dado | Regras |
|---|---|
| Nome | Não pode ficar vazio. Espaços extras são removidos. |
| CPF | 11 números (pontos e traço são aceitos). Não aceita CPF com todos os dígitos iguais e confere os dígitos verificadores. |
| Telefone | DDD + número, com 10 ou 11 dígitos. Parênteses, traço e espaços são aceitos. |
| E-mail | Precisa ter formato válido, como `nome@dominio.com`. |

Ao final, o cliente é gravado em arquivo e o sistema volta ao menu de cadastro.

**2. Checar Informação Própria**
Pergunta qual informação mostrar: `1. Nome`, `2. CPF`, `3. Telefone`, `4. Email` ou `5. Voltar`. Mostra os dados do cliente cadastrado **durante a execução atual** do programa. A pergunta se repete até você digitar `5`.

**3. Listar Clientes** *(em desenvolvimento)*

**4. Sair para o Menu Principal**

---

## 3. Realizar Compra
Abre o menu de compras. Depois de concluir uma ação, o sistema volta ao Menu Principal.

**1. Adicionar na Sacola**
1. O sistema mostra a lista de produtos com a mensagem `Digite (0) para sair`. Digite `0` para continuar.
2. Informe o **ID** do produto desejado. O produto é adicionado e a sacola é exibida.
3. O processo se repete para adicionar mais itens.
4. Para terminar, digite `0` na tela de produtos e `0` novamente quando pedir o ID.

Se o ID não existir, aparece `ERRO: Produto não encontrado!`.

**2. Listar Sacola**
Mostra os itens da sacola no formato `COD | Nome | Preço`.

**3. Remover Produto** *(em desenvolvimento)*

**4. Finalizar a Compra**
Pergunta `Deseja finalizar a compra?` (`1` para sim, `0` para sair). Se confirmada, exibe os itens e o **Preço final**, que é a soma dos preços da sacola.

**0. Voltar ao Menu Principal**

> A sacola fica gravada em arquivo e mantém os itens entre uma execução e outra.

---

## 4. Menu Admin
Pede uma **senha de acesso**. Se a senha estiver incorreta, o sistema volta ao Menu Principal.

**1. Cadastrar Produto**
Pede o **nome** e o **preço** do produto. Use **vírgula** nos valores decimais (exemplo: `2,50`). O ID é gerado automaticamente em sequência (o próximo número depois do maior ID existente), e o produto fica salvo para as próximas execuções.

**2. Remover Produto** *(em desenvolvimento)*

**3. Remover Cliente** *(em desenvolvimento)*

**0. Voltar**

---

## Armazenamento dos dados
Os dados ficam em arquivos `.csv` na pasta `superMercado/src/main/csv/` e continuam salvos depois que o programa é fechado:

| Arquivo | Conteúdo |
|---|---|
| `listaProdutos.csv` | Produtos (nome, preço e ID) |
| `sacola.csv` | Itens que estão na sacola |
| `cadastrarClientes.csv` | Clientes (nome, CPF, telefone e e-mail) |

## Funcionalidades em desenvolvimento
- Listar clientes cadastrados
- Remover item da sacola
- Remover produto e remover cliente (Menu Admin)
- Buscar e alterar produtos e clientes
- Controle da quantidade em estoque
- Esvaziar a sacola após finalizar a compra