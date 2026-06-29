// https://leetcode.com/problems/kth-largest-element-in-an-array/?q=kth

/*
Constraints:

1 <= k <= nums.length <= 10^5
-10^4 <= nums[i] <= 10^4
*/

package DSA.Array;

public class kthLargestElement {
    public int findKthLargest(int[] nums, int k) {
        int[] freq = new int[22000];

        for(int x: nums){
            freq[x + 10000]++;
        }

        for(int i = freq.length-1 ; i>=0 ; i--){
            k-=freq[i];
            if(k<=0){
                return i - 10000;
            }
        }

        return -1;
    }
}
