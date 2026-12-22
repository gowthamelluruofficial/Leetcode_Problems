class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        boolean nines = true;
        for(int i=0; i<n; i++){
            if(digits[i] != 9) nines = false;
        }
        if(nines){
            int[] ans = new int[n+1];
            ans[0] = 1;
            return ans;
        }
        for(int i=n-1; i>=0; i--){
            if(digits[i]==9){
                digits[i] = 0;
                if(i>=1){
                    digits[i-1] = digits[i-1]+1;
                    if(digits[i-1]==10){
                        digits[i-1] = 9;
                    }else{
                        return digits;
                    }
                }
                
            }else{
                digits[i] = digits[i] + 1;
                return digits;
            }
        }
        return new int[]{};
    }
}