import java.util.ArrayList;
import java.util.List;

public class NumberProcessor {
    public List<String> processNumbers(int[] numbers) {
        List<String> results = new ArrayList<>();
        for (int num : numbers) {
            if (num % 2 == 0) {
                results.add(num + " is Even");
            } else {
                results.add(num + " is Odd");
            }
        }
        return results;
    }
}