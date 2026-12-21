
import java.util.concurrent.*;

public class CompletableFutureDemo {
    public static void main(String[] args) {

        CompletableFuture<String> future =
            CompletableFuture.supplyAsync(() -> {
                return "Data fetched from API";
            });

        CompletableFuture<String> result =
            future.thenApply(data -> data.toUpperCase());

        System.out.println(result.join());
    }
}
