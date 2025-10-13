# 🚗 Travel Planning Website

> Sistema completo de planejamento de viagens com cálculo de rota, gestão de paradas, checklist e controle de gastos.

## 📋 Funcionalidades

### ✅ **Gestão de Viagens**
- 🗺️ Cálculo automático de rota e distância
- 💰 Estimativa de custo de combustível
- 📊 Controle de status (Planejamento → Em Andamento → Concluída)
- 📈 Estatísticas e relatórios

### 📍 **Paradas Planejadas**
- 🛑 Adicionar paradas por tipo (Combustível, Alimentação, Descanso, etc.)
- 📝 Observações e ordem personalizada
- ✅ Marcar paradas como visitadas
- 🔄 Reordenação automática

### ✔️ **Checklist de Viagem**
- 📋 Checklist padrão automático
- 🔧 Itens personalizados por categoria
- ⚠️ Itens obrigatórios e opcionais
- 📊 Acompanhamento de progresso

### 💰 **Controle de Gastos**
- ⛽ Registro de abastecimentos
- 📝 Diário de bordo com gastos
- 📊 Relatórios por categoria
- 📈 Análise de consumo médio

### 🗺️ **Mapa Interativo**
- 📍 Visualização de rotas
- 🛑 Localização de paradas
- 🔍 Interface intuitiva com Leaflet.js

## 🛠️ Tecnologias

### **Backend**
- ☕ **Java 17** - Linguagem principal
- 🍃 **Spring Boot 3.1.5** - Framework web
- 🗄️ **Spring Data JPA** - Persistência de dados
- 🐘 **PostgreSQL** - Banco de dados (produção)
- 🗄️ **H2 Database** - Banco em memória (desenvolvimento)
- 🔧 **Maven** - Gerenciamento de dependências

### **Frontend**
- 🌐 **Thymeleaf** - Template engine
- 🎨 **Bootstrap 5.3** - Framework CSS
- 🗺️ **Leaflet.js** - Mapas interativos
- ⚡ **JavaScript** - Interatividade

### **Testes**
- 🧪 **JUnit 5** - Framework de testes
- 🎭 **Mockito** - Mocks para testes unitários
- 🌐 **MockMvc** - Testes de controllers
- 📊 **~250 testes** implementados

## 🚀 Como Executar

### **Pré-requisitos**
- Java 17+
- Maven 3.6+
- Git

### **1. Clonar o Repositório**
```bash
git clone <url-do-repositorio>
cd travel-planning-website
```

### **2. Executar a Aplicação**

#### **Opção A: Maven Wrapper (Recomendado)**
```bash
# Windows
./mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

#### **Opção B: Maven Local**
```bash
mvn spring-boot:run
```

#### **Opção C: Script de Execução**
```bash
# Windows
run.bat
```

### **3. Acessar a Aplicação**
- 🌐 **Interface Web:** http://localhost:8080
- 🗄️ **Console H2:** http://localhost:8080/h2-console
- 📡 **API REST:** http://localhost:8080/api/viagens

## 🗄️ Configuração do Banco

### **Desenvolvimento (H2 - Padrão)**
```properties
spring.profiles.active=dev
```
- Banco em memória
- Console H2 habilitado
- Dados de exemplo carregados

### **Produção (PostgreSQL)**
```properties
spring.profiles.active=prod
spring.datasource.url=jdbc:postgresql://localhost:5432/travel_planner
spring.datasource.username=postgres
spring.datasource.password=password
```

## 🧪 Executar Testes

### **Todos os Testes**
```bash
mvn test
```

### **Testes por Categoria**
```bash
# Testes unitários
mvn test -Dtest="**/*Test"

# Testes de integração
mvn test -Dtest="**/*IntegrationTest"

# Testes de serviços
mvn test -Dtest="**/*ServiceTest"
```

## 📁 Estrutura do Projeto

```
src/
├── main/java/com/travel/
│   ├── entity/          # Entidades JPA
│   ├── repository/      # Repositórios Spring Data
│   ├── service/         # Lógica de negócio
│   ├── controller/      # Controllers REST e Web
│   └── TravelApplication.java
├── main/resources/
│   ├── templates/       # Templates Thymeleaf
│   ├── static/         # CSS, JS, imagens
│   ├── application.properties
│   └── data.sql        # Dados iniciais
└── test/java/com/travel/
    ├── entity/         # Testes de entidades
    ├── repository/     # Testes de repositórios
    ├── service/        # Testes de serviços
    ├── controller/     # Testes de controllers
    └── integration/    # Testes de integração
