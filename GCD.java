import java.util.Scanner;
import java.util.Random;

/**
 * GCD class
 * @author: Keller Yan
 * @version: Java 11
 */
public class GCD {
    /**
     * Program entrypoint
     */
    public static void main(String[] args) {
        // Part 3
        Random random = new Random();

        System.out.println("Comparing the gcd methods using the execution time");
        System.out.println("Number1\t\tNumber2\t\tgcd_1\t\tgcd_2\t\tgcd_3\t\tgcd_4");
        for (int i = 0; i < 20; i++) {
            int m = random.nextInt(1000001);
            int n = random.nextInt(1000001);

            long startTime, endTime;

            startTime = System.nanoTime();
            gcd_1(m, n);
            endTime = System.nanoTime();
            long estimatedTime1 = endTime - startTime;

            startTime = System.nanoTime();
            gcd_2(m, n);
            endTime = System.nanoTime();
            long estimatedTime2 = endTime - startTime;

            startTime = System.nanoTime();
            gcd_3(m, n);
            endTime = System.nanoTime();
            long estimatedTime3 = endTime - startTime;

            startTime = System.nanoTime();
            gcd_4(m, n);
            endTime = System.nanoTime();
            long estimatedTime4 = endTime - startTime;

            System.out.println(String.format("%d\t\t%d\t\t%d\t\t%d\t\t%d\t\t%d", m, n, estimatedTime1, estimatedTime2, estimatedTime3, estimatedTime4));
        }

        System.out.println("\nComparing the gcd methods using the number of iterations");
        System.out.println("Number1\t\tNumber2\t\tgcd_1\t\tgcd_2\t\tgcd_3\t\tgcd_4");
        for (int i = 0; i < 20; i++) {
            int m = random.nextInt(1000001);
            int n = random.nextInt(1000001);

            long startTime, endTime;

            IterationCounter counter1 = new IterationCounter();
            startTime = System.nanoTime();
            gcd_1(m, n, counter1);
            endTime = System.nanoTime();

            IterationCounter counter2 = new IterationCounter();
            startTime = System.nanoTime();
            gcd_2(m, n, counter2);
            endTime = System.nanoTime();

            IterationCounter counter3 = new IterationCounter();
            startTime = System.nanoTime();
            gcd_3(m, n, counter3);
            endTime = System.nanoTime();

            IterationCounter counter4 = new IterationCounter();
            startTime = System.nanoTime();
            gcd_4(m, n, counter4);
            endTime = System.nanoTime();

            System.out.println(String.format("%d\t\t%d\t\t%d\t\t%d\t\t%d\t\t%d", m, n, counter1.get(), counter2.get(), counter3.get(), counter4.get()));
        }
    }

    /**
     * Helper class to count the iterations for each gcd algorithm
     */
    public static class IterationCounter {
        // data members
        public long iterations = 0;
        /**
         * Increments iterations by 1
         */
        public void increment() { iterations++; }
        /**
         * @return iterations value
         */
        public long get() { return iterations; }
    }

    /**
     * There is one for loop that iterates until i>m OR i>n
     * Therefore the time complexity is O(min(m, n))
     * 
     * Finding the greatest common divisor of two numbers starting from 1 up
     * @param m first number
     * @param n second number
     * @return the gcd of m and n
     */
    public static int gcd_1(int m, int n){
        int divisor = 1;
        for(int i=2; i<m && i<n; i++){
            if(m%i == 0 && n%i == 0)
                divisor = i;
            }
        return divisor;
    } 

    /**
     * Finding the greatest common divisor of two numbers starting from 1 up
     * @param m first number
     * @param n second number
     * @param counter counter for number of iterations
     * @return the gcd of m and n
     */
    public static int gcd_1(int m, int n, IterationCounter counter){
        int divisor = 1;
        for(int i=2; i<m && i<n; i++){
            counter.increment();
            if(m%i == 0 && n%i == 0)
                divisor = i;
            }
        return divisor;
    } 

    /**
     * There is one for loop that iterates backwards from n to 1
     * However, since it returns whenever m%i == 0 or n%i == 0, worst
     * case scneario is gcd(m, n) = 1, which exits when i = min(m, n)
     * Therefore the time complexity is O(min(m, n))
     * 
     * Finding the greatest common divisor of two numbers starting from n down
     * @param m first number
     * @param n second number
     * @return the gcd of m and n
     */
    public static int gcd_2(int m, int n){
        int divisor = 1;
            for(int i=n; i>=1; i--){
                if(m%i == 0 && n%i == 0){
                    divisor = i; 
                    break;
                }
        }
        return divisor;
    }

    /**
     * Finding the greatest common divisor of two numbers starting from n down
     * @param m first number
     * @param n second number
     * @param counter counter for number of iterations
     * @return the gcd of m and n
     */
    public static int gcd_2(int m, int n, IterationCounter counter){
        int divisor = 1;
            for(int i=n; i>=1; i--){
                counter.increment();
                if(m%i == 0 && n%i == 0){
                    divisor = i; 
                    break;
                }
        }
        return divisor;
    }

