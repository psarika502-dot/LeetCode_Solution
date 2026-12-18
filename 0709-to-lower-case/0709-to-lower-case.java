class Solution {
    public String toLowerCase(String s) {
        String result ="";
       for(int i = 0; i < s.length(); i++){
        char ch = s.charAt(i);
        if(ch >= 'A' && ch <= 'Z'){
            ch = (char)(ch + ('a' - 'A'));
         
        }
         result = result + ch;
       }
            return result;
       } 
   
    }