```

## 📡 API REST

### **Principais Endpoints**

#### **Viagens**
- `GET /api/viagens` - Listar todas as viagens
- `POST /api/viagens` - Criar nova viagem
- `GET /api/viagens/{id}` - Buscar viagem por ID
- `PUT /api/viagens/{id}` - Atualizar viagem
- `DELETE /api/viagens/{id}` - Excluir viagem
- `POST /api/viagens/{id}/iniciar` - Iniciar viagem
- `POST /api/viagens/{id}/finalizar` - Finalizar viagem

#### **Estatísticas**
- `GET /api/viagens/estatisticas` - Estatísticas gerais

## 📱 Páginas Web

- 🏠 **Dashboard** (`/`) - Visão geral e estatísticas
- 🗺️ **Mapa** (`/mapa`) - Visualização de rotas
- ✔️ **Checklist** (`/checklist`) - Gestão de checklist
- 📝 **Diário** (`/diario`) - Registro de gastos
- 💰 **Custos** (`/custos`) - Análise financeira
- 🚗 **Detalhes da Viagem** (`/viagem/{id}`) - Detalhes específicos

## 🎯 Recursos Avançados

### **Cálculo de Rotas**
- Integração com APIs de mapas
- Cálculo automático de distância e tempo
- Estimativa de custo baseada em consumo

### **Gestão Inteligente**
- Ordenação automática de paradas
- Checklist padrão por tipo de viagem
- Cálculo de consumo médio real

### **Análises e Relatórios**
- Estatísticas de viagens
- Relatórios de gastos por categoria
- Análise de consumo e autonomia

## 🤝 Contribuindo

1. Faça um Fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/nova-funcionalidade`)
3. Commit suas mudanças (`git commit -m 'Adiciona nova funcionalidade'`)
4. Push para a branch (`git push origin feature/nova-funcionalidade`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença MIT.

## 👨‍💻 Autor

Desenvolvido com ❤️ para facilitar o planejamento de viagens.

---

**🚗 Happy Traveling! ✈️**
- **Lista pré-definida** de itens essenciais
- Categorias organizadas:
  - 📋 Documentos
  - 🚗 Veículo
  - 🎒 Bagagem
  - 🆘 Emergência
  - 💰 Financeiro
  - 🔧 Equipamentos
- **Progresso visual** com percentual de conclusão
- Itens **personalizáveis** conforme necessidade

### 📖 Diário de Bordo
- **Registro em tempo real** da viagem
- Informações capturadas:
  - Data/hora do registro
  - Cidade atual
  - Quilometragem
  - Condições climáticas
  - Estado das estradas
  - Observações pessoais
- **Histórico completo** da jornada

### 💰 Controle de Custos
- **Registro de abastecimentos** com:
  - Litros abastecidos
  - Valor total pago
  - Local do posto
  - Quilometragem atual
- **Cálculos automáticos**:
  - Preço por litro
  - Consumo real (km/L)
  - Comparação com estimativa inicial
- **Estatísticas** de gastos e consumo

## 🛠️ Tecnologias Utilizadas

### Backend
- **Java 17** - Linguagem de programação
- **Spring Boot 3.1.5** - Framework principal
- **Spring Data JPA** - Persistência de dados
- **Spring Web** - APIs REST e controllers
- **PostgreSQL** - Banco de dados principal
- **H2 Database** - Banco em memória para desenvolvimento
- **Maven** - Gerenciamento de dependências

### Frontend
- **Thymeleaf** - Template engine para páginas HTML
- **Bootstrap 5.3** - Framework CSS responsivo
- **Bootstrap Icons** - Ícones modernos
- **Leaflet.js** - Mapas interativos (alternativa gratuita ao Google Maps)
- **JavaScript Vanilla** - Interatividade das páginas

## 📦 Instalação e Execução

### Pré-requisitos
- **Java 17** ou superior
- **Maven 3.6** ou superior
- **PostgreSQL 12** ou superior (opcional - pode usar H2)
- **Git** para clonar o repositório

### 1. Clonar o Repositório
```bash
git clone https://github.com/seu-usuario/travel-planner.git
cd travel-planner
```

### 2. Configurar Banco de Dados

#### Opção A: PostgreSQL (Produção)
1. Instale o PostgreSQL
2. Crie um banco de dados:
```sql
CREATE DATABASE travel_planner;
```
3. Configure as credenciais em `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/travel_planner
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

#### Opção B: H2 (Desenvolvimento)
1. No arquivo `application.properties`, descomente as linhas do H2:
```properties
# Descomente estas linhas e comente a configuração do PostgreSQL
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
```

### 3. Executar a Aplicação
```bash
# Compilar e executar
./mvnw spring-boot:run

# Ou no Windows
mvnw.cmd spring-boot:run
```

### 4. Acessar a Aplicação
- **Aplicação principal**: http://localhost:8080
- **Console H2** (se usando H2): http://localhost:8080/h2-console

## 🗂️ Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/travel/
│   │   ├── TravelPlannerApplication.java    # Classe principal
│   │   ├── entity/                          # Entidades JPA
│   │   │   ├── Viagem.java
│   │   │   ├── Parada.java
│   │   │   ├── Abastecimento.java
│   │   │   ├── ChecklistItem.java
│   │   │   └── DiarioDeBordo.java
│   │   ├── repository/                      # Repositórios JPA
│   │   │   ├── ViagemRepository.java
│   │   │   ├── ParadaRepository.java
│   │   │   ├── AbastecimentoRepository.java
│   │   │   ├── ChecklistItemRepository.java
│   │   │   └── DiarioDeBordoRepository.java
│   │   ├── service/                         # Lógica de negócio
│   │   │   ├── ViagemService.java
│   │   │   ├── RotaService.java
│   │   │   ├── ParadaService.java
│   │   │   ├── AbastecimentoService.java
│   │   │   ├── ChecklistService.java
│   │   │   └── DiarioBordoService.java
│   │   └── controller/                      # Controllers REST e Web
│   │       ├── WebController.java           # Páginas HTML
│   │       ├── ViagemController.java        # API REST
│   │       └── ParadaController.java        # API REST
│   └── resources/
│       ├── templates/                       # Templates Thymeleaf
│       │   ├── dashboard.html
│       │   ├── rota.html
│       │   ├── checklist.html
│       │   ├── custos.html
│       │   └── diario-bordo.html
│       ├── static/                          # Arquivos estáticos
│       ├── application.properties           # Configurações
│       └── data.sql                         # Dados iniciais
```

## 🔧 APIs REST Disponíveis

### Viagens
- `GET /api/viagens` - Listar todas as viagens
- `GET /api/viagens/{id}` - Buscar viagem por ID
- `POST /api/viagens` - Criar nova viagem
- `POST /api/viagens/calcular` - Criar viagem com cálculo de rota
- `PUT /api/viagens/{id}/iniciar` - Iniciar viagem
- `PUT /api/viagens/{id}/finalizar` - Finalizar viagem

### Paradas
- `GET /api/paradas/viagem/{viagemId}` - Listar paradas de uma viagem
- `POST /api/paradas` - Adicionar nova parada
- `PUT /api/paradas/{id}/chegada` - Marcar chegada na parada
- `PUT /api/paradas/{id}/saida` - Marcar saída da parada

### Outras APIs
- Abastecimentos (`/api/abastecimentos`)
- Checklist (`/api/checklist`)
- Diário de Bordo (`/api/diario`)

## 🌐 Deploy

### Render.com (Recomendado)
1. Faça fork deste repositório
2. Conecte sua conta Render ao GitHub
3. Configure as variáveis de ambiente:
   - `DATABASE_URL`
   - `DATABASE_USERNAME`
   - `DATABASE_PASSWORD`
4. Defina o perfil de produção: `SPRING_PROFILES_ACTIVE=prod`

### Railway.app
1. Conecte seu repositório ao Railway
2. Configure o banco PostgreSQL
3. Defina as variáveis de ambiente necessárias

### Heroku
1. Instale o Heroku CLI
2. Faça login: `heroku login`
3. Crie a aplicação: `heroku create travel-planner-app`
4. Configure PostgreSQL: `heroku addons:create heroku-postgresql:hobby-dev`
5. Deploy: `git push heroku main`

## 📱 Funcionalidades Futuras

- [ ] **Integração com APIs de mapas** (Google Maps, HERE, OpenRouteService)
- [ ] **Notificações push** para lembretes de paradas
- [ ] **Compartilhamento de viagens** entre usuários
- [ ] **Relatórios em PDF** das viagens
- [ ] **App mobile** (React Native/Flutter)
- [ ] **Integração com redes sociais** para compartilhar momentos
- [ ] **Previsão do tempo** nas cidades da rota
- [ ] **Sugestões de pontos turísticos** baseadas na rota

## 🤝 Contribuição

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está licenciado sob a MIT License - veja o arquivo [LICENSE](LICENSE) para detalhes.

## 👨‍💻 Autor

Desenvolvido por **Seu Nome**
- 📧 Email: seu.email@exemplo.com
- 🐙 GitHub: [@seuusuario](https://github.com/seuusuario)
- 💼 LinkedIn: [seu-perfil](https://linkedin.com/in/seu-perfil)

---

⭐ **Se este projeto foi útil para você, considere dar uma estrela no repositório!**#   s i t e - p l a n e j a m e n t o - d e - v i a g e m  
 