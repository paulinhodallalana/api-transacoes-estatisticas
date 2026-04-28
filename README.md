💳 API de Transações e Estatísticas

API REST desenvolvida em Java + Spring Boot para registro de transações financeiras e cálculo de estatísticas em tempo real com base em um intervalo de tempo configurável.

🚀 Tecnologias utilizadas
Java 17+
Spring Boot
Lombok
Maven
REST API
📌 Funcionalidades
✅ Cadastro de transações

Permite registrar uma nova transação contendo:

Valor (BigDecimal)
Data/Hora (OffsetDateTime)
📊 Estatísticas em tempo real

Calcula estatísticas das transações ocorridas nos últimos N segundos:

Quantidade (count)
Média (avg)
Máximo (max)
Mínimo (min)
Soma (sum)
🗑️ Limpeza de dados

Permite apagar todas as transações armazenadas em memória.

⚙️ Configuração

O tempo de análise das estatísticas é configurado via application.yml:

estatistica:
segundos: 60
📡 Endpoints
➕ Criar transação

POST /transacao

Body:
{
"valor": 100.50,
"dataHora": "2026-04-28T10:00:00Z"
}
Respostas:
201 Created → sucesso
422 Unprocessable Entity → erro de validação
400 Bad Request → erro inesperado
📊 Obter estatísticas

GET /estatistica

Resposta:
{
"count": 3,
"avg": 150.0,
"max": 200.0,
"min": 100.0,
"sum": 450.0
}
🗑️ Deletar transações

DELETE /transacao

Resposta:
200 OK
🧠 Regras de negócio
O valor da transação deve ser maior que zero
A data/hora:
Não pode ser nula
Não pode estar no futuro
Apenas transações dentro dos últimos N segundos são consideradas nas estatísticas
📂 Estrutura do projeto
├── Controller
├── Service
├── Repository
├── DTO
├── Estatisticas
└── Config (application.yml)
📈 Logs

A aplicação possui logs para:

Recebimento de transações
Validações
Erros
Processamento de estatísticas
⚠️ Observações
Os dados são armazenados em memória (ArrayList)
Não há persistência em banco de dados
Ideal para testes e desafios técnicos