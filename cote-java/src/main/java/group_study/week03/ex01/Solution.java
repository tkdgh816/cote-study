package group_study.week03.ex01;

// [프로그래머스] 가장 큰 수
// https://school.programmers.co.kr/learn/courses/30/lessons/42746

import java.util.Arrays;

class Solution {
    public String solution(int[] numbers) {
        StringBuilder sb = new StringBuilder();
        var nums = Arrays.stream(numbers)
                .mapToObj(Number::new)
                .sorted()
                .toList();


        boolean isZero = true;
        for (Number num : nums) {
            if (num.n == 0 && isZero) {
                continue;
            }

            isZero = false;
            sb.append(num.n);
        }

        String answer = sb.toString();
        return answer.isBlank() ? "0" : answer;
    }

    record Number(int n) implements Comparable<Number> {
        @Override
        public int compareTo(Number o) {
            String c1 = "%d%d".formatted(this.n, o.n);
            String c2 = "%d%d".formatted(o.n, this.n);
            return Integer.compare(
                    Integer.parseInt(c2),
                    Integer.parseInt(c1)
            );
        }
    }
}
