public class LinkedList {

    private class ListElement {
        private Object el1;
        private ListElement el2;

        public ListElement(Object el, ListElement nextElement) {
            el1 = el;
            el2 = nextElement;
        }

        public ListElement(Object el) {
            this(el, null);
        }

        public Object first() {
            return el1;
        }

        public ListElement rest() {
            return el2;
        }

        public void setFirst(Object value) {
            el1 = value;
        }

        public void setRest(ListElement value) {
            el2 = value;
        }
    }

    private ListElement head;
    private int count;

    public LinkedList() {
        head = null;
        count = 0;
    }

    public void addFirst(Object o) {
        head = new ListElement(o, head);
        count++;
    }

    public void removeFirst() {
        ListElement d = head;
        head = head.rest(); // removing first is simply just making the head reference to rest of the second element
        count--;
    }

    public void removeLast() {
        if (head == null) return;              // nothing to remove
        if (head.rest() == null) {             // single element: must clear head
            head = null;
            count--;
            return;
        }
        ListElement d = head;
        while (d.rest().rest() != null) {      // stop on the SECOND-to-last node
            d = d.rest();
        }
        d.setRest(null);
        count--;

    }

    public Object getFirst() {
        return head.first();
    }

    public Object get(int n) {
        ListElement d = head;
        while (n > 0) {
            d = d.rest();
            n--;
        }
        return d.first();
    }

    public int size() {
        int count = 0;
        ListElement d = head;
        while (d != null) {
            count++;
            d = d.rest();
        }

        return count;
    }

    public void set(int n, Object o) {
        ListElement d = head;
        while (n > 0) {
            d = d.rest();
            n--;
        }
        d.setFirst(o);
    }

    public Object getLast() {
        int last = this.size();
        return get(last - 1);
    }

    public void addLast(Object o) {
        int n = this.size() - 1;
        ListElement d = head;
        ListElement newEl = new ListElement(o);
        newEl.setRest(null);
        while (n > 0) {
            d = d.rest();
            n--;
        }
        d.setRest(newEl);
        count++;
    }

    public int search(Object o) {
        for (int i = 0; i < this.size(); i++) {
            Object element = get(i);
            if (element == o) {
                return i;
            }
        }
        return -1;
    }

    public void fropple() {
        for (int i = 0; i < this.size(); i = i + 2) {
            Object temp = this.get(i);
            this.set(i, this.get(i + 1));
            this.set(i + 1, temp);
        }
    }

    public void append(LinkedList ll) {
        for (int i = 0; i < ll.size(); i++) {
            this.addLast(ll.get(i));
        }
    }

    public void addSorted(Comparable o) {
        // An empty list, add element in front
        if (head == null) {
            head = new ListElement(o, null); // this is basically Add first() method since there is nothing to sort
        } else if (((Comparable) head.first()).compareTo(o) > 0) {
            // We have to add the element in front
            head = new ListElement(o, head);
        } else {
            // Find the first element which is bigger
            ListElement d = head;

            while ((d.rest() != null) && ((Comparable) d.rest().first()).compareTo(o) < 0) {
                d = d.rest();
            }

            ListElement next = d.rest();
            d.setRest(new ListElement(o, next));
        }
        count++;
    }


    public String toString() {
        String s = "(";
        ListElement d = head;
        while (d != null) {
            s += d.first().toString();
            s += " ";
            d = d.rest();
        }
        s += ")";
        return s;
    }


}

