🏥 Clínica Estética API

📖 Sobre o projeto
Este projeto eu desenvolvi uma API Rest, para uma clínica estética, utilizando a arquitetura do clean
Architecture, desenvolvendo um projeto com código mais limpo, desacoplado, e de fácil manutenção.

O sistema possui dois principais contextos:

Cadastro de pacientes;
Agendamento de consultas.

Meu objetivo com este projeto foi colocar em prática conhecimento sobre arquitetura de software,
organização de pacotes, classes, boas práticas de programação 
orientada a objetos, e API REST.

🚀 Funcionalidades
Pacientes
✅ Cadastrar paciente
✅ Listar pacientes
✅ Atualizar informações do paciente
✅ Excluir paciente
Consultas
✅ Agendar consulta
✅ Listar consultas
✅ Cancelar consulta

🏗️ Arquitetura

*//
src 
├── application │ 
├── usecases │ 
└── gateways │ 
├── domain │ 
├── entities │ 

└── regras de negócio │ 
├── infrastructure │ 
├── controller │ 
├── persistence │ 
├── mapper │ 

├── config │ 

└── repository │ 
└── main
//*

CADA CAMADA NA CLEAN ARCHITECTURE, POSSUI UMA RESPONSABILIDADE, COMO :

DOMAIN
Esta camada, não depende da aplicação,e deve contér regras puras de negócio da aplicação.

INFRAESTRUTURE
Esta camada, faz a comunicação entre as camadas de domain, e infraestruture , nesta camada estão:
Controllers REST;
Implementações dos Repositórios;
Configurações do Spring;
Mapeamentos entre entidades;
Persistência utilizando Spring Data JPA.

APPLICATION
Responsável pelos casos de uso, a aplicação não conhece classes, apenas interfaces(gateways);

📚 Tecnologias utilizadas
Java 21
Spring Boot
Spring Data JPA
Hibernate
Maven
MySQL
Bean Validation
REST API

🎯 Conceitos praticados
Clean Architecture
Inversão de Dependência (Dependency Inversion)
Injeção de Dependências
Programação Orientada a Objetos (POO)
Separação de Responsabilidades (SRP)
Casos de Uso (Use Cases)
Gateways
DTOs
Mappers
Tratamento de exceções
Validações de negócio
Persistência com JPA



