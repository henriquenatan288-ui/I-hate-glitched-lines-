# I Hate Glitched Lines

Mod client-side para Minecraft Java 1.21.11 + Fabric.

## Objetivo

Investigar e corrigir artefatos visuais (retângulos/linhas) que aparecem ao mirar em blocos, preservando o contorno normal de seleção do Minecraft.

## Estado do projeto

- Estrutura inicial do projeto.
- Ainda não há correção de renderização implementada.
- A causa do artefato precisa ser reproduzida e identificada antes de adicionar Mixins ou alterar o pipeline de renderização.

## Requisitos

- Minecraft Java 1.21.11
- Fabric Loader 0.18.1 ou compatível
- Java 21+

## Compilar

Com Gradle instalado, execute:

```bash
gradle build
```

O JAR será gerado em `build/libs/`.

## Princípios de compatibilidade

- Não cancelar toda a renderização do contorno de blocos.
- Não depender de Sodium para a correção básica.
- Manter a correção pequena e isolada.
- Testar com e sem Sodium e registrar incompatibilidades com evidências.
