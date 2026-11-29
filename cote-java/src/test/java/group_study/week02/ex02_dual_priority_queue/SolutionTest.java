package group_study.week02.ex02_dual_priority_queue;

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
    @DisplayName("공식 예제 1: 모든 원소 삭제")
    void test01(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"I 16", "I -5643", "D -1", "D 1", "D 1", "I 123", "D -1"},
                new int[]{0, 0});
    }

    @Test
    @DisplayName("공식 예제 2: 삭제 후 남은 최댓값과 최솟값")
    void test02(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"I -45", "I 653", "D 1", "I -642", "I 45", "I 97", "D 1", "D -1", "I 333"},
                new int[]{333, -45});
    }

    @Test
    @DisplayName("원소 하나가 최댓값이자 최솟값")
    void test03(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"I 7"},
                new int[]{7, 7});
    }

    @Test
    @DisplayName("빈 큐의 최솟값과 최댓값 삭제는 무시")
    void test04(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"D -1", "D 1"},
                new int[]{0, 0});
    }

    @Test
    @DisplayName("삽입만 했을 때 최댓값을 먼저 반환")
    void test05(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"I 2", "I 10", "I -3"},
                new int[]{10, -3});
    }

    @Test
    @DisplayName("중복 최댓값은 한 번에 하나만 삭제")
    void test06(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"I 5", "I 1", "I 5", "D 1"},
                new int[]{5, 1});
    }

    @Test
    @DisplayName("중복 최솟값은 한 번에 하나만 삭제")
    void test07(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"I -4", "I 2", "I -4", "D -1"},
                new int[]{2, -4});
    }

    @Test
    @DisplayName("같은 값만 있는 큐의 양 끝에서 한 번씩 삭제")
    void test08(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"I 3", "I 3", "I 3", "D 1", "D -1"},
                new int[]{3, 3});
    }

    @Test
    @DisplayName("음수만 남았을 때의 최댓값과 최솟값")
    void test09(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"I -20", "I -3", "I -11", "D 1"},
                new int[]{-11, -20});
    }

    @Test
    @DisplayName("0도 최솟값 삭제 후 큐에 남을 수 있음")
    void test10(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"I -2", "I 0", "I 9", "D -1"},
                new int[]{9, 0});
    }

    @Test
    @DisplayName("양 끝을 번갈아 삭제하면 가운데 값만 남음")
    void test11(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"I 3", "I 1", "I 5", "I 2", "I 4", "D 1", "D -1", "D 1", "D -1"},
                new int[]{3, 3});
    }

    @Test
    @DisplayName("큐가 빈 뒤 초과 삭제해도 다음 삽입에 영향 없음")
    void test12(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"I 50", "D -1", "D 1", "I -8", "I -2"},
                new int[]{-2, -8});
    }

    @Test
    @DisplayName("삭제한 값을 다시 삽입한 뒤 반대쪽에서 삭제")
    void test13(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"I 4", "I 9", "D 1", "I 9", "D -1"},
                new int[]{9, 9});
    }

    @Test
    @DisplayName("최솟값을 연속 삭제하면 큰 두 값만 남음")
    void test14(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"I 5", "I -2", "I 8", "I 1", "D -1", "D -1"},
                new int[]{8, 5});
    }

    @Test
    @DisplayName("부호가 다른 큰 정수의 순서 비교")
    void test15(TestInfo testInfo) {
        checkExtremes(testInfo.getDisplayName(),
                new String[]{"I -2000000000", "I 2000000000", "I 1", "D 1"},
                new int[]{1, -2000000000});
    }

    @Test
    @DisplayName("최대 연산 수에서 마지막 두 삽입까지 처리")
    void test16(TestInfo testInfo) {
        String[] operations = new String[1_000_000];
        for (int i = 0; i < operations.length - 2; i += 2) {
            operations[i] = "I 3";
            operations[i + 1] = "D 1";
        }
        operations[operations.length - 2] = "I -7";
        operations[operations.length - 1] = "I 12";
        checkExtremes(testInfo.getDisplayName(), operations, new int[]{12, -7});
    }

    private void checkExtremes(String description, String[] operations, int[] expected) {
        String input = "입력값 operations=" + preview(operations);
        Supplier<String> message = () -> input + "\n기댓값=" + preview(expected);
        int[] actual = runSolution(() -> new Solution().solution(operations), message);
        if (actual == null) {
            failComparison(message.get() + "\n결괏값=null");
        }
        int index = Arrays.mismatch(expected, actual);
        if (index >= 0) {
            StringBuilder detail = new StringBuilder(message.get())
                    .append("\n결괏값=").append(preview(actual))
                    .append("\n첫 불일치 인덱스=").append(index)
                    .append("\n결과 길이(기댓값=%d, 결괏값=%d)\n".formatted(expected.length, actual.length));
            int lastIndex = Math.max(expected.length, actual.length) - 1;
            for (int i = Math.max(0, index - 4); i <= Math.min(index + 4, lastIndex); i++) {
                detail.append("\n%s [%d] 기댓값=%s | 결괏값=%s".formatted(
                        i == index ? ">>" : "  ", i, valueAt(expected, i), valueAt(actual, i)));
            }
            failComparison(detail.toString());
        }
        System.out.println("[통과] " + description + "\n" + message.get());
    }

    private static String valueAt(int[] values, int index) {
        return index < values.length ? Integer.toString(values[index]) : "원소 없음";
    }
}
