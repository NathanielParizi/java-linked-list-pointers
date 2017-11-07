public class LinkedListPointers {
    static class Node {
        final int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    static Node reverse(Node head) {
        Node previous = null;
        while (head != null) {
            Node next = head.next;
            head.next = previous;
            previous = head;
            head = next;
        }
        return previous;
    }

    static Node mergeSorted(Node left, Node right) {
        Node dummy = new Node(0);
        Node tail = dummy;
        while (left != null && right != null) {
            if (left.value <= right.value) {
                tail.next = left;
                left = left.next;
            } else {
                tail.next = right;
                right = right.next;
            }
            tail = tail.next;
        }
        tail.next = left != null ? left : right;
        return dummy.next;
    }

    static Node middle(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    static boolean hasCycle(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    static Node list(int... values) {
        Node dummy = new Node(0);
        Node tail = dummy;
        for (int value : values) {
            tail.next = new Node(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static String format(Node head) {
        StringBuilder result = new StringBuilder();
        while (head != null) {
            if (result.length() > 0) result.append(" -> ");
            result.append(head.value);
            head = head.next;
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(format(reverse(list(1, 2, 3))));
        System.out.println(format(mergeSorted(list(1, 4), list(2, 3))));
        System.out.println(middle(list(10, 20, 30, 40)).value);
        Node head = list(7, 8, 9);
        head.next.next.next = head.next;
        System.out.println(hasCycle(head));
    }
}
