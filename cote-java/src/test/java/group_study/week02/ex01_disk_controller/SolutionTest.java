package group_study.week02.ex01_disk_controller;

import java.util.function.Supplier;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;

import static support.ArrayPreview.preview;
import static support.TestCaseOutput.failComparison;
import static support.TestCaseOutput.runSolution;

class SolutionTest {

    @Test
    @DisplayName("공식 예제")
    void test01(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{0, 3}, {1, 9}, {3, 5}}, 8);
    }

    @Test
    @DisplayName("최소 입력")
    void test02(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{0, 1}}, 1);
    }

    @Test
    @DisplayName("첫 요청까지의 유휴 시간은 반환 시간에서 제외")
    void test03(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{1000, 1000}}, 1000);
    }

    @Test
    @DisplayName("동시 요청은 짧은 작업부터 처리")
    void test04(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{2, 9}, {2, 1}, {2, 5}}, 7);
    }

    @Test
    @DisplayName("처리 도중에 도착한 짧은 작업은 완료까지 대기")
    void test05(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{0, 10}, {1, 1}}, 10);
    }

    @Test
    @DisplayName("완료 시각에 도착한 작업도 다음 작업 선택에 포함")
    void test06(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{0, 4}, {1, 8}, {4, 2}}, 6);
    }

    @Test
    @DisplayName("요청 시각이 뒤섞인 입력")
    void test07(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{8, 1}, {2, 6}, {0, 5}, {1, 2}}, 7);
    }

    @Test
    @DisplayName("대기 작업이 없으면 다음 요청 시각까지 대기")
    void test08(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{0, 1}, {10, 2}, {20, 3}}, 2);
    }

    @Test
    @DisplayName("반환 시간 평균의 소수 부분 버림")
    void test09(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{0, 2}, {0, 3}}, 3);
    }

    @Test
    @DisplayName("소요 시간이 같은 작업이 서로 다른 시각에 도착")
    void test10(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{0, 4}, {1, 3}, {2, 3}}, 6);
    }

    @Test
    @DisplayName("동일한 요청도 각각 처리")
    void test11(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{0, 3}, {0, 3}, {0, 3}}, 6);
    }

    @Test
    @DisplayName("대기 중인 긴 작업보다 새로 도착한 짧은 작업을 먼저 처리")
    void test12(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{0, 5}, {1, 10}, {2, 4}, {6, 1}}, 8);
    }

    @Test
    @DisplayName("유휴 시간 이후 동시 요청의 우선순위 재평가")
    void test13(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{0, 2}, {10, 6}, {10, 2}, {11, 1}}, 3);
    }

    @Test
    @DisplayName("완료 시각마다 다음 작업을 즉시 시작")
    void test14(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{0, 3}, {3, 2}, {5, 1}}, 2);
    }

    @Test
    @DisplayName("최대 요청 시각의 작업도 대기열에 포함")
    void test15(TestInfo testInfo) {
        checkAverageTime(testInfo.getDisplayName(), new int[][]{{0, 1000}, {1, 1000}, {1000, 1}}, 1000);
    }

    @Test
    @DisplayName("최대 개수의 작업이 동시에 최대 소요 시간으로 요청")
    void test16(TestInfo testInfo) {
        int[][] jobs = new int[500][2];
        for (int[] job : jobs) {
            job[1] = 1_000;
        }
        // 반환 시간은 1,000부터 500,000까지 1,000씩 증가합니다.
        checkAverageTime(testInfo.getDisplayName(), jobs, 250_500);
    }

    private void checkAverageTime(String description, int[][] jobs, int expected) {
        String input = "입력값 jobs=" + preview(jobs);
        Supplier<String> message = () -> input + "\n평균 반환 시간 기댓값=" + expected;
        int actual = runSolution(() -> new Solution().solution(jobs), message);
        if (expected != actual) {
            failComparison(message.get() + "\n결괏값=" + actual);
        }
        System.out.println("[통과] " + description + "\n" + message.get());
    }
}
