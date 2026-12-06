package com.github.ekrall1.aoc2026.days;

public class LinkedList<T> {

    public class LinkedListNode {
        private final T value;
        private LinkedListNode next;

        public LinkedListNode(T value) {
            this.value = value;
            this.next = null;
        }
    }

    public LinkedListNode head = null;

    public void add(T value) {
        LinkedListNode node = new LinkedListNode(value);

        if (head == null) {
            head = node;
            return;
        }
        LinkedListNode last = head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = node;
    }

    public void addHead(T value) {
        LinkedListNode node = new LinkedListNode(value);
        if (head != null) {
            node.next = head;
            head = node;
            return;
        }
        head = node;
    }

    public LinkedList<T> reverse() {
        LinkedList<T> newList = new LinkedList<>();
        for (LinkedListNode node = head; node != null; node=node.next) {
            newList.addHead(node.value);
        }
        return newList;
    }

    @Override
    public String toString() {
        var joiner = new java.util.StringJoiner("->", "(", ")");
        if (this.head == null) {
            return "";
        }
        for (var node = head; node != null; node = node.next) {
            joiner.add(String.valueOf(node.value));
        }
        return joiner.toString();
    }

    public static void main(String[] args) {
        LinkedList<Integer> numbers = new LinkedList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        System.out.println(numbers);
        System.out.println(numbers.reverse());
    }
}
