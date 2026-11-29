# POO-PROJETO-FINAL

API REST de uma oficina de manutenção de bicicletas, feita com Spring Boot para o projeto final da disciplina de Programação Orientada a Objetos.

## Equipe

- Wilson Pereira
- Matheus Soares Lima
- Luana Cabral
- Maysa Clara

## Sobre o sistema

O sistema organiza o trabalho de uma oficina de bicicletas: clientes, bicicletas, mecânicos, peças em estoque, serviços oferecidos e ordens de serviço. Quando uma ordem de serviço é concluída, as peças usadas saem do estoque automaticamente. Se faltar peça, a ordem não pode ser concluída.

## Tecnologias

- Java 17
- Spring Boot 4.2
- Spring Data JPA
- PostgreSQL 18
- Maven (com Maven Wrapper)
- springdoc-openapi 3.2 (Swagger)

## Requisitos da disciplina

| Requisito | Como foi atendido |
|---|---|
| Entidades em número igual ou maior que o de integrantes (4) | 8 entidades JPA: `Cliente`, `Endereco`, `Bicicleta`, `Mecanico`, `Peca`, `Servico`, `OrdemServico` e `ItemPeca`, além da classe-mãe `Pessoa` |
| Entidades modeladas com JPA | Pacote `entity`, com `@Entity`, `@Id`, `@OneToOne`, `@OneToMany`, `@ManyToOne` e `@ManyToMany` |
| Repositórios | 6 interfaces `JpaRepository` no pacote `repository`, com consultas pelo nome do método e consultas JPQL (`@Query`) |
| Serviços com regras de negócio | Pacote `service`, junto com os métodos das próprias entidades (veja "Regras de negócio") |
| Controladores REST | 6 controllers no pacote `controller` |
| Cadastro, consulta, atualização e exclusão | Todas as entidades principais têm `POST`, `GET`, `PUT` e `DELETE` |
| Banco de dados persistente | PostgreSQL 18 (não usa H2) |
| Pelo menos um DTO | 18 DTOs no pacote `dto`, com destaque para o `OrdemServicoResumoDTO` |
| Cardinalidades 1-1, 1-N e N-N | 1-1 em `Cliente` e `Endereco`; 1-N em `Cliente` e `Bicicleta`, `Bicicleta` e `OrdemServico`, `Mecanico` e `OrdemServico`; N-N em `OrdemServico` e `Servico` e em `OrdemServico` e `Peca` (pela `ItemPeca`) |
| Pacotes organizados | `config`, `controller`, `dto`, `entity`, `entity.enums`, `exception`, `repository` e `service` |
| Swagger | springdoc-openapi, em http://localhost:8080/swagger-ui.html |

## Andamento

- [x] Passo 1: análise e plano
- [x] Passo 2: banco de dados PostgreSQL
- [x] Passo 3: esqueleto do projeto e Swagger
- [x] Passo 4: Cliente, Endereço e Pessoa
- [x] Passo 5: Mecânico, Peça e Serviço
- [x] Passo 6: Bicicleta
- [x] Passo 7: Ordem de Serviço, ItemPeca, regras de negócio e DTO
- [x] Passo 8: testes pelo Swagger e revisão final

## Como preparar o banco de dados

Cada integrante precisa ter o PostgreSQL instalado no próprio computador.

1. Instale o PostgreSQL 18. No Windows, abra o PowerShell e rode o comando abaixo. Ele abre o instalador normal, com as telas de "Próximo".

   ```powershell
   winget install --id PostgreSQL.PostgreSQL.18 --source winget --exact --interactive
   ```

   Se preferir, baixe o instalador em https://www.postgresql.org/download/windows/. Durante a instalação, anote a senha que você escolher para o usuário `postgres` e mantenha a porta `5432`.

2. Crie o banco `oficina_bike`. No pgAdmin, clique com o botão direito em **Databases**, escolha **Create > Database...** e digite `oficina_bike`. Se preferir o terminal, rode o comando abaixo e digite a sua senha quando ela for pedida.

   ```powershell
   & "C:\Program Files\PostgreSQL\18\bin\psql.exe" -U postgres -h localhost -c "CREATE DATABASE oficina_bike;"
   ```

