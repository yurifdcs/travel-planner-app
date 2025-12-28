# 📋 GUIA PARA PUBLICAR NO GITHUB - Site SB3.5.6

## 🚀 PASSOS PARA CRIAR O REPOSITÓRIO

### 1️⃣ **Criar repositório no GitHub**

1. Acesse: <https://github.com/yurifdcs>
2. Clique em **"New repository"** (botão verde)
3. Configure o repositório:
   - **Repository name:** `Site-SB3.5.6`
   - **Description:** `Sistema de planejamento de viagens - Spring Boot 3.1.5 + Java 17`
   - **Visibility:** Public ✅
   - **NÃO marque:** "Add a README file"
   - **NÃO marque:** "Add .gitignore"
   - **NÃO marque:** "Choose a license"
4. Clique em **"Create repository"**

### 2️⃣ **Fazer o push do código local**

Execute estes comandos no terminal (já preparados):

```bash
# Verificar status
git status

# Fazer push para o GitHub
git push -u origin main
```

### 3️⃣ **Se der erro de autenticação**

Se der erro ao fazer push, configure suas credenciais:

```bash
# Configurar usuário (se não configurado)
git config --global user.name "Seu Nome"
git config --global user.email "seu.email@exemplo.com"

# Tentar push novamente
git push -u origin main
```

### 4️⃣ **Verificar no GitHub**

Após o push bem-sucedido:

- Acesse: <https://github.com/yurifdcs/Site-SB3.5.6>
- Verifique se todos os arquivos estão lá
- O README.md deve aparecer automaticamente

## ✅ ARQUIVOS QUE SERÃO PUBLICADOS

- ✅ **Código fonte completo** (src/)
- ✅ **Scripts de execução** (start.bat, start.ps1, stop.bat, stop.ps1)
- ✅ **Documentação** (README.md, COMANDOS.md, EXECUTAR.md)
- ✅ **Configurações** (pom.xml, application.properties)
- ✅ **Templates HTML** (dashboard.html, layout.html, rota.html)

## 🔧 COMANDOS ALTERNATIVOS

Se houver problemas, você pode:

```bash
# Verificar repositório remoto
git remote -v

# Reconfigurar repositório remoto
git remote set-url origin https://github.com/yurifdcs/Site-SB3.5.6.git

# Push forçado (use com cuidado)
git push -f origin main
```

## 📱 APÓS PUBLICAÇÃO

1. **Compartilhe o link:** <https://github.com/yurifdcs/Site-SB3.5.6>
2. **Clone para testar:** `git clone https://github.com/yurifdcs/Site-SB3.5.6.git`
3. **Configure Issues/Discussions** se necessário
4. **Adicione Topics** para melhor descoberta

---

## 🎯 PRÓXIMOS PASSOS RECOMENDADOS

- [ ] Criar um **Release** (v1.0.0)
- [ ] Adicionar **GitHub Actions** para CI/CD
- [ ] Configurar **GitHub Pages** se houver documentação
- [ ] Adicionar **LICENSE** file
- [ ] Configurar **branch protection rules**
