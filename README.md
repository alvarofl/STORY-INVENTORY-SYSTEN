# Sistema de Controle e Previsão de Estoque

## 1. Descrição do projeto

Sistema web para controle e gestão de estoque de uma loja. O objetivo é
facilitar o cadastro de produtos, acompanhar quantidades disponíveis,
registrar entradas e saídas e identificar antecipadamente a necessidade
de reposição.

O sistema deverá apresentar uma interface simples, intuitiva e
responsiva, permitindo que os responsáveis pela loja consultem e
atualizem o estoque com rapidez.

## 2. Objetivos

-   Controlar os produtos cadastrados na loja.
-   Acompanhar o saldo atual de cada produto.
-   Registrar entradas, saídas e ajustes de estoque.
-   Identificar produtos disponíveis, com estoque baixo ou
    indisponíveis.
-   Definir estoque mínimo e máximo.
-   Estimar a necessidade de reposição de produtos.
-   Consultar histórico de movimentações.
-   Disponibilizar dashboard e relatórios gerenciais.

## 3. Tecnologias

  Camada              Tecnologia
  ------------------- -------------------------------------
  Linguagem           Java 21 ou versão LTS compatível
  Backend             Spring Boot
  API                 Spring Web
  Persistência        Spring Data JPA / Hibernate
  Banco de dados      PostgreSQL
  Segurança           Spring Security
  Frontend            Thymeleaf + Bootstrap
  Validações          Jakarta Validation
  Migração do banco   Flyway
  Testes              JUnit 5, Mockito e Spring Boot Test
  Build               Maven

A aplicação será um monólito organizado em camadas, adequado ao porte
inicial do projeto.

## 4. Funcionalidades e regras de negócio

### 4.1 Cadastro da loja

No primeiro acesso, o responsável deverá cadastrar os dados da loja.

**Campos:**

-   Razão social ou nome da loja.
-   Nome fantasia.
-   CNPJ.
-   E-mail.
-   Telefone.
-   Endereço.
-   Nome do responsável.
-   Senha.

**Regras de negócio:**

1.  O nome da loja e o CNPJ são obrigatórios.
2.  O CNPJ deverá ser validado quanto ao formato e aos dígitos
    verificadores.
3.  O e-mail deverá possuir formato válido.
4.  A senha deverá atender aos critérios mínimos de segurança.
5.  A senha deverá ser armazenada utilizando hash seguro, nunca em texto
    puro.
6.  O cadastro deverá registrar data e hora de criação.
7.  A loja poderá atualizar seus dados posteriormente.

### 4.2 Login

O sistema deverá possuir uma tela de autenticação.

**Campos:**

-   CNPJ.
-   Senha.
-   Botão Entrar.
-   Link Esqueci minha senha.

**Regras de negócio:**

1.  Somente usuários cadastrados e ativos poderão acessar o sistema.
2.  O CNPJ deverá identificar a loja cadastrada.
3.  As credenciais deverão ser validadas no backend.
4.  O sistema deverá possuir proteção contra excesso de tentativas de
    login.
5.  O acesso deverá ser encerrado por logout ou expiração da sessão.
6.  Mensagens de erro não deverão revelar informações sensíveis.

**Premissa do MVP:** haverá um usuário administrador responsável pela
loja. A estrutura poderá ser ampliada futuramente para permitir outros
funcionários e diferentes níveis de acesso.

### 4.3 Recuperação de senha

A tela de login deverá disponibilizar a opção "Esqueci minha senha".

**Fluxo:**

1.  O usuário informa o CNPJ ou e-mail cadastrado.
2.  O sistema disponibiliza o envio de um código ou link de recuperação
    por e-mail.
3.  O usuário valida o código ou acessa o link.
4.  O sistema permite cadastrar uma nova senha.
5.  Após a alteração, a recuperação utilizada deverá ser invalidada.

**Regras de negócio:**

-   O código ou link deverá possuir prazo de validade.
-   A recuperação deverá ser de uso único.
-   Deverá existir limite de tentativas e solicitações.
-   O sistema não deverá informar se determinado e-mail está cadastrado.
-   A senha deverá ser armazenada com hash seguro.
-   O usuário deverá receber uma notificação após a alteração da senha.

