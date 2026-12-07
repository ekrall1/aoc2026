package com.github.ekrall1.aoc2026.days;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Day06 implements Day {

    private Map<String, ArrayList<String>> adjacencyMap = new HashMap<>();

    private record Coordinate(Integer x, Integer y) {
    };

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

    private String getCorner() {
        String corner = "";
        for (Map.Entry<String, ArrayList<String>> entry : adjacencyMap.entrySet()) {
            if (entry.getValue().size() == 2) {
                corner = entry.getKey();
                break;
            }
        }
        return corner;
    }

    private Map<String, Coordinate> part2TranslateGrid() {

        int size = (int) Math.sqrt(this.adjacencyMap.size()); // square grid
        String[][] grid = new String[size][size];
        Set<String> visited = new HashSet<>();
        Map<String, Coordinate> position = new HashMap<>();

        String corner = getCorner();
        grid[0][0] = corner;
        visited.add(corner);
        position.put(corner, new Coordinate(0, 0));

        for (int c = 1; c < size; c++) {
            String prev = grid[0][c - 1];
            for (String n : adjacencyMap.get(prev)) {
                if (!visited.contains(n) && adjacencyMap.get(n).size() <= 3) {
                    grid[0][c] = n;
                    visited.add(n);
                    position.put(n, new Coordinate(0, c));
                    break;
                }
            }
        }

        for (int r = 1; r < size; r++) {
            for (int c = 0; c < size; c++) {
                String above = grid[r - 1][c];
                for (String n : adjacencyMap.get(above)) {
                    if (!visited.contains(n)) {
                        grid[r][c] = n;
                        visited.add(n);
                        position.put(n, new Coordinate(r, c));
                        break;
                    }
                }
            }
        }
        return position;
    }

    @Override
    public String part1(String input) {
        buildadjacencyMap(input);
        String firstNode = input.lines().toList().getFirst().split("\\-")[0];
        return part1LeafRemovalBFS(firstNode);
    }

    @Override
    public String part2(String input) {
        buildadjacencyMap(input);
        Map<String, Coordinate> positions = part2TranslateGrid();

        boolean isTest = input.lines().toList().size() < 10;

        Coordinate beacon1 = isTest ? new Coordinate(11, 20) : new Coordinate(47, 30);
        Coordinate beacon2 = isTest ? new Coordinate(10, 22) : new Coordinate(29, 59);
        Coordinate beacon3 = isTest ? new Coordinate(12, 20) : new Coordinate(56, 35);

        Coordinate p1 = positions.get("1");
        Coordinate p2 = positions.get("2");
        Coordinate p3 = positions.get("3");
        Coordinate pTarget = isTest ? positions.get("7") : positions.get("2026");

        int dr12 = p2.x - p1.x, dc12 = p2.y - p1.y;
        int dr13 = p3.x - p1.x, dc13 = p3.y - p1.y;
        int dx12 = beacon2.x - beacon1.x, dy12 = beacon2.y - beacon1.y;
        int dx13 = beacon3.x - beacon1.x, dy13 = beacon3.y - beacon1.y;

        int determinant = dr12 * dc13 - dc12 * dr13;
        int ax = (dx12 * dc13 - dc12 * dx13) / determinant;
        int bx = (dr12 * dx13 - dx12 * dr13) / determinant;
        int ay = (dy12 * dc13 - dc12 * dy13) / determinant;
        int by = (dr12 * dy13 - dy12 * dr13) / determinant;

        int drTarget = pTarget.x - p1.x;
        int dcTarget = pTarget.y - p1.y;

        int finalX = beacon1.x + drTarget * ax + dcTarget * bx;
        int finalY = beacon1.y + drTarget * ay + dcTarget * by;

        System.out.println("ax: " + ax + " ay: " + ay + " bx: " + bx + " by: " + by);

        return String.valueOf(finalX + "," + finalY);
    }
}
