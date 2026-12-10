class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> op=new Stack<>();
        int n=0;
        int temp1;
        int temp2;
        int temp3;
        for(String t:operations){
            if(t.equals("+")&&n>=2){
                temp1=op.pop();
                temp2=op.pop();
                temp3=temp1+temp2;
                op.push(temp2);
                op.push(temp1);
                op.push(temp3);
            }
            else if(t.equals("D")&& !op.isEmpty()){
                temp1=op.peek();
                temp3=2*temp1;
                op.push(temp3);
            }
            else if(t.equals("C")&& !op.isEmpty()){
                op.pop();
            }
            else{
                op.push(Integer.parseInt(t));
            }
            // op.push(t);
            n++;
        }
        int ans=0;
        for(int score: op){
            ans+=score;
        }
        return ans;
    }
}