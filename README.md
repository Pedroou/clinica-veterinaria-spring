# Clínica Veterinária Bicho Amigo

Trabalho Final da disciplina de Desenvolvimento Web II (TADS - IFRS Campus Osório).

## Objetivo da aplicação

A aplicação é um sistema web para a Clínica Veterinária Bicho Amigo, uma clínica pequena de Osório/RS. Com ela a recepção consegue cadastrar os tutores (donos dos animais), os animais de cada tutor, os veterinários da clínica e agendar as consultas, escolhendo o animal e o veterinário. Depois a consulta pode ser editada para registrar o diagnóstico e mudar a situação (Agendada, Realizada ou Cancelada).

O sistema tem:

- Cadastro completo (inclusão, edição, exclusão e listagem) de Tutores, Animais, Veterinários e Consultas;
- Pesquisa de tutores, animais e veterinários pelo nome e filtro das consultas pela situação;
- Relatórios em PDF feitos no Jasper:
  - Animais e Tutores: lista todos os animais com o nome e o telefone do tutor;
  - Consultas por Período: recebe a data inicial, a data final e a situação (parâmetros) e mostra as consultas desse período, com o total de consultas e a soma dos valores.

## Tecnologias

- Java 17
- Spring Boot 3.5.4 (Spring Web, Spring MVC com Thymeleaf e Spring Data JPA)
- Banco de dados H2 (em arquivo)
- JasperReports 7.0.3 (relatórios em PDF)
- Maven (Maven Wrapper já vem no projeto)

## Organização do código

- `model`: entidades `Tutor`, `Animal`, `Veterinario` e `Consulta` (mapeadas com JPA);
- `repository`: interfaces que estendem `JpaRepository` (camada de persistência);
- `controller`: controllers do Spring MVC de cada cadastro e dos relatórios;
- `service`: `RelatorioService`, que gera os PDFs com o JasperReports;
- `src/main/resources/templates`: telas em Thymeleaf (view);
- `src/main/resources/relatorios`: arquivos `.jrxml` e `.jasper` dos relatórios;
- `banco/script.sql`: script SQL com a criação das tabelas e dados de exemplo.

## Banco de dados

O projeto usa o banco H2 gravado em arquivo, então não precisa instalar nenhum servidor de banco. O arquivo do banco é criado sozinho na pasta `banco` do projeto (`banco/clinicaveterinaria.mv.db`) na primeira vez que a aplicação roda, e as tabelas são criadas pelo Hibernate (`spring.jpa.hibernate.ddl-auto=update`).

Tabelas: `tutor`, `animal` (chave estrangeira `tutor_id`), `veterinario` e `consulta` (chaves estrangeiras `animal_id` e `veterinario_id`).

No `application.properties` ficaram comentados exemplos de configuração do MySQL e do PostgreSQL, caso queira trocar o banco (é só colocar o endereço, o usuário e a senha do seu).

## Passo a passo de execução

1. Ter o JDK 17 ou o JDK 21 instalado (a variável `JAVA_HOME` apontando para ele).
2. Abrir um terminal na pasta do projeto.
3. Rodar a aplicação:
   - Linux/Mac: `./mvnw spring-boot:run`
   - Windows: `mvnw.cmd spring-boot:run`

   (Também dá para abrir a pasta no IntelliJ ou no VS Code e executar a classe `ClinicaveterinariaApplication`.)
4. Abrir no navegador: http://localhost:8080
5. Para carregar os dados de exemplo (opcional):
   1. Com a aplicação rodando, abrir o console do H2: http://localhost:8080/h2-console
   2. Preencher JDBC URL: `jdbc:h2:file:./banco/clinicaveterinaria`, User Name: `sa` e deixar a senha em branco. Clicar em Connect.
   3. Copiar todo o conteúdo do arquivo `banco/script.sql`, colar no console e clicar em Run.
   4. Voltar para http://localhost:8080 e usar o sistema.

   Atenção: o script apaga as tabelas e cria de novo, então tudo que foi cadastrado antes é perdido.
6. Os relatórios ficam no menu Relatórios. No relatório de consultas, para ver os dados de exemplo, usar por exemplo o período de 01/11/2026 a 31/12/2026.

## Integrantes

- Pedro Guimarães Ourique
- João Vitor de Fraga Gomes
