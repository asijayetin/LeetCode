class Solution {
    public int minDeletion(String s, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int[] freq=new int[26];
        for(char ch:s.toCharArray()) freq[ch-'a']++;
        for(int x:freq){
            if(x>0) pq.add(x);
        }
        int ans=0;
        while(pq.size()>k) ans+=pq.remove();
        return ans;
    }
}