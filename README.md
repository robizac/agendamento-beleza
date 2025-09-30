# 💇‍♂️ Beauty Appointments - Tech Challenge

[![Java](https://img.shields.io/badge/Java-21-red)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)](https://spring.io/projects/spring-boot)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](./LICENSE)
[![Build](https://github.com/seu-usuario/beauty-appointments/actions/workflows/maven.yml/badge.svg)](https://github.com/seu-usuario/beauty-appointments/actions)

## 📖 Sobre o Projeto
Este projeto faz parte do **Tech Challenge (MBA Arquitetura de Software - FIAP)**  
Objetivo: desenvolver um **sistema de agendamento de serviços de beleza**, aplicando **Clean Architecture, DDD, TDD, testes automatizados e CI/CD**.

Principais funcionalidades:
- Cadastro de estabelecimentos, profissionais e serviços  
- Agendamento, cancelamento e reagendamento de horários  
- Confirmação e lembretes (notificações)  
- Avaliações de profissionais e estabelecimentos  
- Busca e filtragem de serviços por preço, localização e disponibilidade  
- Integração com calendários externos (Google/Outlook)  

---

## 🏗️ Arquitetura
O projeto segue **Clean Architecture (Hexagonal)**:

beauty-appointments/
├── domain/ # Entidades e regras de negócio (puro Java)
├── application/ # Casos de uso (ports in/out)
└── adapters/
├── web/ # Controllers REST
├── persistence-jpa/ # Repositórios JPA + Flyway
├── notifications/ # Adapter de lembretes
└── calendar/ # Adapter de calendário externo

---

## 🚀 Como rodar localmente

### Pré-requisitos
- [Java 21](https://adoptium.net/)  
- [Maven 3.9+](https://maven.apache.org/)  
- [Docker](https://www.docker.com/) (para rodar banco de dados)

### Clonar o repositório
```bash
git clone https://github.com/seu-usuario/beauty-appointments.git
cd beauty-appointments
Rodar com H2 (dev)
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
Acesse:
API: http://localhost:8080
Swagger: http://localhost:8080/swagger-ui.html
H2 Console: http://localhost:8080/h2-console
Rodar com PostgreSQL (Docker)
docker-compose up -d
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
✅ Testes
Rodar todos os testes:
./mvnw clean verify
Cobertura (JaCoCo) será gerada em:
target/site/jacoco/index.html
📦 Deploy
Local: Docker Compose
Nuvem: Render / Railway / AWS ECS (a definir)
CI/CD: GitHub Actions
👨‍💻 Autor
Roberto Izac Cardoso
Desenvolvedor Back-end Java | MBA Arquitetura de Software - FIAP
📌 LinkedIn
📌 GitHub

📜 Licença
Este projeto está licenciado sob a MIT License.

---

👉 Como usar:
1. Crie um arquivo chamado `README.md` na raiz do repositório.  
2. Cole o conteúdo acima.  
3. Substitua `seu-usuario` pelo seu usuário real do GitHub.  
4. Commit:
   ```bash
   git add README.md
   git commit -m "docs: adiciona README inicial"
   git push origin main
