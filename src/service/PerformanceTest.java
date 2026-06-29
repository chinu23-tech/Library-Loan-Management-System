package service;

public class PerformanceTest {

    public static void main(String[] args) {

        // WARM UP
        PerformanceEvaluator.statementVsPrepared();

        // TESTS
        PerformanceEvaluator.individualInsertTest(
                1000
        );

        PerformanceEvaluator.batchInsertTest(
                1000
        );

        PerformanceEvaluator.statementVsPrepared();

        PerformanceEvaluator.generateReport();
    }
}