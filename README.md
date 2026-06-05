# Notas API

Microserviço Java com Spring Boot para cálculo de médias escolares.

## Tecnologias
- Java 17
- Spring Boot 4.0.6
- Maven

## Como rodar

**Pré-requisito:** Java 17 instalado

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`

## Endpoints

### POST /api/media
Calcula a média e retorna se o aluno foi aprovado ou reprovado.

**Body:**
```json
{ "nome": "João", "nota1": 8.0, "nota2": 6.0 }
```

**Respostas possíveis:**
- Média > 5 → `Parabéns aluno: Talles, você foi aprovado.`
- Média < 5 → `Aluno: Talles, reprovado!.`
- Média = 5 → `Aluno: Talles, não atingiu a nota de corte, reprovado`

### GET /api/data-hora
Retorna a data e hora local atual.

**Resposta:**
```json
{ "dataHora": "04/06/2026 14:30:00" }
```

## Questionário
As respostas ao questionário teórico estão em `/questionario/respostas.txt`
