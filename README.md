# Sistema de Gerenciamento de Biblioteca - Herança vs. Composição

Este projeto foi desenvolvido como uma atividade acadêmica para explorar, analisar e demonstrar na prática os conceitos de **Acoplamento Forte** gerados pelo uso da herança e como a **Composição** (através do padrão de projeto *Strategy*) pode ser utilizada como uma alternativa eficaz para promover o baixo acoplamento e aumentar a flexibilidade do código em Java.

## Estrutura do Projeto

O sistema foi dividido em dois pacotes (packages) distintos para fins comparativos:

```text
src/
├── atividade1_heranca/            # Demonstração de Acoplamento Forte
│   ├── UsuarioBiblioteca.java     # Classe base (Pai)
│   ├── Estudante.java             # Subclasse (Filha) - Refém da classe pai
│   └── Main.java                  # Executável da simulação com Herança
│
└── atividade2_composicao/         # Demonstração de Baixo Acoplamento
    ├── RegraMulta.java            # Interface que dita o contrato do comportamento
    ├── MultaPadrao.java           # Estratégia concreta de multa cobrada
    ├── MultaIsenta.java           # Estratégia concreta de isenção de multa
    ├── Usuario.java               # Classe principal que utiliza Composição 
    └── Main.java                  # Executável da simulação com Composição