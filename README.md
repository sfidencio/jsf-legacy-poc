# JSF Legacy POC

Aplicação web Jakarta Server Faces 4.0 (JSF 4) com PrimeFaces, CDI e Bean Validation.

## 🛠️ Tecnologias

- **Jakarta Server Faces 4.0** (Jakarta EE 10)
- **PrimeFaces 13.0** - Biblioteca de componentes UI
- **CDI 4.0** (Weld) - Contexts and Dependency Injection
- **Bean Validation 3.0** (Hibernate Validator)
- **Maven** - Gerenciamento de dependências e build
- **Apache Tomcat 10.1+** - Servidor de aplicação
- **Java 21** - LTS

## 📋 Pré-requisitos

- **Java JDK 21** ou superior ([Download](https://adoptium.net/))
- **Apache Maven 3.8+** ([Download](https://maven.apache.org/download.cgi))
- **Apache Tomcat 10.1+** ([Download](https://tomcat.apache.org/download-10.cgi))
- **Visual Studio Code** com extensões Java (recomendado)

## 🚀 Getting Started

### 1. Build do Projeto

```bash
mvn clean package
```

O arquivo WAR será gerado em `target/jsf-legacy-poc.war`

### 2. Deploy no Tomcat

#### Opção A: Deploy Manual
1. Copie o arquivo WAR para `<TOMCAT_HOME>/webapps/`
2. Inicie o Tomcat:
   - Windows: `<TOMCAT_HOME>\bin\startup.bat`
   - Linux/Mac: `<TOMCAT_HOME>/bin/startup.sh`
3. Acesse: `http://localhost:8080/jsf-legacy-poc/`

#### Opção B: Deploy via VSCode
1. Instale a extensão **Community Server Connectors**
2. Na aba Servers, adicione um novo servidor Tomcat 10.1
3. Clique com botão direito no projeto > **Run on Server**
4. Acesse: `http://localhost:8080/jsf-legacy-poc/`

## 📁 Estrutura do Projeto

```
jsf-legacy-poc/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/jsf/
│   │   │       └── beans/
│   │   │           └── HelloBean.java     # Managed Bean CDI
│   │   ├── resources/                     # Arquivos de propriedades
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   ├── web.xml                # Servlet 6.0 config
│   │       │   ├── faces-config.xml       # JSF config
│   │       │   └── beans.xml              # CDI config
│   │       └── index.xhtml                # Página inicial
│   └── test/
│       └── java/                          # Testes unitários
├── pom.xml                                # Maven dependencies
└── README.md
```

## 🧪 Testando a Aplicação

Após o deploy, acesse `http://localhost:8080/jsf-legacy-poc/`

A página inicial contém:
- Input de texto com validação Bean Validation (`@NotEmpty`)
- Botão para processar o formulário
- Exibição de mensagem usando PrimeFaces

## 🔧 Desenvolvimento no VSCode

### Extensões Recomendadas (instalação automática sugerida)

- **Extension Pack for Java** - Suporte completo Java
- **Community Server Connectors** - Integração com Tomcat
- **XML** - Validação de arquivos XML/XHTML
- **Maven for Java** - Integração Maven

### Comandos Maven Úteis

```bash
# Limpar e compilar
mvn clean compile

# Executar testes
mvn test

# Gerar WAR
mvn package

# Limpar cache e rebuild completo
mvn clean install
```

## 📚 Recursos e Componentes

### Managed Bean Exemplo

A classe `HelloBean` demonstra:
- Anotação `@Named` para CDI
- Escopo `@ViewScoped` para manter estado durante requisições
- Bean Validation com `@NotEmpty`
- Método de ação para processar formulários

### Página XHTML

A página `index.xhtml` demonstra:
- Namespaces Jakarta Faces (`jakarta.faces.*`)
- Componentes PrimeFaces (`p:panel`, `p:inputText`, `p:commandButton`)
- Expression Language (EL) para binding com managed beans
- Sistema de mensagens JSF (`<h:messages>`)

## ⚙️ Configuração

### Jakarta EE 10 Namespace

Este projeto usa o **namespace Jakarta** (não mais `javax.*`):
- `jakarta.faces.*` - JSF
- `jakarta.servlet.*` - Servlets
- `jakarta.enterprise.context.*` - CDI
- `jakarta.validation.*` - Bean Validation

### Compatibilidade

- **Tomcat 10.1+** é obrigatório (suporte Jakarta EE 10)
- **Java 11+** é o mínimo, Java 17 ou 21 (LTS) recomendado
- **PrimeFaces 13+** para compatibilidade com Jakarta Faces 4.0

## 🐛 Troubleshooting

### Erro: ClassNotFoundException jakarta.faces.*
- Verifique se está usando Tomcat 10.1+ (não Tomcat 9)
- Confirme que as dependências no `pom.xml` estão corretas

### Erro: CDI não funciona (beans não injetados)
- Verifique se `beans.xml` está em `WEB-INF/`
- Confirme que as bibliotecas Weld estão incluídas no WAR

### Aplicação não carrega no Tomcat
- Verifique os logs em `<TOMCAT_HOME>/logs/catalina.out`
- Confirme que a porta 8080 não está em uso

## 📝 Licença

Este é um projeto de exemplo (POC) para fins educacionais.
