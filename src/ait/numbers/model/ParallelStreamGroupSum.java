package ait.numbers.model;

import java.util.Arrays;

public class ParallelStreamGroupSum extends GroupSum {

    public ParallelStreamGroupSum(int[][] numberGroups) {
        super(numberGroups);
    }

    @Override
    public int computeSum() {
        //TODO Homework: compute sum of numbers in each group using parallel stream
        return Arrays.stream(numberGroups).parallel().mapToInt(oneGroup -> Arrays.stream(oneGroup).sum()).sum();
    }
}
