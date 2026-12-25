# Prismatic Update

**Prismatic Update** é um mod de exploração e equipamentos para Minecraft Java Edition 1.21.1. Ele adiciona materiais prismáticos e de estoporânio, um refrator movido pela luz solar, armaduras, armas, voo por bateria, criaturas e eventos especiais.

Versão atual do projeto: **1.0.0**  
Mod loader: **NeoForge 21.1.267**  
Estado: **em desenvolvimento**

## Conteúdo do mod

### Mundo e geração

- **Minério Prismático**
  - Gera nas superfícies de biomas de pico: picos irregulares, picos congelados e picos pedregosos.
  - Pode aparecer entre 3 blocos abaixo e 1 bloco acima da superfície gerada.
  - Acende como a redstone quando recebe luz do sol; durante a aurora, também fica iluminado.
  - Só pode ser minerado com a picareta prismática, a paxel prismática ou uma picareta de netherite com o encantamento Sintonia Prismática.

- **Minério de Estoporânio**
  - Gera no Mundo Superior entre Y -58 e Y 16.
  - Há versões de pedra e ardósia profunda.
  - Exige picareta de diamante ou superior.

- **Aurora prismática**
  - Pode ocorrer em algumas noites no Mundo Superior.
  - Ilumina os minérios prismáticos por aproximadamente 3 minutos na versão atual.
  - O evento é escolhido com base no mundo e no dia.

### Minérios e blocos

- Prismático Bruto
- Lingote Prismático
- Fragmento Prismático
- Graveto Prismático
- Núcleo Prismático
- Catalisador Prismático
- Prisma de Diamante
- Metade do Prisma de Diamante
- Vidro Compactado
- Estoporânio Bruto
- Lingote de Estoporânio
- Pepita de Estoporânio
- Bloco de Prisma
- Bloco de Estoporânio
- Refrator Prismático

### Estoporânio

Minérios de estoporânio podem ser fundidos em lingotes. Os materiais podem ser usados para:

- Converter lingotes em pepitas e blocos;
- Criar ferramentas, o refrator e itens de combate;
- Produzir componentes de equipamentos.

### Ferramentas prismáticas

Todas as ferramentas prismáticas são resistentes ao fogo e usam o nível Prismático: eficiência de mineração 18, bônus de dano 5 e encantabilidade 20.

| Ferramenta | Propriedade |
| --- | --- |
| Espada Prismática | Espada de alto dano |
| Picareta Prismática | Nível prismático com eficiência de mineração 18 |
| Machado Prismático | Machado resistente ao fogo |
| Pá Prismática | Pá resistente ao fogo |
| Enxada Prismática | Enxada resistente ao fogo |
| Paxel Prismática | Combina picareta, machado e pá |

As ferramentas prismáticas podem ser reparadas com lingotes prismáticos. Os equipamentos são inquebráveis por durabilidade, pois usam o componente `Unbreakable`.

### Armadura prismática

- **Capacete Prismático:** concede Visão Noturna contínua enquanto equipado.
- **Conjunto completo:** anula o empurrão de ataques que causem até **3 corações de dano** ao jogador.
- **Espinhos prismáticos:** peças da armadura têm 45% de chance de causar de 1 a 3 de dano ao atacante.
- Todas as peças são resistentes ao fogo.

### Peitorais solares

Os três peitorais têm bateria própria, armazenada diretamente no item. A recarga só acontece quando o jogador está no dia, sem chuva, com o topo da cabeça enxergando o céu e não está voando.

| Nível | Defesas do peitoral | Capacidade | Recarga | Voo contínuo |
| --- | ---: | ---: | ---: | ---: |
| Básico | 10 | 60 kFE | 500 FE/s | 10 s |
| Avançado | 11 | 200 kFE | 2.500 FE/s | 20 s |
| Ultimate | 12 | 600 kFE | 10.000 FE/s | 30 s |

O voo custa **1 kFE por segundo** e funciona como voo criativo enquanto houver energia e tempo disponível. Ao tocar no chão, o limite de tempo é reiniciado.

Efeitos adicionais:

- **Avançado:** aumenta a velocidade em 50% e concede um ponto adicional de defesa.
- **Ultimate:** aumenta a velocidade em 100%, mantém saturação total infinita e concede um ponto adicional de defesa.
- **Básico e Avançado:** recebem Queda Lenta por 5 segundos ao terminar o voo.
- **Ultimate:** anula o dano da queda ao terminar o voo.

### Refrator Prismático

O Refrator Prismático é uma máquina com dois ingredientes e uma saída.

Ele funciona apenas:

- No dia;
- Sem chuva;
- Com céu aberto diretamente acima do bloco;
- Em uma dimensão que possui luz do céu.

O progresso pausa quando o sol falta e é mantido até a receita terminar. Ao ser quebrado, todos os itens armazenados são devolvidos ao mundo.

Receitas:

| Ingredientes | Resultado | Tempo |
| --- | --- | --- |
| 1 Lingote Prismático + 1 Fragmento de Ametista | 2 Fragmentos Prismáticos | 2 minutos |
| 1 Lingote de Netherite + 1 Estrela do Nether | 1 Catalisador Prismático | 5 minutos |

A receita aceita os dois ingredientes em qualquer ordem nos dois espaços.

Quando o mod JEI está instalado, o Refrator Prismático e os aprimoramentos dos peitorais solares aparecem em categorias próprias.

### Sintonia Prismática

O minério prismático e o bloco de prisma exigem uma ferramenta especial.

- A Picareta Prismática funciona automaticamente.
- A Paxel Prismática funciona automaticamente.
- Uma Picareta de Netherite precisa do encantamento **Sintonia Prismática**.

Para criar o encantamento:

1. Use o Refrator Prismático para transformar um Lingote de Netherite e uma Estrela do Nether em um Catalisador Prismático.
2. Combine o catalisador com um livro comum para criar um Livro Encantado de Sintonia Prismática.
3. Use uma bigorna para aplicar o encantamento em uma picareta de netherite.

O encantamento é nível único e só pode ser aplicado em picaretas de netherite.

### Elemental Prismático

- Entidade hostil que pode nascer naturalmente em picos irregulares, congelados ou pedregosos.
- Nasce durante o dia e só em posições com céu aberto.
- Não nasce no modo Pacífico.
- Tem 30 corações de vida.
- Possui ataque corpo a corpo, 6 de resistência a recuo, armadura própria e alcance de perseguição de 32 blocos.
- Cria duas criaturas auxiliares chamadas **Fragmentos Prismáticos Vivos** ao nascer.
- Os Fragmentos seguem o Elemental e atacam quem o machuca.
- Os Fragmentos têm 6 corações de vida e causam 1,5 coração de dano.
- O Elemental se dissipa à noite, exceto quando recebe um nome personalizado.
- A criatura usa sons e partículas cristalinos.

Recompensas ao derrotar o Elemental:

- 2 Lingotes de Estoporânio;
- 50% de chance de soltar um Núcleo Prismático sem Saque, aumentando com níveis de Saque.

### Itens de combate e utilidade

- **Shuriken Prismática:** pilha de até 16 unidades, causa 3 corações de dano e tem tempo máximo de voo de 2 segundos. Retorna ao jogador após atingir um bloco ou expirar; é consumida ao acertar uma entidade.
- **Flashbang Prismática:** pilha de até 16 unidades e detona após 2 segundos. Cega criaturas e jogadores que estiverem olhando na direção do clarão, dentro de 100 blocos e com linha de visão, por 4 segundos. Quem lançou não é afetado.
- **Maçã Prismática:** usa uma Maçã Dourada cercada por blocos de prisma. Concede:
  - Regeneração III por 20 segundos;
  - Absorção V por 3 minutos;
  - Resistência II por 1 minuto;
  - Resistência ao Fogo por 5 minutos;
  - Velocidade II por 2 minutos.
- **Guia do Prismatic Update:** livro escrito no próprio mod com dicas sobre minérios, refrator, ferramentas, armadura, voo solar, Elemental e aurora.
- **Ovo de Spawn do Elemental Prismático:** disponível na aba de ovos de spawn.

### Conquistas

- **Primeiro minério!:** encontre um minério prismático ou de estoporânio.
- **Ferramenta prismática:** obtenha uma ferramenta prismática.
- **Energia dominada:** derrote o Elemental Prismático.

## Compatibilidade

- Minecraft Java Edition: **1.21.1**
- NeoForge: **21.1.x**
- Java para desenvolvimento: **JDK 21**
- Integração opcional: **JEI 19.76.1.484**

## Instalação

1. Instale o NeoForge compatível com Minecraft 1.21.1.
2. Baixe o arquivo `.jar` publicado do Prismatic Update.
3. Coloque o arquivo na pasta `mods` da instalação.
4. Inicie o perfil do NeoForge.

Quando disponível no CurseForge ou Modrinth, os links de download podem ser adicionados nesta seção.

## Executar a partir do código-fonte

Requisitos:

- JDK 21;
- Git;
- Sistema operacional com suporte ao wrapper do Gradle.

Clone o repositório e execute na pasta do projeto:

```powershell
.\gradlew.bat runClient
```

Para gerar o arquivo do mod:

```powershell
.\gradlew.bat build
```

O JAR gerado normalmente fica em `build/libs`.

## Problemas e sugestões

Relate erros pela aba **Issues** do repositório. Inclua:

- versão do Minecraft;
- versão do NeoForge;
- versão do mod;
- descrição do problema;
- passos para reproduzir;
- mods instalados e registro relevante, quando necessário.

## Créditos

- Projeto criado por **altahyde**.
- Estrutura baseada no MDK oficial do [NeoForge](https://github.com/NeoForgeMDKs).
- Integração opcional baseada no JEI.

## Licença

Este projeto é distribuído sob a licença **MIT**. Consulte o arquivo [LICENSE](LICENSE) para o texto completo.