3. Na pasta do projeto, crie o seu arquivo `.env` a partir do modelo e coloque a sua senha do `postgres` na linha `DB_PASSWORD`.

   ```powershell
   Copy-Item .env.example .env
   notepad .env
   ```

O arquivo `.env` guarda a senha de cada integrante e está listado no `.gitignore`, por isso ele nunca vai para o GitHub. O `.env.example` é apenas o modelo, sem senha de verdade.

## Como rodar o projeto

É preciso ter o Java 17 (ou mais novo) instalado. O Maven não é obrigatório, porque o Maven Wrapper (`mvnw`) baixa a versão certa sozinho na primeira vez.

1. Prepare o banco de dados e o arquivo `.env`, como explicado acima.
2. Abra a pasta `POO-PROJETO-FINAL` no VS Code (Arquivo > Abrir Pasta). Abra exatamente essa pasta, porque o sistema procura o arquivo `.env` nela.
3. No terminal, dentro da pasta do projeto, rode o comando abaixo. No Linux ou no Mac, use `./mvnw spring-boot:run`.

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

4. Quando aparecer a mensagem `Started OficinaBikeApplication`, abra o Swagger no navegador: http://localhost:8080/swagger-ui.html
5. Para desligar o sistema, aperte `Ctrl + C` no terminal.

As tabelas do banco são criadas e atualizadas automaticamente pelo Hibernate quando o sistema liga.

## Roteiro de teste no Swagger

Com o sistema ligado e o banco vazio, abra http://localhost:8080/swagger-ui.html. Em cada operação, clique em **Try it out**, ajuste o corpo quando o roteiro pedir e clique em **Execute**. Os exemplos que já aparecem preenchidos funcionam.

1. **Clientes, `POST /clientes`:** use o exemplo. O cliente recebe o id 1.
2. **Bicicletas, `POST /bicicletas`:** use o exemplo, que já aponta para o cliente 1.
3. **Mecânicos, `POST /mecanicos`:** use o exemplo.
4. **Serviços, `POST /servicos`:** use o exemplo ("Revisão Geral", 120.00). Depois cadastre outro serviço trocando para `"nome": "Troca de Corrente"` e `"preco": 30.00`.
5. **Peças, `POST /pecas`:** use o exemplo ("Corrente 11 velocidades", com 10 em estoque). Depois cadastre outra peça com `"nome": "Câmara de ar aro 29"`, `"preco": 39.90`, `"quantidadeEstoque": 1` e `"estoqueMinimo": 2`.
6. **Ordens de Serviço, `POST /ordens-servico`:** use o corpo abaixo. O `valorTotal` deve vir 649.50, que é 120 + 30 + 2 × 189,90 + 3 × 39,90.

   ```json
   {
     "bicicletaId": 1,
     "mecanicoId": 1,
     "observacoes": "Barulho no câmbio e freio traseiro fraco",
     "servicoIds": [1, 2],
     "pecas": [
       { "pecaId": 1, "quantidade": 2 },
       { "pecaId": 2, "quantidade": 3 }
     ]
   }
   ```

7. **`PATCH /ordens-servico/{id}/iniciar`** com o id 1: o status passa para `EM_ANDAMENTO`.
8. **`PATCH /ordens-servico/{id}/concluir`** com o id 1: a resposta é **409**, porque só há 1 câmara de ar e a ordem precisa de 3. Em **`GET /pecas`**, confira que nenhuma peça saiu do estoque.
9. **`PUT /ordens-servico/{id}`** com o id 1 e o corpo abaixo, que usa só 1 câmara de ar. O `valorTotal` passa para 569.70.

   ```json
   {
     "mecanicoId": 1,
     "observacoes": "Barulho no câmbio e freio traseiro fraco",
     "servicoIds": [1, 2],
     "pecas": [
       { "pecaId": 1, "quantidade": 2 },
       { "pecaId": 2, "quantidade": 1 }
     ]
   }
   ```

