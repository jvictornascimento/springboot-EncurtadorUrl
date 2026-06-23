# 🔗 Encurtador de URL Escalável (Spring Boot + Spring Cloud + Cassandra + Redis Cluster + Docker)

Este projeto é uma implementação prática e pessoal baseada nos conceitos de arquitetura de software apresentados pelo especialista Rodrigo Augusto em seu estudo de caso sobre encurtadores de URL de alta escala ([Vídeo de Referência no YouTube](https://youtube.com)).

O principal objetivo deste repositório é portar a arquitetura conceitual de grandes volumes para o ecossistema **Java com Spring Boot e Spring Cloud**, aprofundando o entendimento prático de sistemas distribuídos, escalabilidade horizontal, resiliência e infraestrutura moderna.

---

## 🎯 Requisitos do Sistema

Para simular o cenário de produção proposto, o projeto foi desenhado sob os seguintes critérios:

### Requisitos Funcionais
1. **Encurtamento de URL:** Receber uma URL longa de entrada e retornar uma URL reduzida exclusiva.
2. **Redirecionamento de URL (HTTP 302):** Receber a URL reduzida e redirecionar instantaneamente o cliente para a URL original.

### Requisitos Não Funcionais (Cenário de Alta Escala)
* **Volume de Dados:** Capacidade de suportar **100 milhões de novas URLs geradas por dia**.
* **Compactação Máxima:** O hash da URL deve ser o menor possível para otimizar o transporte e armazenamento.
* **Alfabeto de Codificação:** Uso estrito de caracteres alfanuméricos `[0-9]`, `[a-z]` e `[A-Z]` (Base62).
* **Perfil de Tráfego (Read-Heavy):** Proporção de **10 leituras para cada 1 escrita** (10:1).
* **Armazenamento:** Tamanho médio estimado de 100 bytes por URL armazenada, com política de retenção mínima de **10 anos**.
* **Disponibilidade:** Operação contínua de alta disponibilidade (24/7), sem pontos únicos de falha (SPOF).

---

## 🏗️ Visão Geral da Arquitetura Distribuída

Toda a infraestrutura do ecossistema é completamente **conteinerizada utilizando Docker**, garantindo isolamento, consistência entre ambientes e facilidade para escalar os nós sob demanda.

````mermaid
graph TD
    %% Definição de Estilos Gerais
    classDef client fill:#eceff1,stroke:#37474f,stroke-width:2px,color:#000;
    classDef gateway fill:#e3f2fd,stroke:#1e88e5,stroke-width:2px,color:#000;
    classDef app fill:#e8f5e9,stroke:#43a047,stroke-width:2px,color:#000;
    classDef infra fill:#fff3e0,stroke:#fb8c00,stroke-width:2px,color:#000;

    %% Nós do Diagrama
    User["[ Usuário / Cliente ]"]:::client
    
    Gateway["[ Spring Cloud Gateway ]<br>(Load Balancer / Roteamento)"]:::gateway
    Discovery["[ Service Discovery ]<br>(Eureka Server)"]:::gateway
    
    App1["[ Spring Boot ]<br>(API Node 1)"]:::app
    App2["[ Spring Boot ]<br>(API Node 2)"]:::app
    
    Redis["[ Redis Cluster ]<br>(Geração de Ranges)"]:::infra
    Cassandra["[ Apache Cassandra ]<br>(Vários Nós / L/E)"]:::infra
    Obs["[ Observabilidade ]<br>(Métricas & Logs)"]:::infra

    %% Relacionamentos e Fluxos
    User --> Gateway
    Gateway <--> Discovery
    
    Gateway --> App1
    Gateway --> App2
    
    App1 --> Redis
    App1 --> Cassandra
    App1 --> Obs
    
    App2 --> Redis
    App2 --> Cassandra
    App2 --> Obs

````

### Componentes Chave da Infraestrutura e Ecossistema

1. **Balanceamento de Carga e Roteamento (Spring Cloud):** Utilização do **Spring Cloud Gateway** atuando como a porta de entrada única da aplicação (API Gateway), distribuindo a carga de requisições de forma dinâmica entre as instâncias disponíveis da API. O ecossistema conta também com Service Discovery para monitorar a saúde e o registro das instâncias.
2. **Camada de Aplicação Stateless (Spring Boot):** Código portado para rodar em múltiplos containers independentes que não guardam estado, permitindo a duplicação imediata de nós para suportar picos de tráfego.
3. **Mecanismo de Ranges (Redis Cluster):** O plano arquitetural substitui a geração puramente aleatória por um **Cluster de Redis**. O Redis gerencia e distribui blocos/faixas de IDs sequenciais (Ranges) para cada instância do Spring Boot, eliminando o risco de colisão de chaves entre servidores concorrentes no momento da escrita.
4. **Persistência Distribuída (Apache Cassandra):** Escolhido para o armazenamento colunar massivo devido à sua escrita linear incrivelmente rápida e arquitetura masterless (sem nó central de falha), garantindo o cumprimento da meta de retenção de 10 anos em alta disponibilidade com múltiplos nós.
5. **Conteinerização com Docker:** Cada microsserviço, banco de dados e ferramenta de suporte possui sua imagem e configuração isolada, orquestrada de forma a simular um ambiente de produção real localmente.
6. **Observabilidade & Métricas:** Implementação de monitoramento ativo para medir a taxa de requisições, latência e saúde do ecossistema. Esses dados darão embasamento para implementar a próxima camada de cache da aplicação.

---

## 🚀 Próximos Passos (Roadmap de Evolução)

O projeto está em constante evolução técnica. As próximas etapas planejadas para a arquitetura incluem:

* [ ] **Cache Inteligente:** Configurar um cluster dedicado de Redis para cachear as URLs mais acessadas (Hotkeys), poupando chamadas diretas ao banco Cassandra nas 10 operações de leitura.
* [ ] **Módulo de Autenticação & Gestão:** Adicionar gerenciamento de usuários e controle de acesso (Login). Cada usuário terá um painel exclusivo onde poderá visualizar e gerenciar apenas as URLs que ele mesmo criou.
* [ ] **Front-end Dedicado:** Construção de uma interface web moderna e de alta performance para consumir a API através do Gateway, tornando o projeto completo de ponta a ponta para publicação.