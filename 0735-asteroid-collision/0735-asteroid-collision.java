class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n=asteroids.length;
        Stack<Integer> sta=new Stack<>();
        for(int num:asteroids){
            boolean des=false;
            while(!sta.isEmpty() && sta.peek()>0 && num<0){
                if(Math.abs(num)>sta.peek()) sta.pop();
                else if(Math.abs(num)==sta.peek()) {
                    sta.pop();
                    des=true;
                    break;
                }
                else{
                    des=true;
                    break;
                }
            }
            if(!des){
                sta.push(num);
            }
        }
        int[] res=new int[sta.size()];
        for(int i=sta.size()-1;i>=0;i--){
            res[i]=sta.pop();
        }
        return res;
    }
}