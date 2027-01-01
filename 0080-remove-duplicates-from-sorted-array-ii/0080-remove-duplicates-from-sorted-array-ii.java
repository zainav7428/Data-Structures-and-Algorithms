class Solution {
    public int removeDuplicates(int[] nums) {
    //     int k=2;
    //     for(int i=2;i<nums.length;i++){
    //         if(nums[i]!=nums[k-2]){
    //             nums[k] = nums[i];
    //                k++;
    //         }
         
    //     }
    //     return Math.min(k, nums.length);
    // }



    
    int keep=2;
   

    for(int read=2;read<nums.length;read++){
        if(nums[read]!=nums[keep-2]){
            nums[keep]=nums[read];
            keep++;

        }
    }
    return Math.min(keep,nums.length);

}
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna