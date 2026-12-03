class Solution {
    public int maxArea(int[] h) {
        int Max = 0;
        int left = 0;
        int right = h.length - 1;

        while (left < right) {
            int minh = Math.min(h[left], h[right]);
            int width = right - left;
            int area = minh * width;
            Max = Math.max(Max, area);
            if (h[left] < h[right]) {
                left++;
            } else {
                right--;
            }
        }
        return Max;
    }
}