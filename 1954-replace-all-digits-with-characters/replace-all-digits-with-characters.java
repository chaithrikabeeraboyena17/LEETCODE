class Solution {
    public String replaceDigits(String s) {
        // char[] arr=s.toCharArray();
        // for(int i=1;i<arr.length;i+=2){
        //     arr[i]=(char)(arr[i-1]+(arr[i]-'0'));
        // }
        // return new String(arr);
       char[] arr=s.toCharArray();
        return replacedigit(arr,1);

    }
    public String replacedigit(char[] arr,int r){
    if(r>=arr.length) return new String(arr);
    arr[r]=(char)(arr[r-1]+(arr[r]-'0'));
    return replacedigit(arr,r+2);
    }
}