10. **`PATCH /ordens-servico/{id}/concluir`** com o id 1: agora o status vira `CONCLUIDA`. Em **`GET /pecas`**, a corrente fica com 8 unidades e a câmara de ar com 0. A câmara também passa a aparecer em **`GET /pecas/estoque-baixo`**.
11. **Clientes, `GET /clientes/{id}/historico`** com o id 1: aparece o resumo da ordem (o `OrdemServicoResumoDTO`), só com número, data, status, valor total e bicicleta.
12. **Testes de erro:** cadastre o mesmo cliente de novo (409, CPF repetido), tente `DELETE /clientes/{id}` com o id 1 (409, o cliente tem bicicleta), repita o `PUT` da ordem 1 (409, ordem concluída) e faça `GET /clientes/{id}` com o id 999 (404).

## Organização dos pacotes

Todo o código fica em `src/main/java/br/com/oficinabike`, separado por função:

| Pacote | O que guarda |
|---|---|
| `config` | Configurações gerais, como as informações do Swagger |
| `controller` | Os endpoints da API, que recebem as requisições HTTP |
| `service` | As regras de negócio |
| `repository` | O acesso ao banco de dados com Spring Data JPA |
| `entity` | As classes que viram tabelas no banco |
| `entity.enums` | As listas fixas de opções, como o tipo de cubo e o status da ordem de serviço |
| `dto` | Os formatos de dados que entram e saem da API |
| `exception` | Os erros personalizados e o tratamento das mensagens de erro |

As configurações ficam em `src/main/resources/application.properties`. A senha do banco não fica nesse arquivo: ela é lida do `.env`.

## Entidades e relacionamentos

| Entidade | Descrição |
|---|---|
| `Pessoa` | Classe abstrata com os dados comuns de uma pessoa: nome, CPF, telefone e e-mail. Usa `@MappedSuperclass`, então não vira tabela própria: os campos dela vão para a tabela de cada classe filha. |
| `Cliente` | Herda de `Pessoa`. É o dono das bicicletas e guarda também a data de cadastro. |
| `Endereco` | Endereço do cliente: rua, número, complemento, bairro, cidade, estado e CEP. |
| `Mecanico` | Herda de `Pessoa`. É o funcionário que faz os consertos e tem uma especialidade, como "Suspensão". |
| `Peca` | Peça do estoque: nome, marca, preço, quantidade em estoque e estoque mínimo. A própria classe sabe dar baixa no estoque e recusa a baixa quando não há quantidade suficiente. |
| `Servico` | Serviço de mão de obra do catálogo da oficina, como "Revisão Geral", com descrição e preço. |
| `Bicicleta` | Bicicleta de um cliente: marca, modelo, cor, aro, tamanho do quadro e tipo de cubo. |
| `TipoCubo` | Enum com os tipos de cubo aceitos: `K7` ou `CATRACA`. |
| `OrdemServico` | O atendimento de uma bicicleta: data de abertura, data de conclusão, status, observações, valor total, mecânico responsável, serviços feitos e peças usadas. As regras do atendimento ficam dentro dela. |
| `ItemPeca` | Uma peça usada numa ordem de serviço, com a quantidade e o preço da peça no dia em que ela entrou na ordem. |
| `StatusOrdemServico` | Enum com as etapas da ordem: `ABERTA`, `EM_ANDAMENTO`, `CONCLUIDA` e `CANCELADA`. |

Os três tipos de relacionamento pedidos na disciplina aparecem assim:

