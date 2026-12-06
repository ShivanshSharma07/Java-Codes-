
class myStack {
    Node top;
    int count;

    public myStack() {
        top = null;
        count = 0;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void push(int x) {
        Node newNode = new Node(x);
        newNode.next = top;
        top = newNode;
        count++;
    }

    public void pop() {
        if (top == null) {
            return;
        }

        top = top.next;
        count--;
    }

    public int peek() {
        if (top == null) {
            return -1;
        }

        return top.data;
    }

    public int size() {
        return count;
    }
}
