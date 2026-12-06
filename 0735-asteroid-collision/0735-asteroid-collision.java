class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
    
        for(int i=0;i<asteroids.length;i++){
            boolean isalive=true;
            while(st.size()>0 && asteroids[i]<0 && st.peek()>0){
                if(Math.abs(asteroids[i])>Math.abs(st.peek())) st.pop();
                else if(Math.abs(asteroids[i])==Math.abs(st.peek())){
                    st.pop();
                    isalive=false;
                    break;
                }
                else{
                    isalive=false;
                    break;
                }
            }
            if(isalive) st.push(asteroids[i]);
        }
        ArrayList<Integer> ans=new ArrayList<>();
        while(st.size()>0){
            int a=st.pop();
            ans.add(a);
        }
        Collections.reverse(ans);
        int[] finalans=new int[ans.size()];
        int j=0;
        while(ans.size()>0){
            int rem=ans.remove(0);
            finalans[j]=rem;
            j++;
        }
        return finalans;
    }
}