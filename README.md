# 💱 Conversor de Moedas — Java

Aplicação de linha de comando (CLI) desenvolvida em Java que realiza conversões de moedas em tempo real, consumindo a API [ExchangeRate-API](https://www.exchangerate-api.com/).

---

## 📋 Funcionalidades

- 💵 Dólar (USD) → Real (BRL)
- 🇧🇷 Real (BRL) → Dólar (USD)
- 💶 Euro (EUR) → Real (BRL)
- 🇧🇷 Real (BRL) → Euro (EUR)
- 💷 Libra (GBP) → Real (BRL)
- 🇧🇷 Real (BRL) → Libra (GBP)

---

## 🛠️ Tecnologias utilizadas

- **Java** (JDK 11+)
- **Gson** — para desserialização do JSON retornado pela API
- **HttpURLConnection** — para requisições HTTP
- **ExchangeRate-API** — fonte das cotações em tempo real

---

## 📁 Estrutura do projeto

```
conversor-de-moedas/
│
├── src/
│   ├── Menu.java        # Interface de menu no terminal
│   ├── Conversor.java   # Lógica de conversão entre moedas
│   ├── ApiClient.java   # Comunicação com a API de cotações
│   └── Cotacao.java     # Modelo de dados da resposta da API
│
└── README.md
```

---

## ⚙️ Como executar

### Pré-requisitos

- JDK 11 ou superior instalado
- Biblioteca **Gson** no classpath (via Maven, Gradle ou `.jar` manual)
- Chave de API gratuita em [exchangerate-api.com](https://www.exchangerate-api.com/)

### Configuração

1. Clone o repositório:
   ```bash
   git clone https://github.com/seu-usuario/conversor-de-moedas.git
   cd conversor-de-moedas
   ```

2. Abra o arquivo `ApiClient.java` e substitua o valor da constante pela sua chave:
   ```java
   private static final String API_KEY = "SUA_CHAVE_AQUI";
   ```

3. Compile e execute o projeto pelo IntelliJ IDEA ou via terminal:
   ```bash
   javac -cp gson.jar src/*.java -d out/
   java -cp out/:gson.jar Main
   ```

---

## 🖥️ Exemplo de uso

```
Conversor de Moedas
Escolha uma opção:
1 -> Dólar para Real
2 -> Real para Dólar
3 -> Euro para Real
4 -> Real para Euro
5 -> Libra para Real
6 -> Real para Libra
0 -> Sair
Opção: 1

Digite o valor que deseja converter: 100

Resultado: 100,00 USD = 497,30 BRL
```

---

## 🔑 Observação sobre a API Key

**Nunca suba sua chave de API para o GitHub!**
Deixe o campo como `"SUA_CHAVE_AQUI"` no código versionado ou utilize variáveis de ambiente para proteger suas credenciais.

---

## 👨‍💻 Autor

Julia N. Canevaroli

Projeto Alura - 2025
