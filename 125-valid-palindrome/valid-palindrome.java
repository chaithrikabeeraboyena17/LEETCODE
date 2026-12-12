class Solution {
    public boolean isPalindrome(String s) {
    
      String str=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
    //   String rev="";
    //   for(int i=str.length()-1;i>=0;i--){
    //     rev+=str.charAt(i);
    //   }
    //   return str.equals(rev);
    // }

    // int left=0;
    // int right=s.length()-1;
    // while(left<=right){
    //     char l=s.charAt(left);
    //     char r=s.charAt(right);
    //     if(!Character.isLetterOrDigit(l)){
    //         left++;
    //     }
    //     else if(!Character.isLetterOrDigit(r)){
    //         right--;
    //     }
    //     else {
    //         if(Character.toLowerCase(l)!=Character.toLowerCase(r))
    //         return false;
    //         left++;
    //         right--;
    //     }
        
    // }
    // return true;
    // }
    return checkPalindrome(str,0,str.length()-1);
    }
    public boolean checkPalindrome(String str,int left,int right){
        if(left>=right){
            return true;
        }
        if(str.charAt(left)!=str.charAt(right)){
            return false;
        }
        return checkPalindrome(str,left+1,right-1);
    }
}