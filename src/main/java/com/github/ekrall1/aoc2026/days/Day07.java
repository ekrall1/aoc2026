package com.github.ekrall1.aoc2026.days;

import java.math.BigInteger;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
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
        // Put the target last so eliminating all other terms leaves a row for it alone.
        Comparator<String> order = Comparator.comparing((String name) -> name.equals(target))
                .thenComparing(Comparator.naturalOrder());
        Map<String, Equation> pivots = new HashMap<>();

        for (String line : input.lines().toList()) {
            if (line.isBlank()) {
                continue;
            }
            Equation row = toEquation(line.strip(), order);
            while (!row.terms.isEmpty()) {
                String name = row.terms.firstKey();
                if (name.equals(target)) {
                    BigInteger coefficient = row.terms.get(name);
                    return exactQuotient(row.x, coefficient) + "," + exactQuotient(row.y, coefficient);
                }
                Equation pivot = pivots.putIfAbsent(name, row);
                if (pivot == null) {
                    break;
                }
                row = row.eliminate(name, pivot);
            }
        }
        throw new IllegalArgumentException("Could not determine coordinates for " + target);
    }

    private Equation toEquation(String line, Comparator<String> order) {
        String name = line.split("\\s+", 2)[0];
        LineInstruction instruction = getLineInstruction(line);
        TreeMap<String, BigInteger> terms = new TreeMap<>(order);
        addTerm(terms, name, BigInteger.ONE);
        if (instruction.coords != null) {
            return new Equation(terms, BigInteger.valueOf(instruction.coords.x),
                    BigInteger.valueOf(instruction.coords.y));
        }
        if (instruction.offsets != null) {
            addTerm(terms, instruction.offsets.from, BigInteger.ONE.negate());
            return new Equation(terms, BigInteger.valueOf(instruction.offsets.xOff),
                    BigInteger.valueOf(instruction.offsets.yOff));
        }

        // A midpoint M between A and B means 2M - A - B = 0.
        addTerm(terms, name, BigInteger.ONE);
        addTerm(terms, instruction.between.first, BigInteger.ONE.negate());
        addTerm(terms, instruction.between.second, BigInteger.ONE.negate());
        return new Equation(terms, BigInteger.ZERO, BigInteger.ZERO);
    }

    private static void addTerm(Map<String, BigInteger> terms, String name, BigInteger coefficient) {
        BigInteger sum = terms.getOrDefault(name, BigInteger.ZERO).add(coefficient);
        if (sum.signum() == 0) {
            terms.remove(name);
        } else {
            terms.put(name, sum);
        }
    }

    private static BigInteger exactQuotient(BigInteger value, BigInteger divisor) {
        BigInteger[] result = value.divideAndRemainder(divisor);
        if (result[1].signum() != 0) {
            throw new IllegalArgumentException("Target coordinates are not integers");
        }
        return result[0];
    }

    private record Equation(TreeMap<String, BigInteger> terms, BigInteger x, BigInteger y) {
        private Equation eliminate(String name, Equation pivot) {
            BigInteger rowFactor = pivot.terms.get(name);
            BigInteger pivotFactor = terms.get(name);
            BigInteger commonFactor = rowFactor.gcd(pivotFactor);
            BigInteger rowScale = rowFactor.divide(commonFactor);
            BigInteger pivotScale = pivotFactor.divide(commonFactor);
            TreeMap<String, BigInteger> remaining = new TreeMap<>(terms.comparator());
            terms.forEach((key, value) -> addTerm(remaining, key, value.multiply(rowScale)));
            pivot.terms.forEach((key, value) -> addTerm(remaining, key, value.multiply(pivotScale).negate()));
            return new Equation(remaining,
                    x.multiply(rowScale).subtract(pivot.x.multiply(pivotScale)),
                    y.multiply(rowScale).subtract(pivot.y.multiply(pivotScale)));
        }
    }
}
