package com.github.ekrall1.aoc2026.days;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day06 implements Day {

    private Map<String, ArrayList<String>> adjacencyMap = new HashMap<>();

    private void buildadjacencyMap(String input) {
        List<String> lines = input.lines().toList();

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            String[] parts = line.split("\\-");
            String node = parts[0];
            String[] neighbors = parts[1].split(",");
            for (int n = 0; n < neighbors.length; n++) {
                adjacencyMap.computeIfAbsent(node, _ -> new ArrayList<String>()).add(neighbors[n]);
                adjacencyMap.computeIfAbsent(neighbors[n], _ -> new ArrayList<String>()).add(node);
            }
        }
    }

    private String part1LeafRemovalBFS(String startNode) {

        Map<String, Integer> degree = new HashMap<>();
        Deque<String> queue = new ArrayDeque<>();

        // initialization
        int remainingNodes = adjacencyMap.size();

        for (Map.Entry<String, ArrayList<String>> entry : adjacencyMap.entrySet()) {
            degree.put(entry.getKey(), entry.getValue().size());

            if (entry.getValue().size() == 2) {
                queue.offer(entry.getKey());
            }
        }

        while (remainingNodes > 1) {
            int currentSize = queue.size();
            remainingNodes -= currentSize;

            for (int i = 0; i < currentSize; i++) {
                String leaf = queue.pollFirst();
                var neighbors = adjacencyMap.getOrDefault(leaf, new ArrayList<>());
                for (String n : neighbors) {
                    int newConnections = degree.get(n) - 1;
                    degree.put(n, newConnections);

                    if (newConnections == 2) { // part of next layer
                        queue.offer(n);
                    }
                }
            }
        }

        return queue.getFirst();
    }

    @Override
    public String part1(String input) {
        buildadjacencyMap(input);
        String firstNode = input.lines().toList().getFirst().split("\\-")[0];
        return part1LeafRemovalBFS(firstNode);
    }

    @Override
    public String part2(String input) {
        return "";
    }

}
