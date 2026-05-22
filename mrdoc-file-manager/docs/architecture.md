# Architecture

## Decisoes

- FXML fica isolado em `presentation/view`.
- Controllers nao carregam regra de negocio; eles coordenam bindings e eventos da tela.
- Casos de uso recebem portas do dominio, mantendo inversao de dependencia.
- Entidades e value objects ficam no dominio e nao dependem de JavaFX.
- A implementacao atual usa dados em memoria para acelerar a primeira entrega visual.

## Fluxo

```text
FXML -> HomeController -> DashboardViewModel -> ListDashboardUseCase -> DocumentRepository
```

## Evolucao para microservicos

Trocar `InMemoryDocumentRepository` por um adapter HTTP mantendo a porta `DocumentRepository`.
