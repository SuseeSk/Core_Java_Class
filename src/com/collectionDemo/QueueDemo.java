package com.collectionDemo;

import java.util.*;

public class QueueDemo {
    public static void main(String[] args) {

        // LinkedList , PriorityQueue

        Queue<Integer> l = new LinkedList<>();
//        l.offer(12);
//        l.offer(56);
//        l.offer(89);
//        l.offer(67);

        System.out.println("Queue : " + l);
//        System.out.println("Poll : " + l.poll());
//        System.out.println("Remove : " + l.remove());
//        System.out.println("Peek : " + l.peek());
//        System.out.println("Element : " + l.element());

    }
}
class PriorityDemo
{
    public static void main(String[] args)
    {
        Queue<String> pq = new PriorityQueue<>();
        pq.offer("Susee");
        pq.offer("Jeeva");
        pq.offer("Abinesh");
        pq.offer("Kalai");

        // First in first out
        System.out.println("Priority Queue : " + pq);
        System.out.println("Poll : " + pq.poll());
        System.out.println("Poll : " + pq.poll());
        System.out.println("Poll : " + pq.poll());
        System.out.println("Poll : " + pq.poll());

    }
}

class ArrayDequeDemo {
    public static void main(String[] args) {

        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(45);
        stack.push(56);
        stack.push(89);
        stack.push(100);

        System.out.println("Stack : " + stack);
        System.out.println("Pop : " + stack.pop());
        System.out.println("Peek : " + stack.peek());
        System.out.println("PeekFirst : " + stack.peekFirst());
        System.out.println("PeekLast : " + stack.peekLast());


        Deque<Integer> queue = new ArrayDeque<>();

        queue.offer(56);
        queue.offer(100);
        queue.offer(0);
        queue.offer(89);

        System.out.println("Queue : " + queue);
        System.out.println("Poll : " + queue.poll());
        System.out.println("PollFirst : " + queue.pollFirst());
        System.out.println("PollLast : " + queue.pollLast());
        System.out.println("Peek : " + queue.peek());
        System.out.println("PeekFirst : " + queue.peekFirst());
        System.out.println("PeekLast : " + queue.peekLast());

    }
}