class Solution {
    public int[] sortArray(int[] nums) {
        int n = nums.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(nums, n, i);
        }
    
        for (int end = n - 1; end > 0; end--) {
            swap(nums, 0, end);
            siftDown(nums, end, 0);
        }
        
        return nums;
    }

    private void siftDown(int[] nums, int heapSize, int index) {
        while (true) {
            int  largest = index;
            int left = 2 * index + 1;
            int right = 2 * index + 2;

            if (left < heapSize && nums[left] > nums[largest]) {
                largest = left;
            }
            if (right < heapSize && nums[right] > nums[largest]) {
                largest = right;
            }

            if (largest == index) {
                break;
            }

            swap(nums, index, largest);
            index = largest;
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
    