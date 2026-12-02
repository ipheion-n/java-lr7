package workshop.task_1_2;

import java.util.stream.LongStream;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class Factorial {


    public static long factorial(long i) {
        // Option 2: LongStream.rangeClosed + reduce
        return LongStream.rangeClosed(1, i).reduce(1, (a, b) -> a * b);

    }
}
