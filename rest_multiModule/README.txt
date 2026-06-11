settings maven del SAS -> C:\Users\spavondi\.m2\settings.xml

VERSION DDD- Customer + CRUD
Cliente (Customer) + CRUD completo.


##### Endpoints (REST):

POST /api/customers → crear cliente
GET /api/customers/{id} → obtener cliente
PUT /api/customers/{id} → actualizar cliente
DELETE /api/customers/{id} → eliminar cliente
GET /api/customers → listar clientes

#### Reglas de dominio (DDD):

- Email debe ser válido y en minúsculas (Value Object Email)
- Nombre no puede estar vacío (Value Object CustomerName)
- Un cliente tiene identidad CustomerId (Value Object basado en UUID)
- No se pueden crear dos clientes con el mismo email (regla de negocio → servicio de dominio)


✅ domain (puro negocio)
Entidad Customer
Value Objects: CustomerId, CustomerName, CustomerEmail
Servicio de dominio: CustomerUnique (regla “email único”)

✅ application
Repositorio como puerto: CustomerRepositoryCrud (interfaz)

Use cases:
CreateCustomerUseCase
GetCustomerUseCase
UpdateCustomerUseCase
DeleteCustomerUseCase
ListCustomersUseCase

(Opcional) DTOs de application, pero aquí lo haremos simple y dejaremos DTOs REST en infrastructure.

✅ infrastructure
Implementación in-memory del repo: InMemoryCustomerRepository

REST:
CustomerResource

DTOs REST (request/response)
Mapper (convertir Customer ↔ DTO)

Manejo simple de errores (en Fase 5 lo refinamos con ExceptionMapper global)

✅ boot
Igual que ahora: RestApplication y server.xml




VERSION MODULOS
rest_multiModule/                       (📌 proyecto raíz)
├─ pom.xml                                (✅ PARENT - packaging pom)
│
├─ domain/                                (✅ módulo JAR)
│  ├─ pom.xml
│  └─ src/main/java/com/empresa/model/
│     └─ Greeting.java
│
├─ application/                           (✅ módulo JAR)
│  ├─ pom.xml
│  └─ src/main/java/com/empresa/
│     ├─ port/in
│     │  └─ GreetingPort.java
│     └─ service/              (useCase)
│        └─ GetGreetingUseCase.java
│
├─ infrastructure/                        (✅ módulo JAR)
│  ├─ pom.xml
│  └─ src/main/java/com/empresa/adapters/
│     ├─ in/rest/
│     │  └─ HelloResource.java
│     └─ out/fake/
│        └─ GreetingFakeAdapter.java
│
└─ boot/                                  (✅ módulo WAR - lo despliega Liberty)
   ├─ pom.xml
   ├─ src/main/java/com/empresa/  (rest)
   │  └─ RestApplication.java
   └─ src/main/liberty/config/
      └─ server.xml