import org.example.PrimeNumberChecker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PrimeNumberCheckerTest {

    private PrimeNumberChecker checker = new PrimeNumberChecker();

    //Numbers Less than 2 (T1,T2)
    @Test
    void testNumberLessThanTwo(){
        assertFalse(checker.isPrime(1));
        assertFalse(checker.isPrime(-1));
    }

    //The Smallest Prime (T3)
    @Test
    void testNumberIsTwo(){
        assertTrue(checker.isPrime(2));
    }

    //Odd Prime Numbers Greater than 2 (T4, T5)
    @Test
    void testOddPrimeMoreThanTwo(){
        assertTrue(checker.isPrime(5));
        assertTrue(checker.isPrime(71));
    }

    //Odd Non-Prime Numbers(T6,T7)
    @Test
    void testOddNonPrime(){
        assertFalse(checker.isPrime(9));
        assertFalse(checker.isPrime(15));
    }

    //Even Non-Prime Numbers Greater than 2
    @Test
    void testEvenNonPrime(){
        assertFalse(checker.isPrime(4));
        assertFalse(checker.isPrime(50));
        assertFalse(checker.isPrime(100));
    }


}

