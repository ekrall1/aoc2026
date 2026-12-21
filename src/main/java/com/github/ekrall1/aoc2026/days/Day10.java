package com.github.ekrall1.aoc2026.days;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class Day10 implements Day {

    private record GridSize(Integer rows, Integer cols) {
    }

    private record Coordinate(Integer row, Integer col) {
    }

    private record Region(GridSize gridSize, Map<Coordinate, Character> puzzleMap,
            List<Coordinate> robots, List<Coordinate> shelters) {
    }

    private record Node(Coordinate coord, int c) {
    }

    private record RobotGroup(int start, int shelter, int[][] moves) {
    }

    private record BroadcastNode(List<Integer> positions, int c, int estimate) {
    }

    private static final List<Coordinate> DIRECTIONS = List.of(
            new Coordinate(-1, 0), new Coordinate(0, -1),
            new Coordinate(1, 0), new Coordinate(0, 1));

    private List<Region> initializeRegions(String input) {
        List<Region> regions = new ArrayList<>();
        List<String> lines = new ArrayList<>();
        for (String line : input.lines().toList()) {
            if (!line.isBlank()) {
                lines.add(line);
            } else if (!lines.isEmpty()) {
                regions.add(initializeMap(lines));
                lines.clear();
            }
        }
        if (!lines.isEmpty()) {
            regions.add(initializeMap(lines));
        }
        return regions;
    }

    private Region initializeMap(List<String> lines) {
        GridSize gridSize = new GridSize(lines.size() - 1, lines.getFirst().length() - 1);
        Map<Coordinate, Character> puzzleMap = new HashMap<>();
        List<Coordinate> robots = new ArrayList<>();
        List<Coordinate> shelters = new ArrayList<>();
        for (int r = 0; r < lines.size(); r++) {
            String line = lines.get(r);
            for (int c = 0; c < line.length(); c++) {
                Coordinate coord = new Coordinate(r, c);
                char symbol = line.charAt(c);
                puzzleMap.put(coord, symbol);
                if (symbol == '@') {
                    robots.add(coord);
                } else if (symbol == 'S') {
                    shelters.add(coord);
                }
            }
        }
        return new Region(gridSize, puzzleMap, robots, shelters);
    }

    private List<Coordinate> getNeighborCoords(Node coord, Region region) {
        List<Coordinate> lst = new ArrayList<>();
        if (coord.coord.row > 0 && region.puzzleMap.get(new Coordinate(coord.coord.row - 1, coord.coord.col)) != '#') {
            lst.add(new Coordinate(coord.coord.row - 1, coord.coord.col));
        }
        if (coord.coord.col > 0 && region.puzzleMap.get(new Coordinate(coord.coord.row, coord.coord.col - 1)) != '#') {
            lst.add(new Coordinate(coord.coord.row, coord.coord.col - 1));
        }
        if (coord.coord.row < region.gridSize.rows
                && region.puzzleMap.get(new Coordinate(coord.coord.row + 1, coord.coord.col)) != '#') {
            lst.add(new Coordinate(coord.coord.row + 1, coord.coord.col));
        }
        if (coord.coord.col < region.gridSize.cols
                && region.puzzleMap.get(new Coordinate(coord.coord.row, coord.coord.col + 1)) != '#') {
            lst.add(new Coordinate(coord.coord.row, coord.coord.col + 1));
        }
        return lst;
    }

    private long bfs(List<Region> regions) {
        long out = 1L;
        for (var region : regions) {
            long shelterOut = 0L;
            for (int r = 0; r < region.robots.size(); r++) {
                Set<Coordinate> visited = new HashSet<>();
                Deque<Node> stack = new ArrayDeque<>();
                var shelter = region.shelters.get(r);
                var start = region.robots.get(r);
                stack.push(new Node(start, 0));
                visited.add(start);

                while (!stack.isEmpty()) {
                    var cur = stack.pollLast();
                    List<Coordinate> neighbors = getNeighborCoords(cur, region);
                    for (var n : neighbors) {
                        if (!visited.contains(n)) {
                            visited.add(n);
                            if (n.equals(shelter)) {
                                shelterOut += (cur.c+1);
                                stack.clear();
                            } else {
                                stack.push(new Node(n, cur.c + 1));
                            }
                        }
                    }
                }
            }
            out *= shelterOut;
        }
        return out;
    }

    private RobotGroup initializeRobot(Coordinate start, Region region) {
        // Number the tiles in this robot's maze, starting with its current position.
        Map<Coordinate, Integer> positions = new HashMap<>();
        List<Coordinate> coords = new ArrayList<>();
        positions.put(start, 0);
        coords.add(start);
        int shelter = -1;
        for (int i = 0; i < coords.size(); i++) {
            Coordinate coord = coords.get(i);
            if (region.puzzleMap.get(coord) == 'S') {
                shelter = i;
            }
            for (var neighbor : getNeighborCoords(new Node(coord, 0), region)) {
                if (!positions.containsKey(neighbor)) {
                    positions.put(neighbor, coords.size());
                    coords.add(neighbor);
                }
            }
        }
        if (shelter == -1) {
            throw new IllegalStateException("Robot cannot reach a shelter");
        }

        int[][] moves = new int[DIRECTIONS.size()][coords.size()];
        for (int d = 0; d < DIRECTIONS.size(); d++) {
            Coordinate direction = DIRECTIONS.get(d);
            for (int i = 0; i < coords.size(); i++) {
                Coordinate coord = coords.get(i);
                Coordinate next = new Coordinate(coord.row + direction.row, coord.col + direction.col);
                moves[d][i] = positions.getOrDefault(next, i);
            }
        }
        return new RobotGroup(0, shelter, moves);
    }

    private RobotGroup combineGroups(RobotGroup a, RobotGroup b) {
        // Each pair of positions gets one index, like a row and column in a grid.
        int rows = a.moves[0].length;
        int cols = b.moves[0].length;
        int[][] moves = new int[DIRECTIONS.size()][rows * cols];
        for (int d = 0; d < DIRECTIONS.size(); d++) {
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    moves[d][r * cols + c] = a.moves[d][r] * cols + b.moves[d][c];
                }
            }
        }
        return new RobotGroup(a.start * cols + b.start, a.shelter * cols + b.shelter, moves);
    }

    private int[] getShelterDistances(RobotGroup group) {
        // A blocked move can leave a robot in place, so reverse the actual edges.
        int size = group.moves[0].length;
        List<List<Integer>> previous = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            previous.add(new ArrayList<>());
        }
        for (int[] moves : group.moves) {
            for (int i = 0; i < size; i++) {
                if (moves[i] != i) {
                    previous.get(moves[i]).add(i);
                }
            }
        }

        int[] distances = new int[size];
        Arrays.fill(distances, -1);
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(group.shelter);
        distances[group.shelter] = 0;
        while (!queue.isEmpty()) {
            int cur = queue.removeFirst();
            for (int neighbor : previous.get(cur)) {
                if (distances[neighbor] == -1) {
                    distances[neighbor] = distances[cur] + 1;
                    queue.addLast(neighbor);
                }
            }
        }
        return distances;
    }

    private int remainingSteps(List<Integer> positions, List<int[]> distances) {
        // Every broadcast moves all groups, so the slowest group gives a lower bound.
        int remaining = 0;
        for (int i = 0; i < positions.size(); i++) {
            int distance = distances.get(i)[positions.get(i)];
            if (distance == -1) {
                return -1;
            }
            remaining = Math.max(remaining, distance);
        }
        return remaining;
    }

    private int broadcast(Region region) {
        List<RobotGroup> groups = new ArrayList<>();
        for (var robot : region.robots) {
            RobotGroup group = initializeRobot(robot, region);
            // Limit the size of each precomputed table for regions with many robots.
            if (!groups.isEmpty() && (long) groups.getLast().moves[0].length * group.moves[0].length <= 100_000) {
                group = combineGroups(groups.removeLast(), group);
            }
            groups.add(group);
        }

        List<int[]> distances = new ArrayList<>();
        List<Integer> start = new ArrayList<>();
        for (var group : groups) {
            distances.add(getShelterDistances(group));
            start.add(group.start);
        }

        Map<List<Integer>, Integer> visited = new HashMap<>();
        PriorityQueue<BroadcastNode> queue = new PriorityQueue<>(
                Comparator.comparingInt(BroadcastNode::estimate).thenComparingInt(node -> -node.c));
        int initial = remainingSteps(start, distances);
        if (initial == -1) {
            throw new IllegalStateException("Group cannot reach its shelters");
        }
        queue.add(new BroadcastNode(start, 0, initial));
        visited.put(start, 0);
        while (!queue.isEmpty()) {
            var cur = queue.remove();
            if (cur.c > visited.get(cur.positions)) {
                continue;
            }
            if (cur.estimate == cur.c) {
                return cur.c;
            }

            for (int d = 0; d < DIRECTIONS.size(); d++) {
                List<Integer> next = new ArrayList<>(groups.size());
                for (int i = 0; i < groups.size(); i++) {
                    int position = groups.get(i).moves[d][cur.positions.get(i)];
                    next.add(position);
                }
                int steps = cur.c + 1;
                int estimate = remainingSteps(next, distances);
                if (estimate >= 0 && steps < visited.getOrDefault(next, Integer.MAX_VALUE)) {
                    visited.put(next, steps);
                    queue.add(new BroadcastNode(next, steps, steps + estimate));
                }
            }
        }
        throw new IllegalStateException("No broadcast reaches all shelters");
    }

    @Override
    public String part1(String input) {
        List<Region> regions = initializeRegions(input);
        return String.valueOf(bfs(regions));
    }

    @Override
    public String part2(String input) {
        List<Region> regions = initializeRegions(input);
        long out = 1L;
        for (var region : regions) {
            out *= broadcast(region);
        }
        return String.valueOf(out);
    }
}
