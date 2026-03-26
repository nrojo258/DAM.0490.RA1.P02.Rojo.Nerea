package nerea.rojo.ra1.aea12.p02.app2.lloguers;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CalculLloguerEnParalelAmbRetorn {
    
    private static final List<Immoble> llistaCompartida = new ArrayList<>();
    
    public static void main(String[] args) {
        
        System.out.println("=== Exemple 1: CompletableFuture amb retorn (Càlcul d'ingressos nets) ===");
        
        List<Immoble> immobles = List.of(
            new Immoble(1, "Carrer Major 10", "Pis", 800, 6.35, 15),
            new Immoble(2, "Avinguda Diagonal 45", "Local", 1200, 6.35, 12),
            new Immoble(3, "Plaza Catalunya 5", "Garatge", 150, 6.35, 8),
            new Immoble(4, "Carrer Balmes 23", "Pis", 950, 6.35, 15),
            new Immoble(5, "Rambla Nova 78", "Local", 1800, 6.35, 10)
        );
        
        List<CompletableFuture<Double>> futures = new ArrayList<>();
        
        for (Immoble i : immobles) {
            futures.add(calcularIngresNetRetornant(i));
        }
        
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
        
        System.out.println("\nResultats retornats:");
        futures.forEach(f -> System.out.println("Ingrés net: " + f.join()));
        
        System.out.println("\nLlista compartida:");
        synchronized (llistaCompartida) {
            llistaCompartida.forEach(System.out::println);
        }
    }
    
    private static CompletableFuture<Double> calcularIngresNetRetornant(Immoble i) {
        return CompletableFuture.supplyAsync(() -> {
            i.calcularIngresNet();
            
            synchronized (llistaCompartida) {
                llistaCompartida.add(i);
            }
            
            return i.getIngresNet();
        });
    }
}