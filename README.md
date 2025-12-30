# Clean Architecture

Se organiza en capas concéntricas donde las dependencias siempre apuntan hacia el dominio. La idea principal es **proteger la lógica de negocio del cambio**.

Capas principales:

- Domain
- Application
- Adapters (In / Out)

Los frameworks, la base de datos y la UI son detalles externos.

![imagen](/images/CleanArchitecture2.png)

## Domain

Es el núcleo del negocio. No depende de nada.

Contiene:

- Entidades
- Value Objects
- Reglas de negocio puras
- (A veces) Domain Services

Acá va qué hace el sistema, no cómo se usa ni cómo se persiste.

## Application

Orquesta casos de uso. Depende del dominio, pero no de frameworks ni infraestructura.

Contiene:

- Implementa los casos de uso
- Coordina entidades del dominio
- Ejecuta reglas, transacciones, validaciones de flujo

Responde a "qué pasa cuando el usuario hace X".

### Application Port In

Interfaces que definen cómo se puede usar la aplicación.

Contiene:

- Representan los casos de uso
- Son contratos que la capa externa debe cumplir

Define qué operaciones expone la app.

### Application Port Out

Interfaces que definen qué necesita la aplicación del exterior.

Contiene:

- Persistencia
- APIs externas
- Mensajería
- Email, etc

## Adapter

Conecta el mundo externo con la aplicación. Depende de application, nunca al revés.

### Adapter In

Cómo entra una solicitud al sistema.

Contiene:

- Controllers (REST, GraphQL)
- Handlers (CLI, eventos)
- UI adapters

Traduce el mundo externo al lenguaje de la app.

### Adapter Out

Cómo la aplicación habla con cosas externas.

Contiene:

- Repositorios
- Clients HTTP
- DB, Kafka, Redis, etc