    /**
     * There is one for loop that starts from n/2 and iterates backwards to 1
     * Since constant terms do not change the growth rate, the time complexity is O(min(m, n))
     * min(m, n) for the same reason as gcd_2
     * 
     * Finding the greatest common divisor less than or equal to n/2 (Divisor of n cannot be greater than n/2)
     * @param m first number
     * @param n second number
     * @return the gcd of m and n
     */
    public static int gcd_3(int m, int n) {
        int divisor = 1;
        if(m%n == 0) 
                return n;
        for(int i = n/2; i >= 1; i--){
                if(m%i == 0 && n%i == 0){
                    divisor=i; 
                    break;
            }
        }
        return divisor;
    }

    /**
     * Finding the greatest common divisor less than or equal to n/2 (Divisor of n cannot be greater than n/2)
     * @param m first number
     * @param n second number
     * @param counter counter for number of iterations
     * @return the gcd of m and n
     */
    public static int gcd_3(int m, int n, IterationCounter counter) {
        int divisor = 1;
        if(m%n == 0) 
                return n;
        for(int i = n/2; i >= 1; i--){
                counter.increment();
                if(m%i == 0 && n%i == 0){
                    divisor=i; 
                    break;
            }
        }
        return divisor;
    }

    /**
     * This is a recursive function
     * m%n is always less than n, therefore the worst case is when m%n == (n / 2) +- 1,\
     * because this reduces the least value.
     * Note if m%n < n wasn't true, then smaller value % bigger value = smaller value.
     * Therefore n at worst is about halved each time, giving a time complexity of O(log n)
     * 
     * Euclid’s GCD Recursive Algorithm (the oldest known GCD algorithm)
     * @param m first number
     * @param n second number
     * @return the gcd of m and n
     */
    public static int gcd_4(int m, int n){
        if(m%n == 0) 
            return n;
        else
            return gcd_4(n, m%n);
    }

    /** 
     * Euclid’s GCD Recursive Algorithm (the oldest known GCD algorithm)
     * @param m first number
     * @param n second number
     * @param counter counter for number of iterations
     * @return the gcd of m and n
     */
    public static int gcd_4(int m, int n, IterationCounter counter){
        if(m%n == 0) 
            return n;
        else
            counter.increment();
            return gcd_4(n, m%n, counter);
    }
}

/**
 * Below are the results of an example test run

Comparing the gcd methods using the execution time
Number1         Number2         gcd_1           gcd_2           gcd_3           gcd_4
40821           139188          446061          811907          581190          1021
354431          657873          1043298         869187          626481          655
974521          247878          339879          304499          183867          647
790979          73348           155437          88332           61967           644
952228          223601          465645          274646          155531          615
21912           783529          28603           972113          512932          622
804565          479848          591678          589062          295605          865
927111          798237          967920          1013134         576584          612
424492          126675          155628          155597          77849           693
125980          58768           72401           72294           36203           382
539584          13228           16455           16350           8234            602
364788          742395          448027          913351          457128          606
19214           933293          23817           1129444         572847          843
408064          579793          501089          710727          342051          782
542511          12462           14954           14877           16445           390
980426          457160          551552          550260          275782          636
951604          570420          691248          672710          353909          560
545097          172872          212464          212318          106230          586
238018          916299          307133          1131362         550989          818
257769          657447          304102          793989          387724          570

Comparing the gcd methods using the number of iterations
Number1         Number2         gcd_1           gcd_2           gcd_3           gcd_4
282069          89450           89448           89450           44725           10
142264          14018           14016           14017           7008            9
885073          744566          744564          744566          372283          11
874361          756504          756502          756486          378234          12
594710          908670          594708          908661          454326          10
79573           203639          79571           203639          101819          13
3734            959240          3732            959239          479619          12
926220          646216          646214          646213          323105          7
352981          843715          352979          843715          421857          13
276017          314053          276015          314053          157026          14
348355          390403          348353          390403          195201          10
507986          997667          507984          997667          498833          9
280507          681403          280505          681403          340701          9
232401          925046          232399          925046          462523          8
123538          1748            1746            1711            837             3
894489          903196          894487          903196          451598          12
955107          374786          374784          374786          187393          12
898965          238793          238791          238793          119396          7
960123          893038          893036          893038          446519          13
316962          159328          159326          159327          79663           8
 * 
 *  
 * My theoretical analysis stated that gcd_1, gcd_2, and gcd_3 were O(min(m, n)) and gcd_4 was O(log n)
 *
 * The data does support this, it appears that gcd_1 through gcd_3 scale linearly with the size of the inputs
 * both in terms of time and number of iterations
 * 
 * The min(m, n) is also supported, since the number of iterations scales with the smaller of the two numbers
 * 
 * gcd_3 is about 1/2 of gcd_1 and gcd_2 results, which makes sense as the growth function includes n/2
 * 
 * gcd_4 is significantly more efficient, and does appear to scale logarithmically with the inputs, supporting
 * the theoretical time complexity of O(log n)
 * 
 */