class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s);
        int count  = 1;
        while(count >0){
            count  = 0;
            for(int i = 1; i<sb.length(); i++){
                int diff = Math.abs(sb.charAt(i-1) - sb.charAt(i));
                if(diff == 1 || diff == 25){
                    sb.delete(i-1, i+1);
                    count++;
                    if(i >3){
                        i-=2;
                    }else{
                        break;
                    }
                    
                }
            
            
            }
        }
        return sb.toString();
    }
}
