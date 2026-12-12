package com.github.ekrall1.aoc2026.days;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day07 implements Day {

    private record Coordinates(Integer x, Integer y) {
    };

    private record Offsets(Integer xOff, Integer yOff, String from) {
    };

    private record Between(String first, String second) {
    };

    private record LineInstruction(Coordinates coords, Offsets offsets, Between between) {
    };

    private Map<String, Coordinates> LineCache = new HashMap<>();

    private LineInstruction getLineInstruction(String line) {
        String[] parts = line.split("\\s+");

        if (String.valueOf(parts[1] + " " + parts[2]).equals("is at")) {
            String[] locParts = parts[3].split(",");
            return new LineInstruction(new Coordinates(Integer.valueOf(locParts[0]), Integer.valueOf(locParts[1])),
                    null, null);
        }

        if (String.valueOf(parts[3]).equals("from")) {
            String[] offsetParts = parts[2].split(",");
            Pattern pattern = Pattern.compile("^(?<sign>[+-]?)(?<number>\\d+)$");
            Matcher offset1 = pattern.matcher(offsetParts[0]);
            Matcher offset2 = pattern.matcher(offsetParts[1]);
            offset1.matches();
            offset2.matches();

            int offsetValue1 = Integer.parseInt(offset1.group("number")) * (offset1.group("sign").equals("-") ? -1 : 1);
            int offsetValue2 = Integer.parseInt(offset2.group("number")) * (offset2.group("sign").equals("-") ? -1 : 1);
            return new LineInstruction(null, new Offsets(offsetValue1, offsetValue2, parts[4]), null);
        }

        if (String.valueOf(parts[2]).equals("between")) {
            return new LineInstruction(null, null, new Between(parts[3], parts[5]));
        }

        throw new IllegalArgumentException("invalid line string");
    }

    private Coordinates recurseCompute(String line, Map<String, String> instructionMap) {
        if (line == null)
            return null;

        if (LineCache.getOrDefault(line, null) != null) {
            return LineCache.get(line);
        }
        LineInstruction cur = getLineInstruction(line);
        if (cur.coords != null) {
            LineCache.put(line, cur.coords);
            return cur.coords;
        }
        if (cur.offsets != null) {
            Coordinates base = recurseCompute(instructionMap.get(cur.offsets.from), instructionMap);
            if (base == null)
                return null;
            var xCoord = recurseCompute(instructionMap.get(cur.offsets.from), instructionMap).x + cur.offsets.xOff;
            var yCoord = recurseCompute(instructionMap.get(cur.offsets.from), instructionMap).y + cur.offsets.yOff;
            LineCache.put(line, new Coordinates(xCoord, yCoord));
            return new Coordinates(xCoord, yCoord);
        }
        if (cur.between != null) {
            Coordinates c1 = recurseCompute(instructionMap.get(cur.between.first), instructionMap);
            Coordinates c2 = recurseCompute(instructionMap.get(cur.between.second), instructionMap);
            if (c1 == null || c2 == null)
                return null;
            var xCoord = (recurseCompute(instructionMap.get(cur.between.first), instructionMap).x
                    + recurseCompute(instructionMap.get(cur.between.second), instructionMap).x) / 2;
            var yCoord = (recurseCompute(instructionMap.get(cur.between.first), instructionMap).y
                    + recurseCompute(instructionMap.get(cur.between.second), instructionMap).y) / 2;

            LineCache.put(line, new Coordinates(xCoord, yCoord));
            return new Coordinates(xCoord, yCoord);
        }

        throw new IllegalArgumentException("invalid line function.");
    }

    @Override
    public String part1(String input) {
        Map<String, String> inputMap = new HashMap<>();
        input.lines().forEach(line -> {
            String[] lineParts = line.split("\\s+");
            inputMap.put(lineParts[0], line);
        });
        var out = recurseCompute(inputMap.get("SHOVEL"), inputMap);
        return String.valueOf(out.x + "," + out.y);
    }

    @Override
    public String part2(String input) {
        return solveCoordinate(input, "X");
    }

    private String solveCoordinate(String input, String target) {
        Map<String, Integer> columns = new HashMap<>();
        Matcher names = Pattern.compile("[A-Z]+").matcher(input);
        while (names.find()) {
            String name = names.group();
            if (!name.equals(target)) {
                columns.putIfAbsent(name, columns.size());
            }
        }
        // The target comes after all other variables, followed by the x and y totals.
        int targetColumn = columns.size();
        columns.put(target, targetColumn);
        BigInteger[][] pivots = new BigInteger[columns.size()][];

        for (String line : input.lines().toList()) {
            if (line.isBlank()) {
                continue;
            }
            BigInteger[] row = toRow(line.strip(), columns);
            for (int col = 0; col <= targetColumn; col++) {
                if (row[col].signum() == 0) {
                    continue;
                }
                if (col == targetColumn) {
                    return exactQuotient(row[col + 1], row[col]) + ","
                            + exactQuotient(row[col + 2], row[col]);
                }
                if (pivots[col] == null) {
                    pivots[col] = row;
                    break;
                }
                eliminate(row, pivots[col], col);
            }
        }
        throw new IllegalArgumentException("Could not determine coordinates for " + target);
    }

    private BigInteger[] toRow(String line, Map<String, Integer> columns) {
        int locationColumn = columns.get(line.split("\\s+", 2)[0]);
        int xColumn = columns.size();
        int yColumn = xColumn + 1;
        BigInteger[] row = new BigInteger[yColumn + 1];
        Arrays.fill(row, BigInteger.ZERO);
        row[locationColumn] = BigInteger.ONE;

        LineInstruction instruction = getLineInstruction(line);
        if (instruction.coords != null) {
            row[xColumn] = BigInteger.valueOf(instruction.coords.x);
            row[yColumn] = BigInteger.valueOf(instruction.coords.y);
        } else if (instruction.offsets != null) {
            int from = columns.get(instruction.offsets.from);
            row[from] = row[from].subtract(BigInteger.ONE);
            row[xColumn] = BigInteger.valueOf(instruction.offsets.xOff);
            row[yColumn] = BigInteger.valueOf(instruction.offsets.yOff);
        } else {
            // A midpoint M between A and B means 2M - A - B = 0.
            int first = columns.get(instruction.between.first);
            int second = columns.get(instruction.between.second);
            row[locationColumn] = BigInteger.TWO;
            row[first] = row[first].subtract(BigInteger.ONE);
            row[second] = row[second].subtract(BigInteger.ONE);
        }
        return row;
    }

    private static void eliminate(BigInteger[] row, BigInteger[] pivot, int col) {
        // Scale the rows before subtracting so no fractions enter the matrix.
        BigInteger commonFactor = row[col].gcd(pivot[col]);
        BigInteger rowScale = pivot[col].divide(commonFactor);
        BigInteger pivotScale = row[col].divide(commonFactor);
        for (int i = col; i < row.length; i++) {
            if (row[i].signum() != 0 || pivot[i].signum() != 0) {
                row[i] = row[i].multiply(rowScale).subtract(pivot[i].multiply(pivotScale));
            }
        }
    }

    private static BigInteger exactQuotient(BigInteger value, BigInteger divisor) {
        BigInteger[] result = value.divideAndRemainder(divisor);
        if (result[1].signum() != 0) {
            throw new IllegalArgumentException("Target coordinates are not integers");
        }
        return result[0];
    }
}
