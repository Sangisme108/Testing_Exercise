import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class NumberProcessorTest {
    @Test
    public void testStatementCoverage() {
        NumberProcessor processor = new NumberProcessor();
        int[] input = {2, 3}; // Số 2 đi vào nhánh if, số 3 đi vào nhánh else
        List<String> result = processor.processNumbers(input);
        assertEquals(2, result.size());
    }
}