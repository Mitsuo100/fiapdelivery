# Projeto FiapDelivery - Pedro Mitsuo Risardi Nisiaymamoto

---

## Informações do Aluno

- **Nome:** Pedro Mitsuo Risardi Nisiaymamoto
- **RM:** 561710
- **Turma:** 2CCPO
- **Curso:** Ciência da Computação
- **GitHub:** @Mitsuo100

---

## Descrição do Projeto

Este projeto é o resultado do aprendizado nas aulas 1-9 de Programação Orientada a Objetos, onde desenvolvemos o sistema **FiapDelivery**, um sistema de entregas utilizando conceitos fundamentais de orientação a objetos em Java.

O projeto possui funcionalidades relacionadas a veículos, pacotes e rotas de entrega, aplicando herança, encapsulamento, polimorfismo, classes abstratas e interfaces.

---

## Checklist de Implementação

- [x] Aula 1 - Classes e Objetos
- [x] Aula 2 - Métodos
- [x] Aula 3 - Encapsulamento
- [x] Aula 4 - Construtores
- [x] Aula 5 - Associação
- [x] Aula 6 - Herança
- [x] Aula 7 - Polimorfismo
- [x] Aula 8 - Classes Abstratas
- [x] Aula 9 - Interfaces

---

# Perguntas de Reflexão

## Aula 1 - Classes e Objetos

### Sua Resposta:

As classes ajudam a organizar e representar objetos do mundo real dentro do sistema. Criar apenas variáveis soltas funcionaria para poucos usuários, mas em um sistema grande isso se tornaria impossível de manter. Com uma classe é possível criar vários objetos reutilizando a mesma estrutura. No caso do FiapDelivery, podemos criar milhares de pacotes, veículos e rotas sem repetir código. Isso facilita manutenção, organização e escalabilidade do sistema. Além disso, as classes permitem aplicar conceitos importantes como encapsulamento e herança.

---

## Aula 2 - Métodos

### Sua Resposta:

Criar métodos específicos protege o sistema contra alterações incorretas nos dados. Se qualquer programador pudesse alterar o saldo diretamente, poderiam acontecer erros como valores negativos ou mudanças sem validação. Os métodos permitem centralizar regras de negócio e validar informações antes de modificar os atributos. Isso aumenta a segurança e evita falhas no sistema. Além disso, facilita manutenção futura, pois qualquer alteração na lógica fica concentrada em um único método.

---

## Aula 3 - Encapsulamento

### Sua Resposta:

Os atributos privados protegem os dados internos do objeto contra alterações indevidas. Os métodos get apenas permitem visualizar as informações de forma controlada, sem modificar diretamente o valor original. Já deixar os atributos públicos seria perigoso porque qualquer parte do sistema poderia alterar os dados sem validação. Isso poderia causar inconsistências e erros no sistema. O encapsulamento garante maior segurança e controle sobre os objetos.

---

## Aula 4 - Construtores

### Sua Resposta:

Gerar getters e setters para tudo automaticamente pode comprometer a segurança e a lógica do sistema. Alguns atributos não devem ser alterados livremente, como modelo de veículo ou placa sem validação. Criar métodos específicos permite controlar alterações importantes e aplicar regras de negócio corretamente. Isso evita fraudes, dados inválidos e mudanças indevidas no sistema. Além disso, deixa o código mais organizado e próximo das situações do mundo real.

---

## Aula 5 - Associação

### Sua Resposta:

Utilizar o objeto completo em vez de apenas uma String permite acessar todas as informações e comportamentos relacionados ao objeto. Se a viagem tivesse apenas o nome do passageiro, não seria possível alterar saldo, validar dados ou acessar outros métodos importantes. A associação facilita integração entre classes e torna o sistema mais flexível. Dessa forma, os objetos conseguem interagir corretamente entre si dentro das regras do sistema.

---

## Aula 6 - Herança

### Sua Resposta:

O Java protege os atributos privados para garantir o encapsulamento e impedir alterações diretas sem controle. Mesmo que a classe filha herde características da mãe, ela deve respeitar as regras definidas pela superclasse. Isso evita mudanças indevidas e mantém a segurança dos dados. O uso de super() e métodos específicos garante que a lógica do sistema continue organizada e protegida.

---

## Aula 7 - Polimorfismo

### Sua Resposta:

O método precisa existir na classe mãe para que o Java reconheça que todas as subclasses terão aquele comportamento. Sem isso, não seria possível chamar o método utilizando uma referência genérica do tipo Veiculo. O polimorfismo permite tratar diferentes objetos de maneira uniforme, mantendo flexibilidade no sistema. Isso facilita expansão e reutilização de código.

---

## Aula 8 - Classes Abstratas

### Sua Resposta:

Não faz sentido criar um veículo genérico sem definir se ele é carro, moto ou caminhão. A classe abstrata impede que objetos incompletos sejam criados diretamente. Se esquecêssemos o abstract, alguém poderia instanciar um Veiculo sem implementar os comportamentos necessários, causando falhas na lógica do sistema. As classes abstratas servem para definir uma base comum obrigatória para as subclasses.

---

## Aula 9 - Interfaces

### Sua Resposta:

A herança múltipla pode causar conflitos quando duas classes possuem métodos com o mesmo nome. As interfaces evitam esse problema porque funcionam como contratos, obrigando a implementação dos métodos sem compartilhar código diretamente. Isso permite que uma classe implemente vários comportamentos diferentes sem gerar ambiguidade. Dessa forma, o sistema fica mais organizado e flexível.

---

## Desafios Técnicos Implementados

### Desafio Pessoal

**Qual foi o domínio que você escolheu para seu projeto pessoal?**

Sistema de entregas chamado FiapDelivery.

---

**Quais classes você criou?**

- Veiculo
- Moto
- Caminhao
- Pacote
- Rota
- Rastreavel
- SistemaPrincipal

---

**Qual foi o maior desafio técnico que você enfrentou?**

O maior desafio foi entender como aplicar corretamente herança, polimorfismo e interfaces no projeto. No começo foi difícil compreender como as classes se relacionavam e como utilizar abstract, extends e implements corretamente. Também tive dificuldades com os packages e organização das pastas no IntelliJ, pois o sistema não reconhecia algumas classes. Após revisar os conceitos e reorganizar a estrutura do projeto, consegui resolver os erros e entender melhor como a orientação a objetos funciona na prática. Isso ajudou bastante na construção do sistema e na reutilização do código.

---

## Conclusão

### O que você aprendeu nestas 9 aulas?

Aprendi os principais conceitos de Programação Orientada a Objetos em Java, como classes, objetos, métodos, encapsulamento, construtores, herança, polimorfismo, classes abstratas e interfaces. Também aprendi a organizar melhor os projetos e estruturar o código de forma mais profissional. O projeto ajudou bastante a entender como esses conceitos funcionam juntos em um sistema real.

---

### Qual conceito foi mais difícil de entender?

O conceito mais difícil foi polimorfismo e classes abstratas, principalmente entender como o Java identifica métodos sobrescritos nas subclasses. Depois de praticar mais e criar exemplos no projeto, consegui compreender melhor o funcionamento.

---

### O que você melhoraria no seu projeto se pudesse refazer?

Eu melhoraria a organização das classes e adicionaria mais funcionalidades ao sistema, como cadastro de clientes, cálculo de frete e rastreamento mais detalhado das entregas. Também adicionaria tratamento de erros e menus interativos para deixar o sistema mais completo.