package group_study.week02.ex02_dual_priority_queue;

// [프로그래머스] 이중 우선순위 큐
// https://school.programmers.co.kr/learn/courses/30/lessons/42628

import java.util.TreeMap;

class Solution {
    public int[] solution(String[] operations) {
        // PriorityQueue는 우선순위가 높은 항목만 확인할 수 있음
        // 삽입한 숫자를 Key, 해당 숫자가 나온 횟수를 Value로 하는 TreeMap (Key에 대한 정렬과 위아래 확인 가능)
        TreeMap<Integer, Integer> heap = new TreeMap<>();

        for (String operation : operations) {
            String[] split = operation.split("\\s", -1);
            int number = Integer.parseInt(split[1]);
            switch (split[0]) {
                case "I" -> heap.merge(number, 1, Integer::sum);
                case "D" -> {
                    if (heap.isEmpty()) {
                        continue;
                    }

                    // "D 1"이면 최댓값, "D -1"이면 최솟값 삭제
                    int value = number == 1 ? heap.lastKey() : heap.firstKey();
                    int count = heap.get(value);

                    // 1개만 남았을 때에는 힙에서 완전 삭제, 그렇지 않다면 횟수 1 차감
                    if (count == 1) {
                        heap.remove(value);
                    } else {
                        heap.merge(value, -1, Integer::sum);
                    }
                }
            }
        }

        return heap.isEmpty()
                ? new int[]{0, 0}
                : new int[]{heap.lastKey(), heap.firstKey()};
    }
}
