class MyQueue {
    Stack<Integer> st1;
    Stack<Integer> st2;
    Stack<Integer> st3;
    public MyQueue() {
        st1 = new Stack<>();
        st2 = new Stack<>();
        st3 = new Stack<>();
    }
    
    public void push(int x) {
        st1.push(x);
        st2 = new Stack<>();
        st3 = new Stack<>();
        while(!st1.isEmpty()){
            int v = st1.pop();
            st2.push(v);
            st3.push(v);
        }
        while(!st3.isEmpty()){
            st1.push(st3.pop());
        }
    }
    
    public int pop() {
        int val = st2.pop();
        st1 = new Stack<>();
        st3 = new Stack<>();
        while(!st2.isEmpty()){
            int v = st2.pop();
            st1.push(v);
            st3.push(v);
        }
        while(!st3.isEmpty()){
            st2.push(st3.pop());
        }
        return val;
    }
    
    public int peek() {
        return st2.peek();
    }
    
    public boolean empty() {
        return st2.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */