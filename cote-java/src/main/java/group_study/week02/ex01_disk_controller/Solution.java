package group_study.week02.ex01_disk_controller;

// [프로그래머스] 디스크 컨트롤러
// https://school.programmers.co.kr/learn/courses/30/lessons/42627

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public int solution(int[][] jobs) {
        // 시간 순서대로 정렬
        Job[] jobList = new Job[jobs.length];
        for (int i = 0; i < jobs.length; i++) {
            jobList[i] = new Job(i, jobs[i][0], jobs[i][1]);
        }
        Arrays.sort(jobList, Comparator.comparingInt(Job::start));

        // 실제 디스크 동작 큐
        PriorityQueue<Job> pq = new PriorityQueue<>(Comparator.comparingInt(Job::duration)
                .thenComparingInt(Job::start)
                .thenComparingInt(Job::number));

        int index = 0;
        int currentTime = 0;
        int result = 0;

        while (index < jobList.length || !pq.isEmpty()) {
            // 남은 작업이 있는데 큐가 비어 있다면
            // 현재 시간을 다음 작업 시작점까지 흘려보냄
            if (pq.isEmpty()) {
                currentTime = Math.max(currentTime, jobList[index].start());
            }

            // 현재 시간을 기준으로 처리되지 않은 작업들을 큐에 넣음
            while (index < jobList.length && jobList[index].start() <= currentTime) {
                pq.offer(jobList[index++]);
            }

            // 큐에서 꺼내서 작업 시작
            Job currentJob = pq.poll();
            currentTime += currentJob.duration();
            // 작업 대기시간은 현재 작업 시작시간을 기준으로 함
            result += currentTime - currentJob.start();
        }

        return result / jobs.length;
    }

    record Job(int number, int start, int duration) {}
}
