import java.util.Comparator;

public class PriorityQueue {
    private class PriorityPair implements Comparable {
        private Object element;
        private Object priority;

        public PriorityPair(Object element, Object priority) {
            this.element = element;
            this.priority = priority;
        }

        public int compareTo(Object o) {
            PriorityPair p2 = (PriorityPair) o;
            return ((Comparable) priority).compareTo(p2.priority);
        }

        public String toString() {
            return element + "(Priority = " + priority + " )";
        }
    }

    private LinkedList data;

    public PriorityQueue() {
        data = new LinkedList();
    }

    public void push(Object o, int priority) {
        // make a pair of o and priority
        PriorityPair p = new PriorityPair(o, priority);
        // add this pair to the sorted linked list.
        data.addSorted(p);
    }

    public Object pop() {
        // add your code here
        PriorityPair p = (PriorityPair) data.getLast();
        this.data.removeLast();
        return p.element ;
    }

    public Object top() {
        // add your code here
        if (data.size() != 0) {
            PriorityPair p = (PriorityPair) data.getLast();
            return p.element;
        } else {
            return null;
        }
    }

    public int size() {
        return data.size();
    }

}
