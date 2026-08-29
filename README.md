# Sistema de Gerenciamento de Achados e Perdidos

Aplicação desktop desenvolvida em Java para auxiliar no cadastro e gerenciamento de pessoas, objetos perdidos e objetos encontrados.

O projeto foi desenvolvido com o objetivo de aplicar conceitos de Programação Orientada a Objetos, organização em camadas, interface gráfica e armazenamento local de dados.

## Funcionalidades

- Cadastro de pessoas
- Listagem de pessoas cadastradas
- Cadastro de objetos perdidos
- Listagem de objetos perdidos
- Registro de objetos encontrados
- Listagem dos registros de achados
- Salvamento dos dados
- Geração de relatórios

## Tecnologias utilizadas

- Java
- Java Swing
- Programação Orientada a Objetos
- Armazenamento local em arquivos
- Git e GitHub

## Estrutura do projeto

O código está organizado em diferentes pacotes para separar as responsabilidades da aplicação:

- `model`: classes responsáveis pelos dados do sistema
- `view`: telas e interface gráfica
- `util`: funções auxiliares e manipulação de arquivos
- `exception`: tratamento de exceções

## Como executar

É necessário ter o Java JDK instalado.

No PowerShell, dentro da pasta principal do projeto, execute:

```powershell
New-Item -ItemType Directory -Force out | Out-Null

$arquivosJava = Get-ChildItem -Path .\src -Recurse -Filter *.java

javac -source 8 -target 8 -encoding UTF-8 -d .\out $arquivosJava.FullName

java -cp .\out app.view.gui.SistemaAchadosPerdidosGUI