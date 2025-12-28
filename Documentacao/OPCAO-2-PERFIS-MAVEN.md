# 🧪 **Configuração de Perfis Maven para Testes BDD**

## Adicionar ao pom.xml principal:

```xml
<profiles>
    <!-- Perfil padrão - apenas testes unitários -->
    <profile>
        <id>unit-tests</id>
        <activation>
            <activeByDefault>true</activeByDefault>
        </activation>
        <build>
            <plugins>
                <plugin>
                    <groupId>org.apache.maven.plugins</groupId>
                    <artifactId>maven-surefire-plugin</artifactId>
                    <configuration>
                        <excludes>
                            <exclude>**/*E2ETest.java</exclude>
                            <exclude>**/*BDDTest.java</exclude>
                            <exclude>**/cucumber/**</exclude>
                        </excludes>
                    </configuration>
                </plugin>
            </plugins>
        </build>
    </profile>

    <!-- Perfil para testes BDD/E2E -->
    <profile>
        <id>bdd-tests</id>
        <dependencies>
            <dependency>
                <groupId>io.cucumber</groupId>
                <artifactId>cucumber-java</artifactId>
                <version>7.18.0</version>
                <scope>test</scope>
            </dependency>
            <dependency>
                <groupId>io.cucumber</groupId>
                <artifactId>cucumber-junit</artifactId>
                <version>7.18.0</version>
                <scope>test</scope>
            </dependency>
            <dependency>
                <groupId>io.cucumber</groupId>
                <artifactId>cucumber-spring</artifactId>
                <version>7.18.0</version>
                <scope>test</scope>
            </dependency>
            <dependency>
                <groupId>org.seleniumhq.selenium</groupId>
                <artifactId>selenium-java</artifactId>
                <version>4.15.0</version>
                <scope>test</scope>
            </dependency>
            <dependency>
                <groupId>io.github.bonigarcia</groupId>
                <artifactId>webdrivermanager</artifactId>
                <version>5.6.2</version>
                <scope>test</scope>
            </dependency>
        </dependencies>
        <build>
            <plugins>
                <plugin>
                    <groupId>org.apache.maven.plugins</groupId>
                    <artifactId>maven-surefire-plugin</artifactId>
                    <configuration>
                        <includes>
                            <include>**/*E2ETest.java</include>
                            <include>**/*BDDTest.java</include>
                        </includes>
                    </configuration>
                </plugin>
            </plugins>
        </build>
    </profile>
</profiles>
```

## Comandos de execução:

```bash
# Build normal (apenas testes unitários)
mvn clean install

# Executar apenas testes BDD (requer aplicação rodando)
mvn test -Pbdd-tests

# Executar todos os testes
mvn test -Punit-tests,bdd-tests
```

## ⚠️ **Riscos desta abordagem:**
- Dependências BDD ficam no projeto principal
- Possível conflito de versões
- Build pode ficar mais lento com dependências extras
- Risco de acidentalmente incluir testes E2E no build de produção