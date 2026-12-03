class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        ArrayDeque<Integer> st = new ArrayDeque<>();

        for(int asteroid: asteroids) {
            if(!st.isEmpty() && st.peek() > 0 && asteroid < 0) {
                while(!st.isEmpty() && st.peek() > 0 && asteroid < 0 && st.peek() < -asteroid) {
                    st.pop();
                }
                if(st.isEmpty())st.push(asteroid);
                else if(st.peek() < 0) {
                    st.push(asteroid);
                } else if(st.peek() == -asteroid) {
                    st.pop();
                }
            } else {
                st.push(asteroid);
            }
        }
        int size = st.size();
        int[] result = new int[size];
        int i = size-1;
        for (int num : st) {
            result[i--] = num;
        }
        return result;
    }
}