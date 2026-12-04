# Mova

A Mova é um projeto acadêmico desenvolvido para o Challenge Motiva. A proposta é acompanhar a condição das escadas rolantes e ajudar a equipe de manutenção a decidir quais precisam de atenção e por quê.

O painel da coordenação mostra a situação das escadas e permite aprovar tarefas de manutenção. No app, o técnico consulta as tarefas aprovadas e registra o que encontrou durante a visita.

## Como a Mova funciona

1. Os sensores enviam as leituras das escadas pelo broker MQTT.
2. O backend, em Java com Spring Boot, recebe as leituras e as salva no banco Oracle.
3. O serviço de análise avalia as leituras recentes e devolve uma nota de condição e um nível de alerta.
4. A coordenação vê os alertas no painel e decide se aprova uma tarefa. O backend registra a aprovação e disponibiliza a tarefa no app do técnico.
5. Depois da visita, o técnico envia o registro pelo app, e o backend guarda o resultado no histórico.

A Mova é uma ferramenta de monitoramento e apoio à decisão. Ela só lê os dados e avisa a equipe, sem enviar comandos à escada.

## Arquitetura

O diagrama da arquitetura v1 mostra como os sensores, o backend, o banco de dados, o serviço de análise, o painel e o app se conectam.

![Diagrama da arquitetura da Mova](docs/arquitetura-v1.png)

## Como rodar o backend

É preciso ter o Java 21 instalado. No terminal, a partir da pasta do projeto, rode:

```bash
cd backend
./mvnw spring-boot:run
```

Quando o backend iniciar, abra `http://localhost:8080/escadas`.
A rota devolve uma lista com duas escadas fictícias: `E01` e `E02`.

Para parar o servidor, pressione `Ctrl + C` no terminal.