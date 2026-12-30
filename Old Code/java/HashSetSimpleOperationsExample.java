import java.util.HashSet;
import java.util.Set;

public class HashSetSimpleOperationsExample {
    public static void main(String[] args) {
        Set<String> popularCities = new HashSet<>();
        System.out.println("Is popularCities set empty? : " + popularCities.isEmpty());

        popularCities.add("Delhi");
        popularCities.add("Kolkata");
        popularCities.add("Chennai");
        popularCities.add("Mumbai");
        
        System.out.println("Number of cities in the HashSet " + popularCities.size());
        String cityName = "Delhi";
        if(popularCities.contains(cityName)) {
            System.out.println(cityName + " is in the popular cities set.");
        } else {
            System.out.println(cityName + " is not in the popular cities set.");
        }
    }
}
