class MinStack {
    ArrayDeque<Integer> st;
    ArrayDeque<Integer> mins;
    public MinStack() {
        st = new ArrayDeque<>();
        mins = new ArrayDeque<>();
    }
    
    public void push(int value) {
        st.push(value);
        if(!mins.isEmpty()) {
            mins.push(Math.min(value, mins.peek()));
        } else {
            mins.push(value);
        }
    }
    
    public void pop() {
        st.pop();
        mins.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return mins.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */