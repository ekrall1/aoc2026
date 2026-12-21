package com.github.ekrall1.aoc2026.days;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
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

    @Override
    public String part1(String input) {
        List<Region> regions = initializeRegions(input);
        return String.valueOf(bfs(regions));
    }

    @Override
    public String part2(String input) {
        List<Region> regions = initializeRegions(input);
        return String.valueOf("");
    }
}