**Observação:** a recuperação por SMS poderá ser implementada
futuramente, mediante integração com um provedor de mensagens. Para o
MVP, será utilizado e-mail.

### 4.4 Cadastro de categorias

As categorias serão utilizadas para organizar os produtos.

**Campos:**

-   Nome da categoria.
-   Descrição.
-   Situação (ativa ou inativa).
-   Data de cadastro.

**Regras de negócio:**

1.  O nome da categoria é obrigatório.
2.  Não permitir categorias duplicadas.
3.  Categorias vinculadas a produtos não deverão ser excluídas
    fisicamente; deverão ser inativadas.
4.  Produtos ativos deverão possuir uma categoria.

Exemplos: Alimentos, Bebidas, Limpeza, Higiene e Eletrônicos.

### 4.5 Cadastro de produtos

**Campos:**

-   Código do produto (SKU).
-   Código de barras (opcional).
-   Nome do produto.
-   Descrição.
-   Categoria.
-   Marca (opcional).
-   Unidade de medida (unidade, caixa, kg, litro etc.).
-   Quantidade inicial.
-   Estoque mínimo.
-   Estoque máximo (opcional).
-   Preço de custo.
-   Preço de venda (opcional).
-   Fornecedor (opcional).
-   Data de fabricação (opcional).
-   Data de validade (opcional).
-   Situação (ativo ou inativo).
-   Data de cadastro.
-   Data da última atualização.

**Regras de negócio:**

1.  Nome, código, categoria e unidade de medida deverão ser preenchidos.
2.  O código SKU deverá ser único.
3.  O código de barras, quando informado, não poderá estar duplicado.
4.  A quantidade inicial não poderá ser negativa.
5.  O estoque mínimo não poderá ser negativo.
6.  O estoque máximo, quando informado, não poderá ser menor que o
    estoque mínimo.
7.  Preços não poderão ser negativos.
8.  A quantidade inicial deverá gerar uma movimentação de entrada de
    saldo inicial.
9.  Produtos com histórico de movimentações não deverão ser excluídos
    fisicamente; deverão ser inativados.
10. A data de validade não poderá ser anterior à data de fabricação.
11. O sistema deverá registrar automaticamente a data e hora do cadastro
    e da atualização.
12. Produtos inativos não deverão receber movimentações comuns.

**Importante:** data de cadastro, data de fabricação, data de validade e
data da movimentação são informações diferentes e deverão ser
armazenadas separadamente.

### 4.6 Controle de estoque

O sistema deverá controlar o saldo dos produtos e registrar todas as
movimentações.

**Tipos de movimentação:**

-   Entrada de mercadoria.
-   Saída de mercadoria.
-   Ajuste positivo.
-   Ajuste negativo.
-   Devolução.
-   Perda ou avaria.
-   Saldo inicial.

**Dados da movimentação:**

-   Produto.
-   Tipo de movimentação.
-   Quantidade.
-   Saldo anterior.
-   Saldo posterior.
-   Data e hora.
-   Motivo ou observação.
-   Usuário responsável.

**Regras de negócio:**

1.  Toda entrada deverá aumentar o saldo.
2.  Toda saída deverá diminuir o saldo.
3.  Não permitir quantidade negativa na movimentação.
4.  Não permitir saída maior que o saldo disponível.
5.  Ajustes manuais deverão exigir justificativa.
6.  Toda alteração deverá gerar um registro no histórico.
7.  Movimentações confirmadas não deverão ser excluídas ou alteradas
    diretamente.
8.  Para corrigir uma movimentação, deverá ser realizado um estorno ou
    ajuste correspondente.
9.  A atualização do saldo e o registro da movimentação deverão ocorrer
    na mesma transação do banco de dados.
10. O sistema deverá permitir consultar o histórico de movimentações por
    produto e período.

### 4.7 Situação dos produtos

O sistema deverá identificar automaticamente a situação do estoque.

  Situação        Regra
  --------------- -------------------------------------------------
  Disponível      Saldo acima do estoque mínimo
  Estoque baixo   Saldo maior que zero e menor ou igual ao mínimo
  Indisponível    Saldo igual a zero
  Inativo         Produto desativado no cadastro

