class Solution {
    public void rot(int[] arr,int n){
         if(n == 0) return;

        int t = arr[arr.length - 1];

        for(int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }

        arr[0] = t;

        rot(arr, n - 1);
    }
    public void rotate(int[] nums, int k) {
       k = k % nums.length;
        rot(nums, k);
    }
}