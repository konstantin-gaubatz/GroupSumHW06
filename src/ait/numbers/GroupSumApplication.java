package ait.numbers;

import ait.numbers.model.ExecutorGroupSum;
import ait.numbers.model.GroupSum;
import ait.numbers.model.ParallelStreamGroupSum;
import ait.numbers.model.ThreadGroupSum;
import ait.numbers.test.GroupSumPerformanceTest;

import java.util.Random;

public class GroupSumApplication {

    private static final int N_GROUPS = 10_000;
    private static final int N_NUMBERS_GROUP = 10_000;
    private static final int[][] NUMBERS = new int[N_GROUPS][N_NUMBERS_GROUP];

    private static Random random = new Random();


    public static void main(String[] args) {

        fillArray();
        GroupSum threadGroupSum = new ThreadGroupSum(NUMBERS);
        GroupSum executrGroupSum = new ExecutorGroupSum(NUMBERS);
        GroupSum parallelGroupSum = new ParallelStreamGroupSum(NUMBERS);
        new GroupSumPerformanceTest("ThreadGroupSum", threadGroupSum).runTest();
        new GroupSumPerformanceTest("ExecutorGroupSum", executrGroupSum).runTest();
        new GroupSumPerformanceTest("ParallelGroupSum", parallelGroupSum).runTest();
    }

    private static void fillArray() {
        for (int i = 0; i < NUMBERS.length; i++) {
            for (int j = 0; j < NUMBERS[i].length; j++) {
                NUMBERS[i][j] = random.nextInt();
            }
        }
    }
}
