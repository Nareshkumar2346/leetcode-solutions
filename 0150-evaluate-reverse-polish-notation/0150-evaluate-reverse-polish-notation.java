class Solution {
    public int evalRPN(String[] tokens) {
        int n=tokens.length;
        Stack<Integer> sta=new Stack<>();
        for(int i=0;i<n;i++){
            
            if(tokens[i].equals("+")||tokens[i].equals("-")||tokens[i].equals("*")||tokens[i].equals("/")){
                int b=sta.peek();
                sta.pop();
                int a=sta.peek();
                sta.pop();
                if(tokens[i].equals("+")){
                    sta.push(a+b);
                }
                else if(tokens[i].equals("-")){
                    sta.push(a-b);
                }
                else if(tokens[i].equals("*")){
                    sta.push(a*b);
                }
                else if(tokens[i].equals("/")&&b!=0){
                    sta.push(a/b);
                }
            }
            else{
                int num=Integer.parseInt(tokens[i]);
                sta.push(num);
            }
        }
        return sta.peek();
    }
}