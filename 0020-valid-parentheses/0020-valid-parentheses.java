class Solution {
    char[] stack = new char[10000];
    int top=-1;
    public void push(char ch){
        stack[++top] = ch;
    }
    public void pop(){
        top--;
    }
    public boolean isValid(String s) {
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='(' || ch=='{' || ch=='['){
                push(ch);
                continue;
            }
            if(top==-1 ){
                return false;
            }
            if(stack[top]=='('&& ch==')'){
                pop();
            }else if(stack[top]=='[' && ch==']'){
                pop();
            }
            else if(stack[top]=='{' && ch=='}'){
                pop();
            }else{
                return false;
            }
        }
        return top==-1;
    }
}