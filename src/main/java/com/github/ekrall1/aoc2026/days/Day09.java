package com.github.ekrall1.aoc2026.days;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day09 implements Day {

    private record GridSize(Integer rows, Integer cols) {
    };

    private record Coordinate(Integer row, Integer col) {
    };

    private record NeighborConstraints(Boolean left, Boolean right, Boolean up, Boolean down) {
    };

    private record TraceRecord(Character coordValue, NeighborConstraints constraints) {
    };

    private static boolean isTrue(Boolean b) {
        return Boolean.TRUE.equals(b);
    }

    private static boolean isFalse(Boolean b) {
        return Boolean.FALSE.equals(b);
    }

    private GridSize gridSize;

    private Map<Coordinate, TraceRecord> puzzleMap = new HashMap<>();

    private Boolean updateLeft(char leftChar, char cur) {
        return leftChar == '.' ? null
                : (leftChar != '#'
                        && (leftChar == '-' || leftChar == 'F' || leftChar == 'L' || cur == '7' || cur == 'J'));
    }

    private Boolean updateLeft(Coordinate coord) {
        if (coord.col <= 0)
            return Boolean.FALSE;
        char leftChar = puzzleMap.get(new Coordinate(coord.row, coord.col - 1)).coordValue;
        return updateLeft(leftChar, puzzleMap.get(coord).coordValue);
    }

    private Boolean updateRight(char rightChar, char cur) {
        return rightChar == '.' ? null
                : (rightChar != '#'
                        && (rightChar == '-' || rightChar == '7' || rightChar == 'J' || cur == 'F' || cur == 'L'));
    }

    private Boolean updateRight(Coordinate coord) {
        if (coord.col >= gridSize.cols)
            return Boolean.FALSE;
        char rightChar = puzzleMap.get(new Coordinate(coord.row, coord.col + 1)).coordValue;
        return updateRight(rightChar, puzzleMap.get(coord).coordValue);
    }

    private Boolean updateUp(char topChar, char cur) {
        return topChar == '.' ? null
                : (topChar != '#' && (topChar == '|' || topChar == '7' || topChar == 'F' || cur == 'J' || cur == 'L'));
    }

    private Boolean updateUp(Coordinate coord) {
        if (coord.row <= 0)
            return Boolean.FALSE;
        char upChar = puzzleMap.get(new Coordinate(coord.row - 1, coord.col)).coordValue;
        return updateUp(upChar, puzzleMap.get(coord).coordValue);
    }

    private Boolean updateDown(char bottomChar, char cur) {
        return bottomChar == '.' ? null
                : (bottomChar != '#'
                        && (bottomChar == '|' || bottomChar == 'J' || bottomChar == 'L' || cur == 'F' || cur == '7'));
    }

    private Boolean updateDown(Coordinate coord) {
        if (coord.row >= gridSize.rows)
            return Boolean.FALSE;
        char downChar = puzzleMap.get(new Coordinate(coord.row + 1, coord.col)).coordValue;
        return updateDown(downChar, puzzleMap.get(coord).coordValue);
    }

    private void initializeMap(String input) {
        List<String> lines = input.lines().toList();
        int rows = lines.size() - 1;
        int cols = lines.get(0).length() - 1;
        for (int r = 0; r < lines.size(); r++) {
            String line = lines.get(r);
            for (int c = 0; c < line.length(); c++) {
                Coordinate coord = new Coordinate(r, c);
                char cur = line.charAt(c);
                Boolean left = c == 0 ? Boolean.FALSE : updateLeft(line.charAt(c - 1), cur);
                Boolean right = c == line.length() - 1 ? Boolean.FALSE : updateRight(line.charAt(c + 1), cur);
                Boolean up = r == 0 ? Boolean.FALSE : updateUp(lines.get(r - 1).charAt(c), cur);
                Boolean down = r == lines.size() - 1 ? Boolean.FALSE : updateDown(lines.get(r + 1).charAt(c), cur);
                puzzleMap.put(coord, new TraceRecord(cur, new NeighborConstraints(left, right, up, down)));
            }
        }
        this.gridSize = new GridSize(rows, cols);
    }

    private List<Coordinate> getNeighborCoords(Coordinate coord) {
        List<Coordinate> out = new ArrayList<>();
        if (coord.row > 0) {
            out.add(new Coordinate(coord.row - 1, coord.col));
        }
        if (coord.row < gridSize.rows) {
            out.add(new Coordinate(coord.row + 1, coord.col));
        }
        if (coord.col > 0) {
            out.add(new Coordinate(coord.row, coord.col - 1));
        }
        if (coord.col < gridSize.cols) {
            out.add(new Coordinate(coord.row, coord.col + 1));
        }
        return out;
    }

    private TraceRecord checkForUpdate(Coordinate coord, TraceRecord trace) {
        NeighborConstraints c = new NeighborConstraints(
                updateLeft(coord), updateRight(coord), updateUp(coord), updateDown(coord));

        char newValue = switch (c) {
            case NeighborConstraints(var l, var r, var u, var d) when (isTrue(u) && isTrue(d))
                    || (isFalse(l) && isFalse(r)) ->
                '|';
            case NeighborConstraints(var l, var r, var u, var d) when (isFalse(u) && isFalse(d))
                    || (isTrue(l) && isTrue(r)) ->
                '-';
            case NeighborConstraints(var l, var r, var u, var d) when (isFalse(u) && isFalse(r))
                    || (isTrue(d) && isTrue(l)) ->
                '7';
            case NeighborConstraints(var l, var r, var u, var d) when (isFalse(d) && isFalse(l))
                    || (isTrue(u) && isTrue(r)) ->
                'L';
            case NeighborConstraints(var l, var r, var u, var d) when (isFalse(d) && isFalse(r))
                    || (isTrue(u) && isTrue(l)) ->
                'J';
            case NeighborConstraints(var l, var r, var u, var d) when (isFalse(u) && isFalse(l))
                    || (isTrue(d) && isTrue(r)) ->
                'F';
            default -> '.';
        };

        return new TraceRecord(newValue, c);
    }

    private void bfs1() {
        Deque<Coordinate> stack = new ArrayDeque<>();
        // init
        for (int r = 0; r <= gridSize.rows; r++) {
            for (int c = 0; c <= gridSize.cols; c++) {
                if (puzzleMap.get(new Coordinate(r, c)).coordValue == '.') {
                    stack.push(new Coordinate(r, c));
                }
            }
        }

        while (!stack.isEmpty()) {
            Coordinate curCoord = stack.pollLast();
            TraceRecord curTrace = puzzleMap.get(curCoord);
            if (curTrace.coordValue == '.') {
                TraceRecord update = checkForUpdate(curCoord, curTrace);
                if (update.coordValue != '.') {
                    puzzleMap.put(curCoord, update);
                    for (Coordinate neighborCoord : getNeighborCoords(curCoord)) {
                        if (puzzleMap.get(neighborCoord).coordValue == '.') {
                            stack.push(neighborCoord);
                        }
                    }
                }
            }
        }

    }

    private long computeAnswer() {
        long out = 0;
        for (var value : puzzleMap.entrySet()) {
            long adder = switch (value.getValue().coordValue) {
                case '|' -> 2L;
                case '-' -> 3L;
                case 'F' -> 5L;
                case '7' -> 7L;
                case 'L' -> 11L;
                case 'J' -> 13L;
                default -> 0L;
            };
            adder *= (1L + (long) value.getKey().row + (long) value.getKey().col * 1000L);
            out += adder;
        }
        return out;
    }

    @Override
    public String part1(String input) {
        initializeMap(input);
        bfs1();
        return String.valueOf(computeAnswer());
    }

    @Override
    public String part2(String input) {
        return "";
    }
}