- **1-1, Cliente e Endereco:** cada cliente tem exatamente um endereço, e cada endereço pertence a um só cliente. No banco, a coluna `endereco_id` da tabela `cliente` é única e aponta para a tabela `endereco`. O endereço é salvo, atualizado e excluído junto com o cliente (cascata).
- **1-N, Cliente e Bicicleta:** um cliente pode ter várias bicicletas, e cada bicicleta tem um único dono. No banco, a tabela `bicicleta` tem a coluna `cliente_id`, que aponta para o cliente. No Java, a `Bicicleta` tem o atributo `cliente` (`@ManyToOne`) e o `Cliente` tem a lista `bicicletas` (`@OneToMany`).
- **1-N, Bicicleta e OrdemServico / Mecanico e OrdemServico:** uma bicicleta pode passar por vários atendimentos, e um mecânico atende várias ordens. A tabela `ordem_servico` tem as colunas `bicicleta_id` e `mecanico_id`.
- **N-N, OrdemServico e Servico:** uma ordem pode ter vários serviços, e o mesmo serviço aparece em várias ordens. É um `@ManyToMany`, e o banco guarda as ligações na tabela intermediária `ordem_servico_servico`.
- **N-N com dados extras, OrdemServico e Peca:** uma ordem usa várias peças, e a mesma peça aparece em várias ordens. Como é preciso guardar a quantidade e o preço do dia, a ligação vira a entidade `ItemPeca` (tabela `item_peca`), que tem um `@ManyToOne` para a ordem e outro para a peça.

## DTOs

A API nunca expõe as entidades diretamente. Os dados entram por DTOs de entrada (`...RequestDTO` e `OrdemServicoAtualizacaoDTO`), que também fazem as validações, e saem por DTOs de resposta (`...ResponseDTO`). Os DTOs são `records` do Java.

O destaque é o **`OrdemServicoResumoDTO`**, usado no histórico de manutenções do cliente e na lista de ordens. Ele traz só o número da ordem, a data, o status, o valor total e a bicicleta. A consulta do repositório monta o DTO direto no banco (`SELECT new ...OrdemServicoResumoDTO(...)`), então o SQL gerado busca apenas essas colunas, sem carregar peças, serviços e mecânico:

```sql
select os1_0.id, os1_0.data_abertura, os1_0.status, os1_0.valor_total, b1_0.marca, b1_0.modelo
from ordem_servico os1_0
join bicicleta b1_0 on b1_0.id = os1_0.bicicleta_id
where b1_0.cliente_id = ?
order by os1_0.data_abertura desc
```

## Conceitos de POO aplicados

- **Abstração e herança:** `Pessoa` é uma classe abstrata com os dados comuns de uma pessoa, e `Cliente` e `Mecanico` herdam dela. As exceções também usam herança: `EstoqueInsuficienteException` é filha de `RegraNegocioException`.
- **Encapsulamento:** todos os atributos são privados. Na `OrdemServico`, o status e o valor total não têm método "set": eles só mudam pelos métodos `iniciar()`, `concluir()`, `cancelar()`, `substituirServicos()` e `substituirPecas()`, que aplicam as regras. A `Peca` protege o próprio estoque no método `baixarEstoque()`, e as listas da ordem são devolvidas somente para leitura.
- **Polimorfismo:** o `TratadorDeErros` trata qualquer `RegraNegocioException`. Como uma `EstoqueInsuficienteException` também é uma `RegraNegocioException`, ela é tratada pelo mesmo código, sem nenhum `if` a mais.
- **Composição:** o `Cliente` tem um `Endereco`, e a `OrdemServico` é formada por itens (`ItemPeca`) que só existem dentro dela.
- **Enum com comportamento:** o `StatusOrdemServico` tem o método `permiteAlteracao()`, que diz se a ordem ainda pode ser alterada.

## Endpoints

### Clientes

| Método | Caminho | O que faz |
|---|---|---|
| GET | `/clientes` | Lista todos os clientes em ordem alfabética |
| GET | `/clientes/{id}` | Busca um cliente pelo id |
| GET | `/clientes/{id}/bicicletas` | Lista as bicicletas de um cliente |
| GET | `/clientes/{id}/historico` | Histórico de manutenções do cliente, com o `OrdemServicoResumoDTO` |
| POST | `/clientes` | Cadastra um cliente junto com o endereço |
| PUT | `/clientes/{id}` | Atualiza os dados e o endereço de um cliente |
| DELETE | `/clientes/{id}` | Exclui um cliente e o endereço dele, se ele não tiver bicicletas |

