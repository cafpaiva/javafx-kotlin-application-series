# Mr.Doc File Manager

Primeira aplicacao da serie de reproducoes em JavaFX com Kotlin, FXML, MVC, Clean Architecture, DDD, Clean Code e SOLID.

## Stack

- Kotlin
- JavaFX
- FXML
- Maven
- JUnit 5

## Arquitetura

```text
presentation  -> controllers, view models, FXML e CSS
application   -> casos de uso
domain        -> entidades, value objects e contratos
infrastructure -> implementacoes externas, como repositorios e futuros clients HTTP
```

O desktop usa MVC na borda de apresentacao e Clean Architecture no restante. A tela conhece um `ViewModel`; o controller chama casos de uso; os casos de uso dependem apenas de contratos do dominio.

## Executar

```bash
mvn javafx:run
```

## Testes

```bash
mvn test
```

## Gitflow sugerido

- `main`: versoes estaveis
- `develop`: integracao
- `feature/*`: novas telas e capacidades
- `release/*`: estabilizacao
- `hotfix/*`: correcoes urgentes

## Proximos microservicos

A aplicacao esta preparada para substituir `InMemoryDocumentRepository` por clients HTTP em `infrastructure`. Uma evolucao natural seria:

- `document-service`: metadados, busca e auditoria
- `storage-service`: upload, download e exclusao fisica
- `identity-service`: usuario, perfil e permissoes
