# Diagrama de classes

Diagrama em [Mermaid](https://mermaid.js.org/), renderizado automaticamente pelo GitHub e pelo IntelliJ (com o plugin Mermaid).

```mermaid
classDiagram
    direction LR

    class Main {
        +main(String[] args)
    }

    class Menu {
        -Scanner scanner
        -LibraryService libraryService
        +showMenu()
        -createLoan()
        -returnBook()
        -selectBook() Book
        -selectCustomer() Customer
        -readInt() int
    }

    class LibraryService {
        -Library library
        -LoanService loanService
        +addBook(Book)
        +addCustomer(Customer)
        +registerLoan(Customer, Book)
        +markBookAsDelivered(int loanId)
        +searchBook(String) List~Book~
        +searchCustomer(String) List~Customer~
        +getLoans() List~Loan~
    }

    class LoanService {
        +createLoan(Customer, Book) Loan
    }

    class Library {
        -List~Book~ books
        -List~Author~ authors
        -List~Customer~ customers
        -List~Loan~ loans
        +addBook(Book)
        +addCustomer(Customer)
        +addLoan(Loan)
        +listBooks()
        +listCustomer()
        +listLoans()
        +markBookAsDelivered(int loanId)
    }

    class Book {
        -Integer id
        -String title
        -Author author
        -Boolean available
        -LocalDate registrationDate
        -LocalDate lastUpdatedDate
        +setAvailable(Boolean)
    }

    class Author {
        -Integer id
        -String name
        -LocalDate dateOfBirth
    }

    class Customer {
        -Integer id
        -String name
        -String email
    }

    class Loan {
        -int id
        -Customer customer
        -Book book
        -LocalDate loanDate
        -LocalDate returnDate
        +isActive() boolean
        +markAsReturned()
    }

    class BookSearch {
        +search(String term) List~Book~
    }

    class CustomerSearch {
        +search(String term) List~Customer~
    }

    class LibraryCsvLoader {
        +load(Path) LibraryData
    }

    class LibraryData {
        <<record>>
        List~Book~ books
        List~Customer~ customers
        List~Loan~ loans
    }

    Main --> Menu
    Menu --> LibraryService
    LibraryService --> Library
    LibraryService --> LoanService
    LoanService ..> Loan : cria
    Library "1" o-- "*" Book
    Library "1" o-- "*" Author
    Library "1" o-- "*" Customer
    Library "1" o-- "*" Loan
    Book --> Author
    Loan --> Book
    Loan --> Customer
    Library ..> LibraryCsvLoader : carrega dados
    LibraryCsvLoader ..> LibraryData : devolve
    Library ..> BookSearch
    Library ..> CustomerSearch
```

## Camadas

| Camada | Classes | Papel |
|---|---|---|
| Entrada | `Main`, `Menu` | Inicia o programa e conversa com o usuário |
| Serviço | `LibraryService`, `LoanService` | Coordena as operações e aplica as regras de empréstimo |
| Modelo | `Library`, `Book`, `Author`, `Customer`, `Loan` | Guarda os dados em memória |
| Apoio | `BookSearch`, `CustomerSearch`, `LibraryCsvLoader`, `LibraryData` | Busca e carga inicial |

## Observações

- `Library.authors` existe, mas nunca é preenchida: o autor só é acessível por meio do `Book`.
- `Author.dateOfBirth` existe, mas nunca é preenchido.
- O `BookCsvLoader` continua no código, mas nenhuma classe o usa (ele lia o antigo `livros.csv`, já removido), por isso não aparece no diagrama.
- Os ids de `Book`, `Author`, `Customer` e `Loan` são gerados por um contador estático que começa em 1.
