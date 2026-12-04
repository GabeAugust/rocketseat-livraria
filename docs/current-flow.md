# Fluxo atual do programa

Descreve o que o programa faz hoje, do início ao fim.

## 1. Inicialização

1. `Main` cria um `Menu` e chama `showMenu()`.
2. O `Menu` cria um `LibraryService` com uma nova `Library`.
3. A `Library` lê o `biblioteca.csv` (caminho relativo ao diretório onde o programa roda) com o `LibraryCsvLoader`:
   - pula a linha de cabeçalho;
   - cada linha vira um `Loan`;
   - livros são agrupados pelo título e clientes pelo e-mail, então um livro ou cliente repetido no arquivo vira um único objeto;
   - se o `returnDate` estiver vazio, o empréstimo está pendente e o livro começa como **indisponível**.
4. O menu aparece e fica em loop até o usuário digitar `0`.

## 2. Menu principal

```mermaid
flowchart TD
    A([Início]) --> B["Carrega biblioteca.csv"]
    B --> C["Mostra o menu e lê a opção"]
    C --> D{"Opção"}
    D -->|1| E["Lista todos os livros"]
    D -->|2| F["Pede título e autor e cadastra o livro"]
    D -->|3| G["Busca e mostra os livros encontrados"]
    D -->|4| H["Lista os clientes"]
    D -->|5| I["Pede nome e e-mail e cadastra o cliente"]
    D -->|6| J["Fluxo de empréstimo"]
    D -->|7| K["Lista empréstimos pendentes"]
    D -->|8| L["Fluxo de devolução"]
    D -->|0| M["Mostra Encerrando..."]
    D -->|outra| N["Mostra Opção inválida!"]
    E --> C
    F --> C
    G --> C
    H --> C
    I --> C
    J --> C
    K --> C
    L --> C
    N --> C
    M --> Z([Fim])
```

- A opção é lida como texto e convertida em número. Se não for um número, vira `-1` e cai em "Opção inválida!".
- A opção `5` recusa e-mail fora do padrão `texto@dominio.ext`: o cliente não é criado e o erro aparece na tela.

## 3. Fluxo de empréstimo (opção 6)

```mermaid
flowchart TD
    A(["Opção 6"]) --> B["Pede título, autor ou id do livro"]
    B --> C{"Achou algum livro?"}
    C -->|Não| X["Nenhum livro encontrado"]
    C -->|Sim| D["Pega o primeiro resultado"]
    D --> E{"Está disponível?"}
    E -->|Não| Y["Esse livro não pode ser emprestado"]
    E -->|Sim| F{"Confirma o livro? s/n"}
    F -->|n| W([Volta ao menu])
    F -->|s| G["Pede nome, e-mail ou id do cliente"]
    G --> H{"Achou algum cliente?"}
    H -->|Não| Z["Nenhum cliente encontrado"]
    H -->|Sim| I{"Confirma o cliente? s/n"}
    I -->|n| W
    I -->|s| J["LoanService cria o Loan e marca o livro como indisponível"]
    J --> K["Library guarda o empréstimo"]
    K --> L["Empréstimo realizado"]
    X --> W
    Y --> W
    Z --> W
    L --> W
```

Pontos importantes:

- A busca usa só o **primeiro** resultado, o de maior pontuação. Para escolher com precisão, use o id.
- A pontuação da busca vai de 100 (id exato) até 10 (trecho no meio do nome). Título exato e começo do título pontuam mais que o nome do autor.
- Se o livro já estiver emprestado, o fluxo termina antes de pedir o cliente.

## 4. Fluxo de devolução (opção 8)

```mermaid
flowchart TD
    A(["Opção 8"]) --> B["Busca e confirma o cliente"]
    B --> C{"Cliente escolhido?"}
    C -->|Não| W([Volta ao menu])
    C -->|Sim| D["Lista os empréstimos pendentes do cliente"]
    D --> E{"Tem algum pendente?"}
    E -->|Não| X["Esse cliente não tem nenhum empréstimo pendente"]
    E -->|Sim| F["Pede o id do empréstimo, ou 0 para cancelar"]
    F --> G{"Valor digitado"}
    G -->|0| Y["Devolução cancelada"]
    G -->|id fora da lista| H["Mostra erro e pede de novo"]
    H --> F
    G -->|id da lista| I{"Confirma a devolução? s/n"}
    I -->|n| Y
    I -->|s| J["Loan recebe a data de devolução de hoje"]
    J --> K["Livro volta a ficar disponível"]
    K --> L["Devolução registrada"]
    X --> W
    Y --> W
    L --> W
```

- Só empréstimos pendentes **do cliente escolhido** podem ser devolvidos.
- Um texto ou número que não esteja na lista não derruba o programa: a pergunta se repete até o usuário acertar ou digitar `0`.

## 5. Regras de negócio

| Regra | Onde fica |
|---|---|
| Livro emprestado não pode ser emprestado de novo | `LoanService.createLoan` (lança `IllegalStateException`) |
| Empréstimo já devolvido não pode ser devolvido outra vez | `Library.markBookAsDelivered` (lança `IllegalStateException`) |
| E-mail do cliente precisa ser válido | `Customer` (lança `IllegalArgumentException`) |
| Empréstimo pendente = `returnDate` nulo | `Loan.isActive()` |
| Mudar a disponibilidade atualiza `lastUpdatedDate` do livro | `Book.setAvailable` |

## 6. Limitações atuais

- Os dados não são gravados: livros, clientes e empréstimos criados somem ao fechar o programa.
- O `biblioteca.csv` só traz livros que têm ao menos um empréstimo. Um livro que nunca foi emprestado só existe se for cadastrado pelo menu.
- O CSV não aceita vírgula dentro de um campo.
- A listagem de livros (opção `1`) mostra todos, e não só os disponíveis como no enunciado original.
- Fim da entrada do teclado (Ctrl+Z no console do Windows) não é tratado.
