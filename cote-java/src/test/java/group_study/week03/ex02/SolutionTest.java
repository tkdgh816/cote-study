package group_study.week03.ex02;

import java.util.Arrays;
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
        checkHIndex(testInfo.getDisplayName(), new int[]{3, 0, 6, 1, 5}, 3);
    }

    @Test
    @DisplayName("인용되지 않은 논문 한 편")
    void test02(TestInfo testInfo) {
        checkHIndex(testInfo.getDisplayName(), new int[]{0}, 0);
    }

    @Test
    @DisplayName("한 번 인용된 논문 한 편")
    void test03(TestInfo testInfo) {
        checkHIndex(testInfo.getDisplayName(), new int[]{1}, 1);
    }

    @Test
    @DisplayName("한 논문이 최대 인용 횟수에 도달")
    void test04(TestInfo testInfo) {
        checkHIndex(testInfo.getDisplayName(), new int[]{10000}, 1);
    }

    @Test
    @DisplayName("모든 인용 횟수가 0")
    void test05(TestInfo testInfo) {
        checkHIndex(testInfo.getDisplayName(), new int[]{0, 0, 0}, 0);
    }

    @Test
    @DisplayName("한 논문에만 인용이 집중")
    void test06(TestInfo testInfo) {
        checkHIndex(testInfo.getDisplayName(), new int[]{0, 0, 100, 0}, 1);
    }

    @Test
    @DisplayName("모든 논문의 인용 횟수가 논문 수보다 큼")
    void test07(TestInfo testInfo) {
        checkHIndex(testInfo.getDisplayName(), new int[]{8, 9, 10}, 3);
    }

    @Test
    @DisplayName("정답이 인용 횟수 배열에 없는 경우")
    void test08(TestInfo testInfo) {
        checkHIndex(testInfo.getDisplayName(), new int[]{0, 4, 4}, 2);
    }

    @Test
    @DisplayName("기준값과 같은 논문도 포함")
    void test09(TestInfo testInfo) {
        checkHIndex(testInfo.getDisplayName(), new int[]{3, 3, 3, 0}, 3);
    }

    @Test
    @DisplayName("인용 횟수가 같아도 기준값을 넘길 수 없는 경우")
    void test10(TestInfo testInfo) {
        checkHIndex(testInfo.getDisplayName(), new int[]{2, 2, 2, 2}, 2);
    }

    @Test
    @DisplayName("기준을 만족하는 논문이 한 편 부족한 경우")
    void test11(TestInfo testInfo) {
        checkHIndex(testInfo.getDisplayName(), new int[]{4, 4, 4, 2}, 3);
    }

    @Test
    @DisplayName("기준값에서 모든 논문이 일치")
    void test12(TestInfo testInfo) {
        checkHIndex(testInfo.getDisplayName(), new int[]{4, 4, 4, 4}, 4);
    }

    @Test
    @DisplayName("오름차순 인용 횟수")
    void test13(TestInfo testInfo) {
        checkHIndex(testInfo.getDisplayName(), new int[]{1, 2, 3, 4, 5, 6}, 3);
    }

    @Test
    @DisplayName("내림차순 인용 횟수")
    void test14(TestInfo testInfo) {
        checkHIndex(testInfo.getDisplayName(), new int[]{7, 6, 5, 4, 3, 2, 1}, 4);
    }

    @Test
    @DisplayName("낮은 인용 횟수와 높은 인용 횟수가 섞인 경우")
    void test15(TestInfo testInfo) {
        checkHIndex(testInfo.getDisplayName(), new int[]{10, 1, 9, 1, 8, 1, 7, 1}, 4);
    }

    @Test
    @DisplayName("최대 개수의 논문이 모두 최대 횟수만큼 인용")
    void test16(TestInfo testInfo) {
        int[] citations = new int[1_000];
        Arrays.fill(citations, 10_000);
        checkHIndex(testInfo.getDisplayName(), citations, 1000);
    }

    private void checkHIndex(String description, int[] citations, int expected) {
        String input = "입력값 citations=" + preview(citations);
        Supplier<String> message = () -> input + "\n기댓값=" + expected;
        int actual = runSolution(() -> new Solution().solution(citations), message);
        if (expected != actual) {
            failComparison(message.get() + "\n결괏값=" + actual);
        }
        System.out.println("[통과] " + description + "\n" + message.get());
    }
}
