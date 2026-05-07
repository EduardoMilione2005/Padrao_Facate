# 📺 Controle Remoto — Padrão Façade

Projeto Java demonstrando o **Padrão de Projeto Façade** aplicado a um sistema de Home Theater com testes unitários JUnit 5.

---

## 🎯 Sobre o Padrão Façade

O **Façade** (Fachada) é um padrão estrutural que fornece uma interface simplificada para um conjunto complexo de subsistemas. O cliente não precisa conhecer os detalhes internos de cada componente — basta interagir com a fachada.

### Analogia
Imagine um controle remoto de home theater: você pressiona **"Modo Cinema"** e o controle liga a TV, configura o som surround e inicia o streaming automaticamente. Você não precisa operar cada aparelho separadamente.

---

## 🏗️ Estrutura do Projeto

```
controle-remoto/
├── pom.xml
├── diagrama-classes.mermaid
├── src/
│   ├── main/java/controleremoto/
│   │   ├── dispositivos/
│   │   │   ├── Televisao.java          ← Subsistema 1
│   │   │   ├── SomSurround.java        ← Subsistema 2
│   │   │   └── StreamingPlayer.java    ← Subsistema 3
│   │   └── facade/
│   │       └── ControleRemotoFacade.java ← FAÇADE
│   └── test/java/controleremoto/
│       ├── TelevisaoTest.java
│       ├── SomSurroundTest.java
│       ├── StreamingPlayerTest.java
│       └── ControleRemotoFacadeTest.java
```

---

## 🧩 Componentes

### Subsistemas (classes internas)
| Classe | Responsabilidade |
|---|---|
| `Televisao` | Ligar/desligar, controle de volume e canal |
| `SomSurround` | Ligar/desligar, volume e modo de áudio |
| `StreamingPlayer` | Ligar/desligar, reproduzir, pausar e parar |

### Façade
| Classe | Responsabilidade |
|---|---|
| `ControleRemotoFacade` | Interface unificada para os três subsistemas |

### Operações compostas da Façade
| Método | O que faz |
|---|---|
| `ativarModoCinema(filme)` | Liga TV + Som (5.1) + Streaming e reproduz o filme |
| `ativarModoTV(canal)` | Liga TV + Som (Stereo) e sintoniza o canal |
| `pausarEntretenimento()` | Pausa o streaming |
| `desligarTudo()` | Para tudo e desliga todos os dispositivos |

---

## ▶️ Como executar

### Pré-requisitos
- Java 17+
- Maven 3.8+

### Rodar os testes
```bash
mvn test
```

### Compilar o projeto
```bash
mvn compile
```

---

## 🧪 Testes

| Classe de Teste | Qtd. de Testes |
|---|---|
| `TelevisaoTest` | 13 |
| `SomSurroundTest` | 12 |
| `StreamingPlayerTest` | 11 |
| `ControleRemotoFacadeTest` | 14 |
| **Total** | **50** |

---

## 📐 Diagrama de Classes

Veja o arquivo `diagrama-classes.mermaid` para visualizar o diagrama completo.
Você pode renderizá-lo em: [https://mermaid.live](https://mermaid.live)
