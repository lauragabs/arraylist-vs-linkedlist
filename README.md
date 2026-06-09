# ArrayList vs LinkedList

> Benchmark JMH para comparar desempenho de `ArrayList` e `LinkedList` em operações críticas.

## Descrição do projeto
Este repositório contém um benchmark em Java que usa JMH 1.37 para medir o desempenho de `ArrayList` e `LinkedList` em diferentes operações e tamanhos de coleção.

O objetivo é avaliar empiricamente em quais cenários cada estrutura de dados é mais adequada, mostrando que a notação Big-O por si só não basta para escolher a melhor implementação.

## Tecnologias usadas
- Java 17
- Maven
- JMH 1.37

## Projeto Maven
O projeto é configurado em `pom.xml` com as dependências:
- `org.openjdk.jmh:jmh-core:1.37`
- `org.openjdk.jmh:jmh-generator-annprocess:1.37`

O plugin `maven-shade-plugin` cria um JAR executável que roda o benchmark com `org.openjdk.jmh.Main`.

## Classe de benchmark
A classe principal do benchmark é `br.edu.iftm.ColecoesBenchmark`.

Ela mede as seguintes operações:
- `arrayListGetMeio`: `ArrayList.get(size/2)` para tamanhos de 1K, 10K e 100K
- `linkedListGetMeio`: `LinkedList.get(size/2)` para tamanhos de 1K, 10K e 100K
- `arrayListAddInicio`: `ArrayList.add(0, elemento)` para tamanhos de 1K, 10K e 100K
- `linkedListAddInicio`: `LinkedList.addFirst(elemento)` para tamanhos de 1K, 10K e 100K
- `arrayListIteracao`: iteração completa `for-each` em 100K elementos
- `linkedListIteracao`: iteração completa `for-each` em 100K elementos

O benchmark usa as anotações:
- `@BenchmarkMode(Mode.AverageTime)`
- `@OutputTimeUnit(TimeUnit.NANOSECONDS)`
- `@Warmup(iterations = 5)`
- `@Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)`
- `@Fork(2)`

## Como executar
1. Compile o projeto:

```bash
mvn clean package
```

2. Execute o benchmark:

```bash
java -jar target/arraylist-vs-linkedlist-1.0-SNAPSHOT.jar
```

3. Para executar apenas um benchmark específico, use:

```bash
java -jar target/arraylist-vs-linkedlist-1.0-SNAPSHOT.jar -bm avgt -tu ns -wi 5 -i 5 -f 2 -t 1 -p tamanho=1000 -i 5 -f 2 -r 1s -wi 5 -i 5 br.edu.iftm.ColecoesBenchmark
```

## Estrutura do benchmark
O projeto usa dois estados JMH:
- `GeneralState` para operações com parâmetros de tamanho `1000`, `10000` e `100000`
- `IterationState` para iteração completa fixa em `100000`

Cada estado prepara as coleções com valores iniciais e, após cada invocação, restaura o estado para evitar crescimento acumulado da lista durante o benchmark.

## Resultados do benchmark
Abaixo estão os resultados reais obtidos na máquina de teste:

![Resultados do benchmark JMH](resultado.jpeg)
