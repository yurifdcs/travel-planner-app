# COMANDOS PARA EXECUTAR A APLICAÇÃO TRAVEL PLANNER

## 🚀 COLOCAR A APLICAÇÃO NO AR

### Opção 1: Scripts para parar a aplicação

**Para Windows (Prompt de Comando):**

```cmd
start.bat
```

**Para Windows (PowerShell):**

```powershell
.\start.ps1
```

### Opção 2: Comandos manuais (RECOMENDADO - Maven Direto)

**Compilar e executar:**

```cmd
mvn clean compile
mvn spring-boot:run
```

**Ou usando Maven Wrapper (se configurado):**

```cmd
mvnw.cmd clean compile
mvnw.cmd spring-boot:run
```

### Opção 3: Executar JAR compilado

```cmd
mvn clean package
java -jar target/travel-planner-0.0.1-SNAPSHOT.jar
```

---

## 🛑 TIRAR A APLICAÇÃO DO AR

### Opção 1: Usando arquivos de script (RECOMENDADO)

**Para Windows (Prompt de Comando):**

```cmd
stop.bat
```

**Para Windows (PowerShell):**

```powershell
.\stop.ps1
```

### Opção 2: Parar manualmente

**Se a aplicação estiver rodando no terminal:**

- Pressione `Ctrl + C` no terminal onde a aplicação está executando

**Encontrar e matar processo por porta:**

```cmd
netstat -ano | findstr :8080
taskkill /PID [PID_DO_PROCESSO] /F
```

**Encontrar e matar processo Java:**

```cmd
jps -l
taskkill /PID [PID_DO_PROCESSO] /F
```

---

## 📊 VERIFICAR STATUS DA APLICAÇÃO

**Verificar se a aplicação está rodando:**

```cmd
netstat -ano | findstr :8080
```

**Acessar a aplicação:**

- URL: <http://localhost:8080>
- Health Check: <http://localhost:8080/actuator/health>

**Ver logs da aplicação:**

- Os logs aparecerão no terminal onde a aplicação foi iniciada

---

## 🔧 CONFIGURAÇÕES

**Porta padrão:** 8080  
**Perfil:** development (H2 database)  
**Java:** JDK 17 ou superior  

**Para alterar a porta:**

```cmd
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Dserver.port=8081"
```
