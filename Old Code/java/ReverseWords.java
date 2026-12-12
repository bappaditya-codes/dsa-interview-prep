
import java.util.*;
import java.util.stream.*;

public class ReverseWords {
    public static void main(String[] args) {

        String str = "Java is powerful";

        String result = Arrays.stream(str.split(" "))
            .map(word ->
                new StringBuilder(word).reverse().toString()
            )
            .collect(Collectors.joining(" "));

        System.out.println(result);
    }
}
