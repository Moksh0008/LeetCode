class Solution {
    public boolean isValid(String s) {
       Stack<Character> stack = new Stack<>();
        boolean b=true;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='{' || s.charAt(i)=='(' || s.charAt(i)=='['){
                stack.push(s.charAt(i));
            }
            if(s.charAt(i)=='}' || s.charAt(i)==')' || s.charAt(i)==']'){
                if (stack.isEmpty()) {return false;}
                char x = stack.pop();
                if ((s.charAt(i) == '}' && x != '{') ||
                    (s.charAt(i) == ')' && x != '(') ||
                    (s.charAt(i) == ']' && x != '[')) {
                    b = false;
                    break;
                }
            }
        }
        if (!stack.isEmpty()) {
    b = false;
}
        return b;
    }
}