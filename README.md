# 🚚 LogisticTrack

O **LogisticTrack** é uma plataforma de gestão de logística baseada em microsserviços, projetada para gerenciar o ciclo de vida completo de entregas, desde a criação do pedido pelo cliente até a entrega final, garantindo rastreabilidade e alta escalabilidade.

---

## 🏗️ Arquitetura do Sistema

O sistema é composto por serviços independentes que se comunicam de forma síncrona (REST) e assíncrona (Kafka).

*   **Auth Service:** Gestão de identidade, JWT e OAuth2.
*   **User Service:** Cadastro e perfis de usuários (Admin, Cliente, Entregador).
*   **Order Service:** Criação, consulta e cancelamento de pedidos.
*   **Delivery Service:** Atribuição e atualização de status de entregas.
*   **Tracking Service:** Histórico de eventos e rastreamento em tempo real.
*   **Notification Service:** (Opcional) Notificações baseadas em eventos.

## 🚀 Tecnologias Utilizadas

### Backend & Infraestrutura
*   **Java 21+** & **Spring Boot 3.x**
*   **Mensageria:** Apache Kafka
*   **Banco de Dados:** MySQL (Relacional) e MongoDB (NoSQL)
*   **Cloud Simulado:** LocalStack (S3, SQS, DynamoDB)
*   **Contêineres:** Docker & Docker Compose
*   **Segurança:** Spring Security (JWT / OAuth2)

---

## 🛠️ Como Executar

### Pré-requisitos
*   Docker & Docker Compose instalados.
*   JDK 21 ou superior.
*   Maven ou Gradle.

### Subindo a Infraestrutura
Na raiz do projeto (onde está o `docker-compose.yml`), execute:

```bash
docker-compose up -d