A situação deverá ser calculada com base no saldo atual e nos parâmetros
cadastrados.

### 4.8 Previsão de reposição

O sistema deverá apresentar produtos que precisam de reposição antes que
fiquem indisponíveis.

**Informações utilizadas:**

-   Quantidade atual.
-   Estoque mínimo.
-   Estoque máximo.
-   Consumo médio diário.
-   Prazo de entrega do fornecedor, quando informado.

**Fórmulas iniciais:**

`Consumo médio diário = Quantidade consumida no período / Número de dias do período`

`Estoque de segurança = Consumo médio diário x Dias de segurança`

`Ponto de pedido = (Consumo médio diário x Prazo de entrega) + Estoque de segurança`

`Quantidade sugerida = Estoque alvo - Estoque atual`

A quantidade sugerida não poderá ser negativa. O estoque alvo poderá ser
o estoque máximo configurado ou outro valor definido pela loja.

**Regras de negócio:**

1.  O sistema deverá utilizar o histórico de saídas para calcular o
    consumo médio.
2.  Entradas e ajustes não deverão ser considerados como consumo.
3.  Produtos sem histórico suficiente deverão utilizar os parâmetros
    manuais cadastrados.
4.  Produtos abaixo do ponto de pedido deverão aparecer na lista de
    reposição.
5.  A quantidade sugerida deverá considerar o estoque atual.
6.  O sistema deverá apresentar os dados utilizados no cálculo.
7.  A previsão será uma estimativa, não uma garantia de disponibilidade
    futura.

### 4.9 Cadastro de fornecedores

**Campos:**

-   Nome ou razão social.
-   CPF/CNPJ.
-   E-mail.
-   Telefone.
-   Endereço.
-   Prazo médio de entrega.
-   Situação (ativo ou inativo).
-   Data de cadastro.

**Regras de negócio:**

1.  Nome e documento deverão ser validados.
2.  Não permitir fornecedores duplicados conforme o documento
    cadastrado.
3.  Fornecedores com histórico de compras não deverão ser excluídos
    fisicamente.
4.  Um produto poderá possuir um fornecedor principal.
5.  O prazo médio de entrega poderá ser utilizado na previsão de
    reposição.

### 4.10 Dashboard

A tela inicial do sistema após o login deverá apresentar indicadores do
estoque.

**Indicadores:**

-   Total de produtos cadastrados.
-   Produtos disponíveis.
-   Produtos com estoque baixo.
-   Produtos indisponíveis.
-   Produtos que precisam de reposição.
-   Valor estimado do estoque.

**Informações adicionais:**

-   Lista de produtos com estoque baixo.
-   Lista de produtos indisponíveis.
-   Produtos próximos do vencimento, quando houver controle de validade.
-   Últimas movimentações.
-   Gráfico de entradas e saídas.

### 4.11 Relatórios

O sistema deverá disponibilizar:

-   Relatório de produtos cadastrados.
-   Relatório de estoque atual.
-   Relatório de produtos abaixo do estoque mínimo.
-   Relatório de produtos indisponíveis.
-   Histórico de movimentações.
-   Relatório de previsão de reposição.
-   Relatório de produtos próximos do vencimento, quando aplicável.

Os relatórios deverão permitir filtros por produto, categoria e período,
conforme o tipo de consulta.

## 5. Modelo inicial de entidades

  Entidade              Responsabilidade
  --------------------- ------------------------------------
  Loja                  Dados cadastrais da loja
  Usuario               Dados de acesso do responsável
  Categoria             Categorias dos produtos
  Produto               Cadastro e parâmetros dos produtos
  MovimentacaoEstoque   Histórico de entradas e saídas
  Fornecedor            Cadastro de fornecedores

Entidades futuras, caso o escopo evolua:

-   Compra.
-   ItemCompra.
-   Lote.
-   Auditoria.

## 6. Arquitetura do projeto

O projeto deverá seguir uma arquitetura em camadas:

-   **Controller:** recebe as requisições e retorna as respostas.
-   **Service:** concentra as regras de negócio.
-   **Repository:** realiza o acesso ao banco de dados.
-   **Entity:** representa as entidades persistidas.
-   **DTO:** define os dados de entrada e saída da aplicação.
-   **Config:** configurações de segurança e infraestrutura.
-   **Exception:** tratamento centralizado de exceções.

Estrutura sugerida:

``` text
src/main/java/com/estoque
├── config
├── controller
├── dto
├── entity
├── enums
├── exception
├── repository
├── security
├── service
└── util

src/main/resources
├── static
│   ├── css
│   ├── js
│   └── images
├── templates
│   ├── auth
│   ├── dashboard
│   ├── produtos
│   ├── categorias
│   ├── estoque
│   ├── fornecedores
│   └── relatorios
└── application.yml
```

## 7. Requisitos não funcionais

-   Interface responsiva para computadores, tablets e celulares.
-   Autenticação segura.
-   Senhas armazenadas com hash seguro.
-   Validação dos dados no backend.
-   Tratamento centralizado de erros.
-   Operações de estoque protegidas por transações.
-   Utilização de `BigDecimal` para valores monetários.
-   Utilização de tipos adequados para quantidades fracionadas.
-   Registro de datas e horários de forma consistente.
-   Banco de dados com backup periódico.
-   Código organizado e testável.
-   Configurações e credenciais fora do código-fonte.

## 8. Testes

### Testes unitários

-   Validação do cadastro de produtos.
-   Validação de categorias.
-   Cálculo de saldo.
-   Entrada e saída de estoque.
-   Bloqueio de saída superior ao saldo.
-   Cálculo de estoque mínimo.
-   Cálculo de ponto de pedido.
-   Cálculo de quantidade sugerida.
-   Validação de dados cadastrais.

### Testes de integração

-   Cadastro e autenticação da loja.
-   Recuperação de senha.
-   Cadastro de produtos.
-   Cadastro de categorias.
-   Registro de movimentações.
-   Atualização do saldo no banco de dados.
-   Consulta de histórico.
-   Geração de relatórios.

### Critérios de aceite

-   A loja consegue realizar seu cadastro e acessar o sistema.
-   O usuário consegue recuperar sua senha por e-mail.
-   É possível cadastrar categorias e produtos.
-   É possível registrar entradas e saídas.
-   O saldo é atualizado corretamente.
-   O sistema impede saídas superiores ao saldo disponível.
-   Produtos com estoque baixo e indisponíveis são identificados.
-   O sistema apresenta sugestões de reposição.
-   O histórico de movimentações permanece disponível.
-   O dashboard apresenta informações consistentes.

## 9. Etapas de desenvolvimento

1.  Configuração do projeto Spring Boot e PostgreSQL.
2.  Cadastro da loja e autenticação.
3.  Recuperação de senha por e-mail.
4.  Cadastro de categorias.
5.  Cadastro e consulta de produtos.
6.  Controle de entradas e saídas.
7.  Histórico de movimentações.
8.  Cadastro de fornecedores.
9.  Cálculo de previsão de reposição.
10. Dashboard e relatórios.
11. Testes automatizados e correções.
12. Implantação da aplicação.

## 10. Escopo inicial e melhorias futuras

**Incluído no MVP:**

-   Uma única loja.
-   Um usuário administrador inicial.
-   Login e recuperação de senha por e-mail.
-   Cadastro de categorias e produtos.
-   Controle de estoque.
-   Histórico de movimentações.
-   Cadastro de fornecedores.
-   Alertas de estoque baixo.
-   Previsão básica de reposição.
-   Dashboard e relatórios.

**Fora do MVP, podendo ser implementado futuramente:**

-   Cadastro de várias lojas ou filiais.
-   Múltiplos usuários e níveis avançados de permissão.
-   Recuperação de senha por SMS.
-   Controle de compras e pedidos de compra.
-   Integração com sistemas de vendas e PDV.
-   Emissão fiscal.
-   Controle avançado de lotes e validade.
-   Aplicativo mobile.
-   Integração com e-commerce.

------------------------------------------------------------------------

**Documento:** Especificação funcional e técnica inicial\
**Status:** Escopo do MVP\
**Produto:** Sistema de Controle e Previsão de Estoque