Exemplo de corpo para cadastrar ou atualizar um cliente:

```json
{
  "nome": "Maria Souza",
  "cpf": "52998224725",
  "telefone": "11987654321",
  "email": "maria.souza@email.com",
  "endereco": {
    "rua": "Rua das Flores",
    "numero": "123",
    "complemento": "Apto 12",
    "bairro": "Centro",
    "cidade": "São Paulo",
    "estado": "SP",
    "cep": "01001000"
  }
}
```

### Bicicletas

| Método | Caminho | O que faz |
|---|---|---|
| GET | `/bicicletas` | Lista todas as bicicletas com o nome do dono |
| GET | `/bicicletas/{id}` | Busca uma bicicleta pelo id |
| POST | `/bicicletas` | Cadastra uma bicicleta para um cliente |
| PUT | `/bicicletas/{id}` | Atualiza os dados de uma bicicleta, inclusive o dono |
| DELETE | `/bicicletas/{id}` | Exclui uma bicicleta que não tem ordens de serviço |

Exemplo de corpo para cadastrar ou atualizar uma bicicleta (o `clienteId` é o id do dono):

```json
{
  "marca": "Caloi",
  "modelo": "Explorer Sport",
  "cor": "Preta",
  "aro": "29",
  "tamanhoQuadro": "M",
  "tipoCubo": "K7",
  "clienteId": 1
}
```

### Mecânicos

| Método | Caminho | O que faz |
|---|---|---|
| GET | `/mecanicos` | Lista todos os mecânicos em ordem alfabética |
| GET | `/mecanicos/{id}` | Busca um mecânico pelo id |
| POST | `/mecanicos` | Cadastra um mecânico |
| PUT | `/mecanicos/{id}` | Atualiza os dados de um mecânico |
| DELETE | `/mecanicos/{id}` | Exclui um mecânico que não tem ordens de serviço |

### Peças

| Método | Caminho | O que faz |
|---|---|---|
| GET | `/pecas` | Lista todas as peças em ordem alfabética |
| GET | `/pecas/estoque-baixo` | Lista as peças com estoque igual ou abaixo do estoque mínimo |
| GET | `/pecas/{id}` | Busca uma peça pelo id |
| POST | `/pecas` | Cadastra uma peça no estoque |
| PUT | `/pecas/{id}` | Atualiza os dados e a quantidade em estoque de uma peça |
| DELETE | `/pecas/{id}` | Exclui uma peça que nunca foi usada em ordens de serviço |

### Serviços

| Método | Caminho | O que faz |
|---|---|---|
| GET | `/servicos` | Lista todos os serviços em ordem alfabética |
| GET | `/servicos/{id}` | Busca um serviço pelo id |
| POST | `/servicos` | Cadastra um serviço no catálogo |
| PUT | `/servicos/{id}` | Atualiza um serviço do catálogo |
| DELETE | `/servicos/{id}` | Exclui um serviço que nunca foi usado em ordens de serviço |

### Ordens de Serviço

| Método | Caminho | O que faz |
|---|---|---|
| GET | `/ordens-servico` | Lista o resumo de todas as ordens, das mais novas para as mais antigas |
| GET | `/ordens-servico/{id}` | Mostra todos os detalhes de uma ordem, com serviços e peças |
| POST | `/ordens-servico` | Abre uma ordem de serviço para uma bicicleta |
| PUT | `/ordens-servico/{id}` | Altera o mecânico, as observações, os serviços e as peças de uma ordem aberta ou em andamento |
| PATCH | `/ordens-servico/{id}/iniciar` | Coloca uma ordem `ABERTA` em andamento |
| PATCH | `/ordens-servico/{id}/concluir` | Conclui a ordem e tira as peças do estoque |
| PATCH | `/ordens-servico/{id}/cancelar` | Cancela uma ordem aberta ou em andamento |
| DELETE | `/ordens-servico/{id}` | Exclui uma ordem que não foi concluída |

