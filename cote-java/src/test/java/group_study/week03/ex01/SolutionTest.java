package group_study.week03.ex01;

import java.util.function.Supplier;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;

import static support.ArrayPreview.preview;
import static support.TestCaseOutput.failComparison;
import static support.TestCaseOutput.runSolution;

class SolutionTest {

    @Test
    @DisplayName("공식 예제 1")
    void test01(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{6, 10, 2}, "6210");
    }

    @Test
    @DisplayName("공식 예제 2")
    void test02(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{3, 30, 34, 5, 9}, "9534330");
    }

    @Test
    @DisplayName("0 하나")
    void test03(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{0}, "0");
    }

    @Test
    @DisplayName("최대 원솟값 하나")
    void test04(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{1000}, "1000");
    }

    @Test
    @DisplayName("여러 개의 0은 한 자리로 표현")
    void test05(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{0, 0, 0}, "0");
    }

    @Test
    @DisplayName("양수 뒤에 모든 0 유지")
    void test06(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{0, 10, 0}, "1000");
    }

    @Test
    @DisplayName("짧은 접두사가 먼저 오는 경우")
    void test07(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{121, 12}, "12121");
    }

    @Test
    @DisplayName("긴 수가 접두사보다 먼저 오는 경우")
    void test08(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{12, 128}, "12812");
    }

    @Test
    @DisplayName("반복되는 접두사의 마지막 자리로 순서 결정")
    void test09(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{830, 8308}, "8308830");
    }

    @Test
    @DisplayName("연결 결과가 같은 두 수")
    void test10(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{12, 1212}, "121212");
    }

    @Test
    @DisplayName("중복된 수를 모두 사용")
    void test11(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{34, 3, 34}, "34343");
    }

    @Test
    @DisplayName("자릿수가 다른 10의 거듭제곱")
    void test12(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{1000, 10, 1, 100}, "1101001000");
    }

    @Test
    @DisplayName("첫 자리가 같은 세 수")
    void test13(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{9, 990, 991}, "9991990");
    }

    @Test
    @DisplayName("사전순과 연결 순서가 다른 경우")
    void test14(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{432, 43243}, "43243432");
    }

    @Test
    @DisplayName("정수형 범위를 넘는 결과")
    void test15(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[]{999, 999, 999, 999, 999, 999, 999}, "999999999999999999999");
    }

    @Test
    @DisplayName("최대 길이에서 모두 0")
    void test16(TestInfo testInfo) {
        checkLargestNumber(testInfo.getDisplayName(), new int[100_000], "0");
    }

    private void checkLargestNumber(String description, int[] numbers, String expected) {
        String input = "입력값 numbers=" + preview(numbers);
        Supplier<String> message = () -> input + "\n기댓값=" + expected;
        String actual = runSolution(() -> new Solution().solution(numbers), message);
        if (!expected.equals(actual)) {
            failComparison(message.get() + "\n결괏값=" + actual);
        }
        System.out.println("[통과] " + description + "\n" + message.get());
    }
}
