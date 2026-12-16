class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q=new LinkedList<>();
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<students.length;i++){
            q.add(students[i]);
        }
        for(int i=students.length-1;i>=0;i--){
            st.push(sandwiches[i]);
        }
        int count=0;
        while(q.size()>0 && st.size()>0){
            if(q.peek()==st.peek()){
                q.remove();
                st.pop();
                count=0;
            }
            else{
                int stu=q.remove();
                q.add(stu);
                count++;
            }
            if(count==q.size()) return q.size();
        }
        return 0;

    }
}