Exemplo de corpo para abrir uma ordem de serviço. Os `servicoIds` são os ids dos serviços do catálogo, e cada item de `pecas` diz qual peça será usada e quantas unidades:

```json
{
  "bicicletaId": 1,
  "mecanicoId": 1,
  "observacoes": "Barulho no câmbio e freio traseiro fraco",
  "servicoIds": [1, 2],
  "pecas": [
    { "pecaId": 1, "quantidade": 2 },
    { "pecaId": 2, "quantidade": 1 }
  ]
}
```

O corpo do `PUT` é igual, só que sem o `bicicletaId`, porque a bicicleta de uma ordem não muda.

## Regras de negócio

- Não é possível ter dois clientes com o mesmo CPF, nem dois mecânicos com o mesmo CPF.
- Toda bicicleta precisa de um dono que já esteja cadastrado.
- Um cliente que tem bicicletas não pode ser excluído. Antes é preciso excluir as bicicletas ou passá-las para outro dono.
- O CPF precisa ser válido (os dígitos verificadores são conferidos). CPF, telefone e CEP são enviados só com números.
- Não é possível ter dois serviços com o mesmo nome, mesmo que a diferença seja só entre letras maiúsculas e minúsculas.
- Preços precisam ser maiores que zero e ter no máximo 2 casas decimais. Quantidades em estoque não podem ser negativas.
- Uma peça está com estoque baixo quando a quantidade em estoque é igual ou menor que o estoque mínimo. A resposta de cada peça mostra isso no campo `estoqueBaixo`.
- Uma peça só sai do estoque se houver quantidade suficiente. Caso contrário, a operação é recusada com a mensagem "Estoque insuficiente para a peça...".

### Ordem de serviço

- Toda ordem começa `ABERTA`. Ela pode ser iniciada (`EM_ANDAMENTO`), concluída (`CONCLUIDA`) ou cancelada (`CANCELADA`). Só é possível iniciar uma ordem que está `ABERTA`.
- O valor total é calculado sozinho: a soma dos preços dos serviços mais a soma de quantidade vezes preço de cada peça. Ele é recalculado sempre que os serviços ou as peças mudam.
- Cada peça entra na ordem com o preço do dia. Se o preço da peça mudar depois, o valor da ordem não muda.
- Se a mesma peça for enviada duas vezes, as quantidades são somadas. Se o mesmo serviço for enviado duas vezes, ele conta uma vez só.
- **Ao concluir**, o sistema confere primeiro o estoque de todas as peças. Se faltar qualquer uma, a ordem não é concluída, nenhuma peça sai do estoque e a mensagem lista tudo o que falta. Se houver estoque para todas, as quantidades saem do estoque e a data de conclusão é registrada.
- Para ser concluída, a ordem precisa ter pelo menos um serviço ou uma peça.
- Uma ordem `CONCLUIDA` ou `CANCELADA` não pode mais ser alterada.
- Uma ordem `CONCLUIDA` não pode ser excluída, porque faz parte do histórico do cliente.
- Bicicletas e mecânicos com ordens de serviço, e peças e serviços já usados em alguma ordem, não podem ser excluídos.

## Respostas de erro

Todos os erros voltam no mesmo formato, com `status`, `mensagem`, `dataHora` e a lista `campos`, que aponta cada campo inválido.

```json
{
  "status": 409,
  "mensagem": "Já existe um cliente cadastrado com o CPF 52998224725",
  "dataHora": "2026-11-24T02:52:55.99",
  "campos": []
}
```

| Status | Quando acontece |
|---|---|
| 400 Bad Request | Algum campo está inválido, o JSON está mal formatado ou um parâmetro do caminho tem o tipo errado, como um id com letras |
| 404 Not Found | O registro procurado não existe |
| 409 Conflict | Uma regra de negócio foi violada, como um CPF repetido ou falta de estoque ao concluir uma ordem |
