# PESCD — Programa de Estágio e Supervisão de Créditos Discentes

> Projeto desenvolvido para a disciplina **Desenvolvimento de Software para a Web 1 (DSW1)**  
> Universidade Federal de São Carlos — UFSCar

---

## Sobre o projeto

O **PESCD** é um sistema web para gerenciamento de estágios e créditos discentes. A plataforma centraliza o fluxo de documentação entre alunos, professores supervisores, professores responsáveis e secretários, permitindo o acompanhamento de cada etapa do processo — da abertura de uma oferta até a aprovação final do relatório.

---

## Perfis de usuário

| Perfil | Autenticação | Responsabilidades |
|---|---|---|
| **Visitante** | Não | Visualiza ofertas e quantidade de inscritos |
| **Administrador** | Sim | Gerencia cadastro de usuários (Secretário e Professor) |
| **Secretário** | Sim | Cria, acompanha e encerra ofertas |
| **Aluno** | Sim | Envia documentação e acompanha status dos envios |
| **Professor Supervisor** | Sim | Aprova plano de trabalho e relatório do aluno supervisionado |
| **Professor Responsável** | Sim | Acompanha a oferta e dá aprovação final no relatório |

---

## Tecnologias

- **Java 21**
- **Spring Boot 3.x**
- **Spring MVC**
- **Spring Data JPA** — persistência com `CrudRepository`
- **Thymeleaf** — templates HTML
- **Spring Security** — autenticação e controle de acesso por perfil
- **Banco de dados** — a definir (compatível com MySQL, PostgreSQL e Apache Derby)

---

## Status do projeto

```
[✓] Modelagem das entidades de persistência
[✓] Repositories e DAOs
[ ] Controllers
[ ] Views (Thymeleaf)
[ ] Autenticação e controle de acesso (Spring Security)
[ ] Internacionalização (pt-BR / en)
[ ] Tratamento de erros
[ ] Dados de exemplo (DataInitializer)
```

---

## Estrutura de pacotes

```
src/main/java/
└── br.ufscar.dc.dsw.pescd/
    ├── config/          # Configurações de segurança (WebSecurityConfig)
    ├── controllers/     # Controllers Spring MVC
    ├── dto/             # Objetos de transferência de dados (forms, records)
    ├── repositories/    # Entidades @Entity, interfaces DAO e classes Repository
    └── PescdApplication.java
```

---

## Modelo de dados

As entidades centrais do sistema e seus relacionamentos:

- **Usuario** — representa todos os perfis autenticados do sistema
- **Oferta** — criada pelo Secretário, vinculada a um Professor Responsável
- **Inscricao** — liga um Aluno a uma Oferta; registra o Professor Supervisor
- **PlanoTrabalho** — enviado pelo Aluno, aprovado pelo Professor Supervisor
- **Relatorio** — aprovado pelo Supervisor e, em seguida, pelo Professor Responsável
- **Documento** — arquivos enviados pelo Aluno dentro de uma inscrição
- **LogErro** — registra erros da aplicação para fins de auditoria

---

## Como executar

> ⚠️ O banco de dados ainda não foi configurado. As instruções abaixo serão atualizadas após a escolha do SGBD.

```bash
# Clone o repositório
git clone https://github.com/<seu-usuario>/pescd.git
cd pescd

# Compile e execute
./mvnw spring-boot:run
```

Acesse em: `http://localhost:8080`

---

## Regras de negócio relevantes

- Ofertas **encerradas** ficam disponíveis apenas para leitura em todos os perfis
- O Professor Supervisor é definido no momento em que o Aluno envia o plano de trabalho
- O Professor Responsável é definido no momento do cadastro da oferta
- O sistema será internacionalizado em **português** e **inglês**
- Todos os erros são tratados com página amigável e registro em log

---

## Autor

Desenvolvido como projeto acadêmico para a disciplina DSW1 — UFSCar.
