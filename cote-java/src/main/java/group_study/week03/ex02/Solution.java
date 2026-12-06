package group_study.week03.ex02;

// [프로그래머스] H-Index
// https://school.programmers.co.kr/learn/courses/30/lessons/42747

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Solution {
    public int solution(int[] citations) {
        int n = citations.length;

        // 내림차순 정렬 리스트
        List<Integer> list = Arrays.stream(citations)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .toList();

        int left = 0, right = n - 1;

        // 이진탐색, UpperBound
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (list.get(mid) < mid + 1) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return right + 1;
    }
}

// 6 5 3 1 0