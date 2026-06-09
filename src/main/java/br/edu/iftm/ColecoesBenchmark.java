package br.edu.iftm;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.TearDown;
import org.openjdk.jmh.annotations.Warmup;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Warmup(iterations = 5)
@Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@Fork(2)
public class ColecoesBenchmark {

    // Estado usado para benchmarks que variam tamanho entre 1K, 10K e 100K
    @State(Scope.Benchmark)
    public static class GeneralState {
        @Param({"1000", "10000", "100000"})
        public int tamanho;

        public List<Integer> arrayList;
        public LinkedList<Integer> linkedList;

        @Setup(Level.Trial)
        public void setup() {
            arrayList = new ArrayList<>();
            linkedList = new LinkedList<>();
            for (int i = 0; i < tamanho; i++) {
                arrayList.add(i);
                linkedList.add(i);
            }
        }

        @TearDown(Level.Invocation)
        public void tearDown() {
            // Restaura as listas ao estado inicial após cada invocação do benchmark
            arrayList.clear();
            linkedList.clear();
            for (int i = 0; i < tamanho; i++) {
                arrayList.add(i);
                linkedList.add(i);
            }
        }
    }

    // Estado separado para iteração completa — fixo em 100K
    @State(Scope.Benchmark)
    public static class IterationState {
        @Param({"100000"})
        public int tamanho;

        public List<Integer> arrayList;
        public LinkedList<Integer> linkedList;

        @Setup(Level.Trial)
        public void setup() {
            arrayList = new ArrayList<>();
            linkedList = new LinkedList<>();
            for (int i = 0; i < tamanho; i++) {
                arrayList.add(i);
                linkedList.add(i);
            }
        }

        @TearDown(Level.Invocation)
        public void tearDown() {
            // Restaura as listas ao estado inicial após cada invocação do benchmark
            arrayList.clear();
            linkedList.clear();
            for (int i = 0; i < tamanho; i++) {
                arrayList.add(i);
                linkedList.add(i);
            }
        }
    }

    // --- OPERAÇÃO 1: Acesso ao meio da lista ---
    @Benchmark
    public Integer arrayListGetMeio(GeneralState s) {
        return s.arrayList.get(s.tamanho / 2);
    }

    @Benchmark
    public Integer linkedListGetMeio(GeneralState s) {
        return s.linkedList.get(s.tamanho / 2);
    }

    // --- OPERAÇÃO 2: Inserção no início ---
    @Benchmark
    public void arrayListAddInicio(GeneralState s) {
        s.arrayList.add(0, 999);
    }

    @Benchmark
    public void linkedListAddInicio(GeneralState s) {
        s.linkedList.addFirst(999);
    }

    // --- OPERAÇÃO 3: Iteração completa (apenas 100K) ---
    @Benchmark
    public void arrayListIteracao(IterationState s) {
        for (Integer elemento : s.arrayList) {
            int atual = elemento;
        }
    }

    @Benchmark
    public void linkedListIteracao(IterationState s) {
        for (Integer elemento : s.linkedList) {
            int atual = elemento;
        }
    }

    // Método principal para executar o benchmark direto pela IDE ou terminal
    public static void main(String[] args) throws Exception {
        org.openjdk.jmh.runner.options.Options opt = new org.openjdk.jmh.runner.options.OptionsBuilder()
                .include(ColecoesBenchmark.class.getSimpleName())
                .build();

        new org.openjdk.jmh.runner.Runner(opt).run();
    }
}