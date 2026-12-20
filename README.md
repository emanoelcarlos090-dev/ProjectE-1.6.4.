# ProjectE-1.6.4

Projeto independente de recriação de mecânicas de transmutação para Minecraft Java 1.6.4.

## Estado atual
Esta é somente a estrutura inicial: ainda não contém EMC, itens, blocos, receitas ou interfaces.

## Ambiente-alvo
- Minecraft: 1.6.4
- Minecraft Forge: 1.6.4-9.11.1.964
- Java: código-fonte compatível com Java 7

## Estrutura
- `src/main/java/com/emanoelcarlos/projecte164/ProjectE164.java`: classe principal do mod.
- `src/main/resources/mcmod.info`: metadados exibidos pelo Forge.
- `build.gradle`: configuração histórica do ForgeGradle para 1.6.4.

## Compilação
O Forge 1.6.4 usa uma cadeia de ferramentas antiga. Use o pacote `Src` correspondente ao Forge 1.6.4-9.11.1.964 como base do ambiente, mantendo os arquivos de wrapper Gradle fornecidos por ele. Copie este projeto por cima dessa base, preservando `gradlew`, `gradlew.bat` e a pasta `gradle/wrapper`.

Depois de preparar o ambiente com a versão de Gradle compatível, execute `gradlew build`. A configuração antiga pode exigir ajustes no ambiente Java e no acesso aos repositórios Maven.

## Observação sobre o escopo
Este repositório pretende implementar funcionalidades próprias e compatíveis com a versão 1.6.4. Não inclui código, texturas ou recursos extraídos de versões modernas do ProjectE.
